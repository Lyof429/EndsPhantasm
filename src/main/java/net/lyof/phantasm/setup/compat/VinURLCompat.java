package net.lyof.phantasm.setup.compat;

import com.vinurl.client.FileSound;
import com.vinurl.client.KeyListener;
import com.vinurl.client.SoundManager;
import com.vinurl.client.VinURLClient;
import com.vinurl.exe.Executable;
import com.vinurl.util.Constants;
import net.lyof.phantasm.entity.custom.PolyppieEntity;
import net.lyof.phantasm.sound.SongHandler;
import net.lyof.phantasm.sound.custom.PolyppieSoundInstance;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class VinURLCompat {
    public static Component getDescription(ItemStack stack) {
        String fileName = SoundManager.hashURL(stack.getOrCreateTag().getString("music_url"));
        if (fileName.isEmpty())
            return Component.empty();
        return Component.literal(SoundManager.getDescription(fileName)).withStyle(ChatFormatting.GRAY);
    }

    public static boolean isVinURLDisc(ItemStack stack) {
        return stack.is(Constants.CUSTOM_RECORD);
    }

    public static void playSound(int id) {
        TickableSoundInstance soundInstance = SongHandler.instance.get(id);
        if (soundInstance instanceof FileSound fileSound) {
            VinURLClient.CLIENT.getSoundManager().play(soundInstance);
            VinURLClient.CLIENT.gui.setNowPlaying(Component.literal(SoundManager.getDescription(fileSound.fileName)));
        }
    }

    public static void queueSound(String fileName, int id) {
        Executable.YT_DLP.getProcessStream(fileName + "/download").subscribe(String.valueOf(id)).onComplete(() -> {
            playSound(id);
        }).start();
    }


    public static void playSound(PolyppieEntity polyppie, int soundKey, ItemStack item, Minecraft client) {
        String url = item.getOrCreateTag().getString(Constants.URL_KEY);
        String fileName = SoundManager.hashURL(url);

        if (client.player != null && url != null && !url.isEmpty()) {
            SongHandler.instance.add(soundKey, new PolyppieUrlSoundInstance(fileName, polyppie));

            if (Executable.YT_DLP.isProcessRunning(fileName + "/download"))
                queueSound(fileName, soundKey);
            else if (SoundManager.getAudioFile(fileName).exists())
                playSound(soundKey);
            else {
                if (VinURLClient.CONFIG.downloadEnabled()) {
                    List<String> whitelist = VinURLClient.CONFIG.urlWhitelist();
                    String baseURL = SoundManager.getBaseURL(url);
                    if (whitelist.stream().anyMatch(url::startsWith)) {
                        SoundManager.downloadSound(url, fileName);
                        queueSound(fileName, soundKey);
                        return;
                    }

                    client.player.displayClientMessage(Component.literal("Press ")
                            .append(Component.literal(KeyListener.getHotKey()).withStyle(ChatFormatting.YELLOW))
                            .append(" to whitelist ").append(Component.literal(baseURL).withStyle(ChatFormatting.YELLOW)), true);
                    KeyListener.waitForKeyPress().thenAccept((confirmed) -> {
                        if (confirmed) {
                            whitelist.add(baseURL);
                            VinURLClient.CONFIG.save();
                            SoundManager.downloadSound(url, fileName);
                            queueSound(fileName, soundKey);
                        }
                    });
                }
            }
        }
    }


    // Reimplementation of EntityTrackingSoundInstance using a VinURL FileSound
    public static class PolyppieUrlSoundInstance extends FileSound implements PolyppieSoundInstance {
        protected Entity entity;
        protected boolean done;

        public PolyppieUrlSoundInstance(String fileName, Entity entity) {
            super(fileName, entity.position(), false);
            this.entity = entity;
            this.done = false;
        }

        @Override
        public Entity getEntity() {
            return this.entity;
        }

        @Override
        public void setPos(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        @Override
        public boolean isStopped() {
            return this.done;
        }

        @Override
        public void update(Entity entity) {
            this.entity = entity;
        }

        @Override
        public void setFinished() {
            this.done = true;
            this.looping = false;
        }
    }
}
