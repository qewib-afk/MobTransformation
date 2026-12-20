package net.qewib.mobtransformation.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/**
 * Uses Minecraft's own baked mob geometry. This keeps every mob's original
 * UV layout and avoids stretching one mob's texture over another model.
 */
public final class DisguiseModel extends EntityModel<AvatarRenderState> {
    private final String form;

    public DisguiseModel(ModelPart root, String form) {
        super(root);
        this.form = form;
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = state.walkAnimationPos * 0.6662F;
        float speed = Math.min(state.walkAnimationSpeed, 1.0F);
        float headYaw = state.yRot * ((float) Math.PI / 180.0F);
        float headPitch = state.xRot * ((float) Math.PI / 180.0F);

        switch (form) {
            case "zombie", "skeleton", "enderman" -> animateHumanoid(root, walk, speed, headYaw, headPitch);
            case "creeper" -> animateCreeper(root, walk, speed, headYaw, headPitch);
            case "spider" -> animateSpider(root, state.ageInTicks);
            case "wolf", "cow" -> animateQuadruped(root, walk, speed, headYaw, headPitch, form.equals("wolf"));
            case "bat" -> animateBat(root, state.ageInTicks, headYaw, headPitch);
            case "warden" -> animateWarden(root, walk, speed, headYaw, headPitch, state.ageInTicks);
            default -> { }
        }
    }

    private static void animateHumanoid(ModelPart root, float walk, float speed, float yaw, float pitch) {
        ModelPart head = root.getChild("head");
        head.yRot = yaw;
        head.xRot = pitch;
        root.getChild("right_arm").xRot = (float) Math.cos(walk) * 2.0F * speed * 0.5F;
        root.getChild("left_arm").xRot = (float) Math.cos(walk + Math.PI) * 2.0F * speed * 0.5F;
        root.getChild("right_leg").xRot = (float) Math.cos(walk + Math.PI) * 1.4F * speed;
        root.getChild("left_leg").xRot = (float) Math.cos(walk) * 1.4F * speed;
    }

    private static void animateCreeper(ModelPart root, float walk, float speed, float yaw, float pitch) {
        root.getChild("head").yRot = yaw;
        root.getChild("head").xRot = pitch;
        root.getChild("right_hind_leg").xRot = (float) Math.cos(walk) * 1.4F * speed;
        root.getChild("left_hind_leg").xRot = (float) Math.cos(walk + Math.PI) * 1.4F * speed;
        root.getChild("right_front_leg").xRot = (float) Math.cos(walk + Math.PI) * 1.4F * speed;
        root.getChild("left_front_leg").xRot = (float) Math.cos(walk) * 1.4F * speed;
    }

    private static void animateQuadruped(ModelPart root, float walk, float speed, float yaw, float pitch, boolean wolf) {
        root.getChild("head").yRot = yaw;
        root.getChild("head").xRot = pitch;
        root.getChild("right_hind_leg").xRot = (float) Math.cos(walk) * 1.4F * speed;
        root.getChild("left_hind_leg").xRot = (float) Math.cos(walk + Math.PI) * 1.4F * speed;
        root.getChild("right_front_leg").xRot = (float) Math.cos(walk + Math.PI) * 1.4F * speed;
        root.getChild("left_front_leg").xRot = (float) Math.cos(walk) * 1.4F * speed;
        if (wolf) root.getChild("tail").xRot = 0.6F;
    }

    private static void animateSpider(ModelPart root, float age) {
        float swing = age * 0.25F;
        String[] legs = {
            "right_hind_leg", "left_hind_leg",
            "right_middle_hind_leg", "left_middle_hind_leg",
            "right_middle_front_leg", "left_middle_front_leg",
            "right_front_leg", "left_front_leg"
        };
        for (int i = 0; i < legs.length; i++) {
            ModelPart leg = root.getChild(legs[i]);
            float side = (i & 1) == 0 ? 1.0F : -1.0F;
            leg.zRot = side * ((float) Math.PI / 4.0F
                + (float) Math.cos(swing + i * 0.8F) * 0.12F);
            leg.yRot = side * ((float) Math.sin(swing + i * 0.8F) * 0.08F);
        }
    }

    private static void animateBat(ModelPart root, float age, float yaw, float pitch) {
        root.getChild("head").yRot = yaw;
        root.getChild("head").xRot = pitch;
        float flap = (float) Math.sin(age * 0.8F) * 0.7F;
        root.getChild("right_wing").zRot = flap;
        root.getChild("left_wing").zRot = -flap;
        root.getChild("right_wing_tip").zRot = flap * 0.5F;
        root.getChild("left_wing_tip").zRot = -flap * 0.5F;
    }

    private static void animateWarden(ModelPart root, float walk, float speed, float yaw, float pitch, float age) {
        ModelPart bone = root.getChild("bone");
        ModelPart head = bone.getChild("head");
        head.yRot = yaw;
        head.xRot = pitch + (float) Math.sin(age * 0.08F) * 0.025F;
        bone.getChild("right_arm").xRot = (float) Math.cos(walk) * 0.65F * speed;
        bone.getChild("left_arm").xRot = (float) Math.cos(walk + Math.PI) * 0.65F * speed;
        bone.getChild("right_leg").xRot = (float) Math.cos(walk + Math.PI) * 0.8F * speed;
        bone.getChild("left_leg").xRot = (float) Math.cos(walk) * 0.8F * speed;
        bone.getChild("right_tendril").zRot = (float) Math.sin(age * 0.12F) * 0.12F;
        bone.getChild("left_tendril").zRot = (float) Math.sin(age * 0.12F + Math.PI) * 0.12F;
    }
}
