package net.lyof.phantasm.entity.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.lyof.phantasm.Phantasm;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SlimeRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Slime;

public class SourSludgeRenderer extends SlimeRenderer {
    private static final ResourceLocation TEXTURE = Phantasm.MOD.makeID("textures/entity/sour_sludge/sour_sludge.png");

    public SourSludgeRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Slime slimeEntity) {
        return TEXTURE;
    }

    @Override
    protected void scale(Slime slime, PoseStack matrices, float f) {
        super.scale(slime, matrices, f);
        //matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(Phantasm.log(slime.getMovementSpeed())));
    }
}
