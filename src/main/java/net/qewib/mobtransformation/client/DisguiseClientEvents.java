package net.qewib.mobtransformation.client;

import net.minecraft.client.renderer.entity.AvatarRenderer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.qewib.mobtransformation.network.FormSyncPayload;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.qewib.mobtransformation.MobTransformation;

@EventBusSubscriber(modid=MobTransformation.MOD_ID, value=Dist.CLIENT, bus=EventBusSubscriber.Bus.MOD)
public final class DisguiseClientEvents {
    private DisguiseClientEvents() {}
    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(FormSyncPayload.TYPE, FormSyncPayload.STREAM_CODEC,
            (payload, context) -> ClientFormState.set(payload.entityId(), payload.form()));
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
    public static void beforePlayer(RenderPlayerEvent.Pre<?> event) {
        if(!ClientFormState.form(event.getRenderState().id).equals("human")) event.getRenderer().getModel().allParts().forEach(part -> part.visible = false);
    }
    @SubscribeEvent
    public static void afterPlayer(RenderPlayerEvent.Post<?> event) {
        event.getRenderer().getModel().allParts().forEach(part -> part.visible = true);
    }
}
