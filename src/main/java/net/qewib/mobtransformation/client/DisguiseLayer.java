package net.qewib.mobtransformation.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

/** Uses only the selected vanilla mob mesh; player armor and skin layers are bypassed. */
public final class DisguiseLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private record FormModel(DisguiseModel model, Identifier texture) {}
    private static final Map<String, FormModel> FIRST_PERSON_MODELS = new HashMap<>();
    private final Map<String, FormModel> forms = new HashMap<>();

    public DisguiseLayer(AvatarRenderer<AbstractClientPlayer> parent, EntityModelSet models) {
        super(parent);
        add(models, "zombie", ModelLayers.ZOMBIE, "zombie/zombie.png");
        add(models, "skeleton", ModelLayers.SKELETON, "skeleton/skeleton.png");
        add(models, "spider", ModelLayers.SPIDER, "spider/spider.png");
        add(models, "wolf", ModelLayers.WOLF, "wolf/wolf.png");
        add(models, "cow", ModelLayers.COW, "cow/cow_temperate.png");
        add(models, "creeper", ModelLayers.CREEPER, "creeper/creeper.png");
        add(models, "enderman", ModelLayers.ENDERMAN, "enderman/enderman.png");
        add(models, "bat", ModelLayers.BAT, "bat.png");
        add(models, "warden", ModelLayers.WARDEN, "warden/warden.png");
    }

    private void add(EntityModelSet models, String form,
                     net.minecraft.client.model.geom.ModelLayerLocation layer, String texture) {
        FormModel model = new FormModel(new DisguiseModel(models.bakeLayer(layer), form),
            Identifier.fromNamespaceAndPath("minecraft", "textures/entity/" + texture));
        forms.put(form, model);
        FIRST_PERSON_MODELS.put(form, model);
    }

    public static boolean renderPlayer(AvatarRenderState state, PoseStack poseStack,
                                       SubmitNodeCollector collector, String form) {
        FormModel selected = FIRST_PERSON_MODELS.get(form);
        if (selected == null) return false;
        selected.model().setupAnim(state);
        // RenderPlayerEvent.Pre is fired before AvatarRenderer applies the
        // LivingEntityRenderer model transforms. Reproduce the vanilla mob
        // transform here, otherwise baked mob geometry appears upside down.
        poseStack.pushPose();
        poseStack.scale(state.scale, state.scale, state.scale);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - state.bodyRot));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        collector.order(1).submitModel(selected.model(), state, poseStack,
            RenderTypes.entityCutout(selected.texture()), state.lightCoords,
            OverlayTexture.NO_OVERLAY, -1, null, 0, null);
        poseStack.popPose();
        return true;
    }

    public static boolean renderFirstPersonArm(RenderArmEvent<?> event, String form) {
        FormModel selected = FIRST_PERSON_MODELS.get(form);
        if (selected == null) return false;
        var arm = selected.model().firstPersonArm(event.getArm() == HumanoidArm.RIGHT);
        if (arm == null) return false;
        var playerArm = event.getArmPart();
        arm.x = playerArm.x; arm.y = playerArm.y; arm.z = playerArm.z;
        arm.xRot = playerArm.xRot; arm.yRot = playerArm.yRot; arm.zRot = playerArm.zRot;
        event.setCanceled(true);
        event.getSubmitNodeCollector().order(1).submitModelPart(arm, event.getPoseStack(),
            RenderTypes.entityCutout(selected.texture()), event.getLightCoords(),
            OverlayTexture.NO_OVERLAY, null);
        return true;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        FormModel selected = forms.get(ClientFormState.form(state.id));
        if (selected == null) return;
        selected.model().setupAnim(state);
        collector.order(1).submitModel(selected.model(), state, poseStack,
            RenderTypes.entityCutout(selected.texture()), light, OverlayTexture.NO_OVERLAY,
            -1, null, 0, null);
    }
}
