package net.lyof.phantasm.entity.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.lcc.sollib.core.Identifier;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.block.ModBlocks;
import net.lyof.phantasm.block.challenge.Challenge;
import net.lyof.phantasm.block.custom.ChallengeRuneBlock;
import net.lyof.phantasm.block.entity.ChallengeRuneBlockEntity;
import net.lyof.phantasm.config.ConfigEntries;
import net.lyof.phantasm.entity.access.Challenger;
import net.lyof.phantasm.util.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class ChallengeRuneRenderer implements BlockEntityRenderer<ChallengeRuneBlockEntity> {
    private final BlockRenderDispatcher blockRenderer;

    public ChallengeRuneRenderer(BlockEntityRendererProvider.Context context) {
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    public boolean shouldRenderOffScreen(ChallengeRuneBlockEntity entity) {
        return true;
    }

    @Override
    public int getViewDistance() {
        return 256;
    }

    @Override
    public boolean shouldRender(ChallengeRuneBlockEntity entity, Vec3 vec3d) {
        return Vec3.atCenterOf(entity.getBlockPos()).multiply(1.0, 0.0, 1.0).closerThan(vec3d.multiply(1.0, 0.0, 1.0), this.getViewDistance());
    }


    public static final ResourceLocation TOWER_BASE_TEXTURE = Identifier.of("minecraft", "textures/block/obsidian.png");
    public static final ResourceLocation RUNE_BARRIER_TEXTURE = Phantasm.MOD.makeID("textures/particle/rune_barrier.png");

    @Override
    public void render(ChallengeRuneBlockEntity self, float tickDelta, PoseStack matrices,
                       MultiBufferSource vertexConsumers, int light, int overlay) {

        Level world = self.getLevel();
        BlockPos pos = self.getBlockPos();
        if (world == null) return;
        Player player = Minecraft.getInstance().player;

        BlockState state = ModBlocks.CHALLENGE_RUNE.get().defaultBlockState()
                .setValue(ChallengeRuneBlock.COMPLETED, self.hasCompleted(player));


        matrices.pushPose();

        // Base block
        this.blockRenderer.getModelRenderer().tesselateBlock(world, this.blockRenderer.getBlockModel(state), state, pos,
                matrices, vertexConsumers.getBuffer(RenderType.solid()), true, world.random,
                state.getSeed(pos), OverlayTexture.NO_OVERLAY);

        // Tower base
        if (self.renderBase) {
            light = LevelRenderer.getLightColor(world, pos.atY(-20));

            matrices.pushPose();
            matrices.translate(0, -pos.getY(), 0);

            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    6, 7, -512, 0, -3, 4);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -6, -5, -512, 0, -3, 4);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -3, 4, -512, 0, 6, 7);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -3, 4, -512, 0, -6, -5);

            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    5, 6, -512, 0, 4, 5);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    4, 5, -512, 0, 5, 6);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    5, 6, -512, 0, -4, -3);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    4, 5, -512, 0, -5, -4);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -5, -4, -512, 0, 4, 5);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -4, -3, -512, 0, 5, 6);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -5, -4, -512, 0, -4, -3);
            RenderHelper.renderCube(matrices, vertexConsumers, TOWER_BASE_TEXTURE, light,
                    -4, -3, -512, 0, -5, -4);

            matrices.popPose();
        }

        if (self.isChallengeRunning()) {
            // Sky
            if (player instanceof Challenger challenger && challenger.isInRange(self)) {
                matrices.pushPose();

                float radius = Challenge.R * Math.min(40, self.tick + tickDelta) / 40f;

                if (ConfigEntries.altChallengeBarrier) {
                    matrices.mulPose(Axis.YP.rotationDegrees(self.tick + tickDelta));

                    RenderHelper.renderCube(matrices, vertexConsumers.getBuffer(RenderType.eyes(RUNE_BARRIER_TEXTURE)), light,
                            -radius, radius + 1, -radius * 0.5f, radius * 1.5f + 1, -radius, radius + 1, true);
                }
                else {
                    RenderHelper.renderCube(matrices, vertexConsumers.getBuffer(RenderType.endPortal()), light,
                            -radius, radius + 1, -radius * 0.5f, radius * 1.5f + 1, -radius, radius + 1, true);
                }

                matrices.popPose();
            }

            /*matrices.push();
            matrices.scale(4, 4, 4);
            this.blockRenderer.getModelRenderer().render(world, this.blockRenderer.getModel(state), state, pos,
                    matrices, vertexConsumers.getBuffer(RenderLayer.getEyes(TOWER_BASE_TEXTURE)), true, world.random,
                    state.getRenderingSeed(pos), OverlayTexture.DEFAULT_UV);
            matrices.pop();*/

            /*BeaconBlockEntityRenderer.renderBeam(matrices, vertexConsumers, BeaconBlockEntityRenderer.BEAM_TEXTURE, tickDelta,
                    1, self.getWorld().getTime(), 0, BeaconBlockEntityRenderer.MAX_BEAM_HEIGHT,
                    new float[]{0.5f, 0f, 0.7f}, 0.2f, 0.25f);*/
        }

        matrices.popPose();
    }
}
