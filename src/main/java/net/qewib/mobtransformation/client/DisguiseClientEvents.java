package net.qewib.mobtransformation.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.qewib.mobtransformation.network.FormSyncPayload;

public final class DisguiseClientEvents {
    private static final Map<ModelPart, Boolean> PREVIOUS_VISIBILITY = new IdentityHashMap<>();

    private DisguiseClientEvents() {}

    public static void registerPayloads(RegisterClientPayloadHandlersEvent event) {
        event.register(FormSyncPayload.TYPE, (payload, context) -> {
            ClientFormState.set(payload.entityId(), payload.form());
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.level != null) {
                var entity = minecraft.level.getEntity(payload.entityId());
                if (entity != null) entity.refreshDimensions();
            }
        });
    }

    public static void registerModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DisguiseModel.LAYER, DisguiseModel::createBodyLayer);
    }

    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) {
            AvatarRenderer<AbstractClientPlayer> renderer = event.getPlayerRenderer(skin);
            if (renderer != null) renderer.addLayer(new DisguiseLayer(renderer, event.getEntityModels()));
        }
    }

    public static void onSize(EntityEvent.Size event) {
        if (!(event.getEntity() instanceof AbstractClientPlayer player)) return;
        // EntityEvent.Size fires from Entity's constructor before the entity receives
        // a runtime ID. A client player can therefore throw here during world login.
        final int entityId;
        try {
            entityId = player.getId();
        } catch (IllegalStateException notYetAddedToLevel) {
            return;
        }
        String form = ClientFormState.form(entityId);
        if (form.equals("human")) return;
        if (event.getPose() != Pose.STANDING && event.getPose() != Pose.CROUCHING) return;
        float width, height, eye;
        switch (form) {
            case "spider" -> { width = 1.35F; height = 0.9F; eye = 0.72F; }
            case "bat" -> { width = 0.55F; height = 0.9F; eye = 0.68F; }
            case "wolf" -> { width = 0.75F; height = 0.95F; eye = 0.72F; }
            case "cow" -> { width = 0.9F; height = 1.4F; eye = 1.15F; }
            case "enderman" -> { width = 0.6F; height = 2.9F; eye = 2.55F; }
            case "warden" -> { width = 0.9F; height = 2.9F; eye = 2.45F; }
            case "creeper" -> { width = 0.6F; height = 1.7F; eye = 1.45F; }
            case "skeleton" -> { width = 0.6F; height = 1.99F; eye = 1.74F; }
            default -> { width = 0.6F; height = 1.95F; eye = 1.62F; }
        }
        if (event.getPose() == Pose.CROUCHING) {
            height = Math.min(height, 1.5F);
            eye = Math.min(eye, 1.27F);
        }
        event.setNewSize(EntityDimensions.scalable(width, height).withEyeHeight(eye));
    }


    public static void renderFirstPersonArm(RenderArmEvent<?> event) {
        String form = ClientFormState.form(event.getAvatar().getId());
        if (form.equals("human")) return;

        // Never show the player's Steve/Alex arm while disguised.
        event.setCanceled(true);

        // Humanoid disguises can reuse the arm pose, but render with the mob skin.
        String texturePath = switch (form) {
            case "zombie" -> "zombie/zombie.png";
            case "skeleton" -> "skeleton/skeleton.png";
            case "creeper" -> "creeper/creeper.png";
            case "enderman" -> "enderman/enderman.png";
            case "warden" -> "warden/warden.png";
            default -> null;
        };
        if (texturePath == null) return;

        var texture = net.minecraft.resources.Identifier.fromNamespaceAndPath(
            "minecraft", "textures/entity/" + texturePath);
        event.getSubmitNodeCollector().submitModelPart(
            event.getArmPart(), event.getPoseStack(), RenderTypes.entityCutout(texture),
            event.getLightCoords(), OverlayTexture.NO_OVERLAY, null);
    }

    public static void beforePlayer(RenderPlayerEvent.Pre<?> event) {
        PREVIOUS_VISIBILITY.clear();
        if (ClientFormState.form(event.getEntity().getId()).equals("human")) return;

        for (ModelPart part : event.getRenderer().getModel().allParts()) {
            PREVIOUS_VISIBILITY.put(part, part.visible);
            part.visible = false;
        }
    }

    public static void afterPlayer(RenderPlayerEvent.Post<?> event) {
        for (Map.Entry<ModelPart, Boolean> entry : PREVIOUS_VISIBILITY.entrySet()) {
            entry.getKey().visible = entry.getValue();
        }
        PREVIOUS_VISIBILITY.clear();
    }
}