package net.qewib.mobtransformation.client;

import net.minecraft.client.renderer.entity.AvatarRenderer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.qewib.mobtransformation.network.FormSyncPayload;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.qewib.mobtransformation.MobTransformation;

@EventBusSubscriber(modid=MobTransformation.MOD_ID, value=Dist.CLIENT, bus=EventBusSubscriber.Bus.MOD)
public final class DisguiseClientEvents {
    private DisguiseClientEvents() {}
    @SubscribeEvent
    public static void registerPayloads(RegisterClientPayloadHandlersEvent event) {
        event.register(FormSyncPayload.TYPE, (payload, context) -> {
            ClientFormState.set(payload.entityId(), payload.form());
            var minecraft = net.minecraft.client.Minecraft.getInstance();
            if (minecraft.level != null) {
                var entity = minecraft.level.getEntity(payload.entityId());
                if (entity != null) entity.refreshDimensions();
            }
        });
    }
    @SubscribeEvent
    public static void registerModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.add(DisguiseModel.LAYER, DisguiseModel::createBodyLayer);
    }
    @SubscribeEvent
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        for (var skin : event.getSkins()) {
            AvatarRenderer<AbstractClientPlayer> renderer=event.getPlayerRenderer(skin);
            if(renderer!=null) renderer.addLayer(new DisguiseLayer(renderer,event.getEntityModels()));
        }
    }
}

@EventBusSubscriber(modid=MobTransformation.MOD_ID, value=Dist.CLIENT)
final class DisguiseRenderEvents {
    private DisguiseRenderEvents() {}
    @SubscribeEvent
    public static void onSize(EntityEvent.Size event) {
        if (!(event.getEntity() instanceof AbstractClientPlayer player)) return;
        String form = ClientFormState.form(player.getId());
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
    @SubscribeEvent
    public static void beforePlayer(RenderPlayerEvent.Pre<?> event) {
        if(!ClientFormState.form(event.getRenderState().id).equals("human")) event.getRenderer().getModel().allParts().forEach(part -> part.visible = false);
    }
    @SubscribeEvent
    public static void afterPlayer(RenderPlayerEvent.Post<?> event) {
        event.getRenderer().getModel().allParts().forEach(part -> part.visible = true);
    }
}
