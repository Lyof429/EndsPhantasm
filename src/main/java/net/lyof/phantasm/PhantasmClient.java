package net.lyof.phantasm;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.lcc.sollib.api.common.SolRegistries;
import net.lyof.phantasm.block.ModBlockEntities;
import net.lyof.phantasm.entity.ModEntities;
import net.lyof.phantasm.entity.client.ModModelLayers;
import net.lyof.phantasm.entity.client.model.BehemothModel;
import net.lyof.phantasm.entity.client.model.CrystieModel;
import net.lyof.phantasm.entity.client.model.PolyppieModel;
import net.lyof.phantasm.entity.client.renderer.*;
import net.lyof.phantasm.particle.ModParticles;
import net.lyof.phantasm.particle.custom.ZzzParticle;
import net.lyof.phantasm.setup.ModPackets;
import net.lyof.phantasm.setup.ModRuntime;
import net.lyof.phantasm.setup.ReloadListener;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class PhantasmClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModRuntime.load();
        registerPackets();

        registerRenderers();
        ParticleFactoryRegistry.getInstance().register(ModParticles.ZZZ, ZzzParticle.Factory::new);

        SolRegistries.Data.RELOAD.register(new ReloadListener.Client());
    }

    private static void registerRenderers() {
        ModEntities.CRYSTIE.addRenderer(CrystieRenderer::new)
                .addModelLayer(ModModelLayers.CRYSTIE, CrystieModel::getTexturedModelData);
        ModEntities.BEHEMOTH.addRenderer(BehemothRenderer::new)
                .addModelLayer(ModModelLayers.BEHEMOTH, BehemothModel::getTexturedModelData);
        ModEntities.POLYPPIE.addRenderer(PolyppieRenderer::new)
                .addModelLayer(ModModelLayers.POLYPPIE, PolyppieModel::getTexturedModelData);
        ModEntities.SOUR_SLUDGE.addRenderer(SourSludgeRenderer::new);
        ModEntities.CHORAL_ARROW.addRenderer(ChoralArrowRenderer::new);

        BlockEntityRenderers.register(ModBlockEntities.CHALLENGE_RUNE, ChallengeRuneRenderer::new);
    }

    private static void registerPackets() {
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.INITIALIZE, ModPackets.Client::initialize);

        ClientPlayNetworking.registerGlobalReceiver(ModPackets.BEHEMOTH_WAKES_UP, ModPackets.Client::behemothWakesUp);

        ClientPlayNetworking.registerGlobalReceiver(ModPackets.CHALLENGE_STARTS, ModPackets.Client::challengeStarts);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.CHALLENGE_ENDS, ModPackets.Client::challengeEnds);

        ClientPlayNetworking.registerGlobalReceiver(ModPackets.BEGIN_CUTSCENE_STARTS, ModPackets.Client::beginCutsceneStarts);

        ClientPlayNetworking.registerGlobalReceiver(ModPackets.POLYPPIE_SERVER_UPDATE, ModPackets.Client::polyppieServerUpdate);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.POLYPPIE_STARTS_BEING_CARRIED, ModPackets.Client::polyppieStartsBeingCarried);
        ClientPlayNetworking.registerGlobalReceiver(ModPackets.POLYPPIE_STOPS_BEING_CARRIED, ModPackets.Client::polyppieStopsBeingCarried);
    }
}
