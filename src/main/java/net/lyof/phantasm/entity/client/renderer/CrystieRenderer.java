package net.lyof.phantasm.entity.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lyof.phantasm.Phantasm;
import net.lyof.phantasm.entity.client.ModModelLayers;
import net.lyof.phantasm.entity.client.model.CrystieModel;
import net.lyof.phantasm.entity.custom.CrystieEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class CrystieRenderer extends MobRenderer<CrystieEntity, CrystieModel<CrystieEntity>> {
    private static final ResourceLocation TEXTURE = Phantasm.MOD.makeID("textures/entity/crystie/crystie.png");

    public CrystieRenderer(EntityRendererProvider.Context context) {
        super(context, new CrystieModel<>(context.bakeLayer(ModModelLayers.CRYSTIE)), 0.6f);
        this.addLayer(new EyesLayer<>(this) {
            @Override
            public RenderType renderType() {
                return RenderType.eyes(TEXTURE);
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(CrystieEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(CrystieEntity mobEntity, float f, float g, PoseStack matrixStack, MultiBufferSource vertexConsumerProvider, int i) {
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
