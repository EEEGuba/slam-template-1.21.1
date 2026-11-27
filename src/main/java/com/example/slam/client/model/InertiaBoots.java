package com.example.slam.client.model;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class InertiaBoots extends HumanoidModel<LivingEntity> {

	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(
					ResourceLocation.fromNamespaceAndPath(
							"slam",
							"inertia_boots"
					),
					"main"
			);
	private final ModelPart BootLeft;
	public final ModelPart FlywheelL;

	private final ModelPart BootRight;
	public final ModelPart FlywheelR;

	public InertiaBoots(ModelPart root) {

		super(root);

		this.BootLeft = this.leftLeg.getChild("BootLeft");
		this.FlywheelL = this.BootLeft.getChild("FlywheelL");

		this.BootRight = this.rightLeg.getChild("BootRight");
		this.FlywheelR = this.BootRight.getChild("FlywheelR");
	}

	public static LayerDefinition createBodyLayer() {

		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		//empties for human model
		partdefinition.addOrReplaceChild("head",CubeListBuilder.create(),PartPose.ZERO);
		partdefinition.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
		partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
		//l e g
		PartDefinition rightLeg = partdefinition.addOrReplaceChild(
				"right_leg", CubeListBuilder.create(),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		PartDefinition leftLeg = partdefinition.addOrReplaceChild(
				"left_leg", CubeListBuilder.create(),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		PartDefinition BootLeft = leftLeg.addOrReplaceChild("BootLeft", CubeListBuilder.create().texOffs(0, 0).addBox(0.25F, -6.0F, -1.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(30, 26).addBox(-2.0F, -2.0F, -1.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 28).addBox(-2.0F, -5.0F, -1.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(-2.25F, -6.0F, -1.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.1F, 12.0F, 0.0F));

		PartDefinition cube_r1 = BootLeft.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(14, 28).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.6658F, 3.0303F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r2 = BootLeft.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(30, 6).addBox(-4.0F, -6.0F, 1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 0).addBox(-6.0F, -6.0F, 1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -2.0F, 2.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r3 = BootLeft.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 26).addBox(-2.0F, -2.0F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 21).addBox(0.0F, -2.0F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 2.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition FlywheelL = BootLeft.addOrReplaceChild("FlywheelL", CubeListBuilder.create(), PartPose.offset(-0.5F, -3.0F, 6.0F));

		PartDefinition cube_r4 = FlywheelL.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 20).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r5 = FlywheelL.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(20, 8).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.3126F, 0.0F, 0.0F));

		PartDefinition BootRight = rightLeg.addOrReplaceChild("BootRight", CubeListBuilder.create().texOffs(0, 10).addBox(1.25F, -6.0F, -1.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(30, 24).addBox(-1.0F, -5.0F, -1.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 10).addBox(-1.25F, -6.0F, -1.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(30, 30).addBox(-1.0F, -2.0F, -1.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.1F, 12.0F, 0.0F));

		PartDefinition cube_r6 = BootRight.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(30, 18).addBox(3.0F, -6.0F, 1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(30, 12).addBox(5.0F, -6.0F, 1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -2.0F, 2.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r7 = BootRight.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 28).addBox(1.0F, -2.0F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(20, 16).addBox(3.0F, -2.0F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, 2.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r8 = BootRight.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(10, 28).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.6658F, 3.0303F, -0.3054F, 0.0F, 0.0F));

		PartDefinition FlywheelR = BootRight.addOrReplaceChild("FlywheelR", CubeListBuilder.create(), PartPose.offset(0.5F, -3.0F, 6.0F));

		PartDefinition cube_r9 = FlywheelR.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(10, 20).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r10 = FlywheelR.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(20, 0).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.3126F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}
	public void setFlywheelRotations(float left, float right) {

		FlywheelL.xRot = left;

		FlywheelR.xRot = right;
	}
}