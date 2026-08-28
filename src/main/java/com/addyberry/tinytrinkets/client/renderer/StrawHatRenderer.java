package com.addyberry.tinytrinkets.client.renderer;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.common.util.Lazy;

public class StrawHatRenderer implements IClientItemExtensions {
    public static final ResourceLocation TEXTURE_LOCATION = TinyTrinkets.location("textures/armor/straw_hat.png");
    final Lazy<Model> model;

    public StrawHatRenderer() {
        this.model = Lazy.of(() -> {
            EntityModelSet modelSet = Minecraft.getInstance().getEntityModels();
            return new StrawHatRenderer.Model(modelSet.bakeLayer(Model.LAYER_LOCATION));
        });
    }

    @Override
    public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
        return equipmentSlot == EquipmentSlot.HEAD ? model.get() : original;
    }

    @Override
    public void setupModelAnimations(LivingEntity livingEntity, ItemStack itemStack, EquipmentSlot equipmentSlot, net.minecraft.client.model.Model model, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (equipmentSlot != EquipmentSlot.LEGS && model instanceof Model strawHatModel) {
            strawHatModel.setupAnim(livingEntity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        }
        IClientItemExtensions.super.setupModelAnimations(livingEntity, itemStack, equipmentSlot, model, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
    }

    public static class Model extends HumanoidModel<LivingEntity> {
        public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(TinyTrinkets.location( "straw_hat"), "main");
        private final ModelPart hat;

        public Model(ModelPart root) {
            super(root);
            this.hat = head.getChild("hat");
        }

        public static LayerDefinition createMesh() {
            MeshDefinition meshdefinition = HumanoidModel.createMesh(LayerDefinitions.OUTER_ARMOR_DEFORMATION, 0.0F);
            PartDefinition root = meshdefinition.getRoot();

            PartDefinition head = root
                    .addOrReplaceChild(
                    "hat",
                    CubeListBuilder.create()
                            .texOffs(0, 0)
                            .addBox(-12.0F, -10.0F, 4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F))
                            .texOffs(-16, 16)
                            .addBox(-16.0F, -6.0F, 0.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 24.0F, -8.0F));

            return LayerDefinition.create(meshdefinition, 64, 64);
        }

        @Override
        public void setupAnim(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
            super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        }
    }
}
