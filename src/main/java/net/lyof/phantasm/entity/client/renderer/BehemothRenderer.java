package net.lyof.phantasm.entity.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.entity.client.ModModelLayers;
import net.lyof.phantasm.entity.client.model.BehemothModel;
import net.lyof.phantasm.entity.custom.BehemothEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BehemothRenderer extends MobRenderer<BehemothEntity, BehemothModel<BehemothEntity>> {
    private static final ResourceLocation TEXTURE = Phantasm.MOD.makeID("textures/entity/behemoth/behemoth.png");
    private static final ResourceLocation TEXTURE_ANGRY = Phantasm.MOD.makeID("textures/entity/behemoth/behemoth_angry.png");

    public BehemothRenderer(EntityRendererProvider.Context context) {
        super(context, new BehemothModel<>(context.bakeLayer(ModModelLayers.BEHEMOTH)), 0.6f);
    }

    @Override
    public ResourceLocation getTextureLocation(BehemothEntity entity) {
        return entity.isAngry() ? TEXTURE_ANGRY : TEXTURE;
    }

    @Override
    public void render(BehemothEntity entity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        super.render(entity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
