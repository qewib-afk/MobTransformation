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
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;

/** Renders the real vanilla mob mesh and its matching vanilla texture over the avatar. */
public final class DisguiseLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private record FormModel(DisguiseModel model, Identifier texture) {}

    private final Map<String, FormModel> forms = new HashMap<>();

    public DisguiseLayer(AvatarRenderer<AbstractClientPlayer> parent, EntityModelSet models) {
        super(parent);
        add(models, "zombie", ModelLayers.ZOMBIE, "zombie/zombie.png");
        add(models, "skeleton", ModelLayers.SKELETON, "skeleton/skeleton.png");
        add(models, "spider", ModelLayers.SPIDER, "spider/spider.png");
        add(models, "wolf", ModelLayers.WOLF, "wolf/wolf.png");
        add(models, "cow", ModelLayers.COW, "cow/cow.png");
        add(models, "creeper", ModelLayers.CREEPER, "creeper/creeper.png");
        add(models, "enderman", ModelLayers.ENDERMAN, "enderman/enderman.png");
        add(models, "bat", ModelLayers.BAT, "bat.png");
        add(models, "warden", ModelLayers.WARDEN, "warden/warden.png");
    }

    private void add(EntityModelSet models, String form,
                     net.minecraft.client.model.geom.ModelLayerLocation layer, String texture) {
        forms.put(form, new FormModel(
            new DisguiseModel(models.bakeLayer(layer), form),
            Identifier.fromNamespaceAndPath("minecraft", "textures/entity/" + texture)));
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
