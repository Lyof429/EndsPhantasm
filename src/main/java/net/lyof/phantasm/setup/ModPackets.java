package net.lyof.phantasm.setup;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.entity.ChallengeRuneBlockEntity;
import net.lyof.phantasm.entity.access.Challenger;
import net.lyof.phantasm.entity.access.PolyppieCarrier;
import net.lyof.phantasm.entity.custom.BehemothEntity;
import net.lyof.phantasm.entity.custom.PolyppieEntity;
import net.lyof.phantasm.entity.custom.PolyppieVariant;
import net.lyof.phantasm.screen.access.PolyppieInventory;
import net.lyof.phantasm.setup.compat.VinURLCompat;
import net.lyof.phantasm.sound.ModSounds;
import net.lyof.phantasm.sound.SongHandler;
import net.lyof.phantasm.sound.custom.PolyppieDiscSoundInstance;
import net.lyof.phantasm.sound.custom.PolyppieSoundInstance;
import net.lyof.phantasm.util.MixinAccess;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.RecordItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class ModPackets {
    public static final ResourceLocation INITIALIZE = Phantasm.MOD.makeID("initialize");

    public static final ResourceLocation BEHEMOTH_WAKES_UP = Phantasm.MOD.makeID("behemoth_wakes_up");

    public static final ResourceLocation CHALLENGE_STARTS = Phantasm.MOD.makeID("challenge_starts");
    public static final ResourceLocation CHALLENGE_ENDS = Phantasm.MOD.makeID("challenge_ends");

    public static final ResourceLocation BEGIN_CUTSCENE_STARTS = Phantasm.MOD.makeID("begin_cutscene_starts");
    public static final ResourceLocation BEGIN_CUTSCENE_ENDS = Phantasm.MOD.makeID("begin_cutscene_ends");

    public static final ResourceLocation POLYPPIE_SERVER_UPDATE = Phantasm.MOD.makeID("polyppie_server_update");
    public static final ResourceLocation POLYPPIE_CLIENT_UPDATE = Phantasm.MOD.makeID("polyppie_client_update");
    public static final ResourceLocation POLYPPIE_STARTS_BEING_CARRIED = Phantasm.MOD.makeID("polyppie_starts_being_carried");
    public static final ResourceLocation POLYPPIE_STOPS_BEING_CARRIED = Phantasm.MOD.makeID("polyppie_stops_being_carried");


    public static class Server {
        public static void beginCutsceneEnds(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl handler,
                                             FriendlyByteBuf buf, PacketSender responseSender) {
            server.execute(() -> {
                ((MixinAccess<Boolean>) player).setMixinValue(true);
                player.changeDimension(server.getLevel(Level.END));
            });
        }

        public static void polyppieClientUpdate(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl handler,
                                             FriendlyByteBuf buf, PacketSender responseSender) {
            int id = buf.readInt();
            server.execute(() -> PolyppieInventory.Handler.onButtonClick(player, id));
        }
    }


    public static class Client {
        public static void initialize(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            int eventType = buf.readInt();

            if (eventType == 0)
                ReloadListener.Client.preload();
            else if (eventType == 1)
                PolyppieVariant.read(buf);
        }

        public static void behemothWakesUp(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            int selfId = buf.readInt();
            int targetId = buf.readInt();
            client.execute(() -> {
                Entity self = client.level.getEntity(selfId);
                Entity target = client.level.getEntity(targetId);
                if (self instanceof BehemothEntity behemoth)
                    behemoth.setTarget((LivingEntity) target);
            });
        }

        public static void challengeStarts(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            BlockPos pos = buf.readBlockPos();
            client.execute(() -> {
                if (client.level.getBlockEntity(pos) instanceof ChallengeRuneBlockEntity rune) {
                    rune.startChallenge();
                    rune.addChallenger(client.player);

                    client.levelRenderer.playStreamingMusic(ModSounds.CHALLENGE, pos);

                    client.gui.setTitle(Component.empty());
                    client.gui.setSubtitle(Component.translatable("block.phantasm.challenge_rune.start")
                            .withStyle(ChatFormatting.LIGHT_PURPLE));
                }
            });
        }

        public static void challengeEnds(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            BlockPos pos = buf.readBlockPos();
            boolean success = buf.readBoolean();
            client.execute(() -> {
                ChallengeRuneBlockEntity rune = ((Challenger) client.player).getChallengeRune();

                if (rune != null && rune.getBlockPos().equals(pos)) {
                    client.gui.setTitle(Component.empty());
                    client.gui.setSubtitle(Component.translatable(success ?
                                    "block.phantasm.challenge_rune.success" :
                                    "block.phantasm.challenge_rune.fail")
                            .withStyle(ChatFormatting.LIGHT_PURPLE));

                    rune.stopChallenge(success);
                }

                client.levelRenderer.playStreamingMusic(null, pos);
            });
        }

        public static void beginCutsceneStarts(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            client.execute(() -> {
                if (client.screen instanceof WinScreen) return;

                WinScreen creditsScreen = new WinScreen(true, () -> {
                    ClientPlayNetworking.send(ModPackets.BEGIN_CUTSCENE_ENDS, PacketByteBufs.empty());
                    client.setScreen(null);
                });
                ((MixinAccess<Boolean>) creditsScreen).setMixinValue(true);

                client.setScreen(creditsScreen);
            });
        }

        public static void polyppieServerUpdate(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            CompoundTag nbt = buf.readNbt();
            int id = buf.readInt();
            int soundKey = buf.readInt();

            client.execute(() -> {
                Entity self = client.level.getEntity(id);
                ItemStack stack = ItemStack.EMPTY;
                if (!nbt.isEmpty()) stack = ItemStack.of(nbt);

                PolyppieEntity polyppie = null;
                if (self instanceof PolyppieCarrier carrier && carrier.phantasm_getPolyppie() != null)
                    polyppie = carrier.phantasm_getPolyppie();
                else if (self instanceof PolyppieEntity)
                    polyppie = (PolyppieEntity) self;

                PolyppieSoundInstance soundInstance = SongHandler.instance.get(soundKey);
                if (soundInstance != null) {
                    SongHandler.instance.remove(soundKey);
                    client.getSoundManager().stop(soundInstance);
                }

                if (polyppie != null) {
                    polyppie.setSoundKey(soundKey);
                    if (stack.isEmpty()) polyppie.stopPlaying();
                    else polyppie.startPlaying();
                    if (polyppie.isDeadOrDying()) return;

                    if (Phantasm.isVinURLLoaded() && VinURLCompat.isVinURLDisc(stack)) {
                        VinURLCompat.playSound(polyppie, soundKey, stack, client);
                    } else if (stack.getItem() instanceof RecordItem musicDisc) {
                        client.gui.setNowPlaying(musicDisc.getDisplayName());

                        soundInstance = new PolyppieDiscSoundInstance(musicDisc.getSound(), 1, polyppie, 0);
                        SongHandler.instance.add(soundKey, soundInstance);
                        client.getSoundManager().play(soundInstance);
                    }
                }
            });
        }

        public static void polyppieStartsBeingCarried(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            int polyppieid = buf.readInt();
            int playerid = buf.readInt();

            client.execute(() -> {
                if (client.level.getEntity(polyppieid) instanceof PolyppieEntity polyppie
                        && client.level.getEntity(playerid) instanceof Player player) {
                    polyppie.setCarriedBy(player, null);
                }
            });
        }

        public static void polyppieStopsBeingCarried(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
            int polyppieid = buf.readInt();
            int playerid = buf.readInt();
            double x = buf.readDouble(), y = buf.readDouble(), z = buf.readDouble();

            client.execute(() -> {
                if (client.level.getEntity(polyppieid) instanceof PolyppieEntity polyppie
                        && client.level.getEntity(playerid) instanceof Player player) {
                    PolyppieSoundInstance soundInstance = SongHandler.instance.get(polyppie.getSoundKey());
                    if (soundInstance != null) soundInstance.update(polyppie);

                    polyppie.setCarriedBy(player, new Vec3(x, y, z));
                }
            });
        }
    }
}
