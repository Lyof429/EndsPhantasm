package net.lyof.phantasm.entity.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lyof.phantasm.entity.custom.CrystieEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CrystieModel<T extends CrystieEntity> extends HierarchicalModel<T> {
	private final ModelPart main;
	private final ModelPart wingsleft;
	private final ModelPart wingsright;

	public CrystieModel(ModelPart root) {
		this.main = root.getChild("primary");
		this.wingsleft = main.getChild("wings").getChild("left");
		this.wingsright = main.getChild("wings").getChild("right");
	}

	public static LayerDefinition getTexturedModelData() {
		MeshDefinition modelData = new MeshDefinition();
		PartDefinition modelPartData = modelData.getRoot();
		PartDefinition main = modelPartData.addOrReplaceChild("primary", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		//ModelPartData spike = primary.addChild("spike", ModelPartBuilder.create().uv(12, 12).cuboid(-3.0F, -6.0F, 0.0F, 6.0F, 7.0F, 0.0F, new Dilation(0.0F))
		//		.uv(0, 6).cuboid(0.0F, -6.0F, -3.0F, 0.0F, 7.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -7.0F, 0.0F));

		PartDefinition wings = main.addOrReplaceChild("wings", CubeListBuilder.create(), PartPose.offset(0.0F, -7.0F, 0.0F));

		PartDefinition left = wings.addOrReplaceChild("left", CubeListBuilder.create().texOffs(0, 19).mirror().addBox(2.0F, -1.0F, 2.0F, 6.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(12, 19).mirror().addBox(2.0F, 4.0F, 2.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition right = wings.addOrReplaceChild("right", CubeListBuilder.create().texOffs(0, 19).addBox(-8.0F, -1.0F, 2.0F, 6.0F, 5.0F, 0.0F, new CubeDeformation(0.0F))
				.texOffs(12, 19).addBox(-5.0F, 4.0F, 2.0F, 3.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		return LayerDefinition.create(modelData, 32, 32);
	}

	@Override
	public void setupAnim(CrystieEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.wingsleft.yRot = (float) Math.cos(0.01 * ageInTicks * 180 / Math.PI) / 3;
		this.wingsright.yRot = (float) -Math.cos(0.01 * ageInTicks * 180 / Math.PI) / 3;
	}

	@Override
	public void renderToBuffer(PoseStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		main.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return main;
	}
}