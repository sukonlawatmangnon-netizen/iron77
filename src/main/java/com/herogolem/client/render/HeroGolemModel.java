package com.herogolem.client.render;

import com.herogolem.entity.HeroGolemEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Built on the vanilla iron golem geometry (ModelLayers.IRON_GOLEM) so the knight keeps
 * the classic golem silhouette and normal golem gait, but bound to our own entity type.
 */
public class HeroGolemModel extends HierarchicalModel<HeroGolemEntity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public HeroGolemModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(HeroGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        float walk = Mth.triangleWave(limbSwing, 13.0F) * limbSwingAmount;
        this.rightLeg.xRot = -1.5F * walk;
        this.leftLeg.xRot = 1.5F * walk;
        this.rightLeg.yRot = 0.0F;
        this.leftLeg.yRot = 0.0F;
        this.rightArm.xRot = 1.2F * walk;
        this.leftArm.xRot = -1.2F * walk;
        boolean fighting = entity.getTarget() != null || entity.isLastStand() || entity.isAscended();
        if (fighting) {
            float swing = Mth.cos(ageInTicks * 0.22F) * 0.35F;
            this.rightArm.xRot = -1.1F + swing;
            this.leftArm.xRot = -1.1F - swing;
            this.rightArm.zRot = -0.18F;
            this.leftArm.zRot = 0.18F;
        } else {
            this.rightArm.zRot = 0.0F;
            this.leftArm.zRot = 0.0F;
        }
        if (entity.isEmergency()) {
            this.head.xRot -= 0.12F;
        }
    }
}
