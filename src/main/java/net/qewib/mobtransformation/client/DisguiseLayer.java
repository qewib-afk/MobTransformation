package net.qewib.mobtransformation.client;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.player.AbstractClientPlayer;
import com.mojang.blaze3d.vertex.PoseStack;

/** Draws the selected mob geometry over the avatar renderer. */
public final class DisguiseLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private final DisguiseModel disguise;

    public DisguiseLayer(AvatarRenderer<AbstractClientPlayer> parent, EntityModelSet models) {
        super(parent);
        this.disguise = new DisguiseModel(models.bakeLayer(DisguiseModel.LAYER));
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        String form = ClientFormState.form(state.id);
        if (form.equals("human")) return;
        disguise.show(form);
        disguise.setupAnim(state);
        Identifier texture = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/" + switch (form) {
            case "zombie" -> "zombie/zombie.png";
            case "skeleton" -> "skeleton/skeleton.png";
            case "spider" -> "spider/spider.png";
            case "wolf" -> "wolf/wolf.png";
            case "cow" -> "cow/cow.png";
            case "creeper" -> "creeper/creeper.png";
            case "enderman" -> "enderman/enderman.png";
            case "bat" -> "bat.png";
            case "warden" -> "warden/warden.png";
            default -> "zombie/zombie.png";
        });
        collector.order(1).submitModel(disguise, state, poseStack,
            RenderType.entityCutoutNoCull(texture), light, OverlayTexture.NO_OVERLAY, -1, null, 0, null);
    }
}