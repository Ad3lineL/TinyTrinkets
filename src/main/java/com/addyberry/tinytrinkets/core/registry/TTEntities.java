package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import com.addyberry.tinytrinkets.client.renderer.StrawHatRenderer;
import com.addyberry.tinytrinkets.common.entity.projectile.ThrownFossilizedEgg;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

@EventBusSubscriber(modid = TinyTrinkets.MODID, value = Dist.CLIENT)
public class TTEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, TinyTrinkets.MODID);


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    public static final Supplier<EntityType<ThrownFossilizedEgg>> THROWN_FOSSILIZED_EGG =
            ENTITY_TYPES.register("thrown_fossilized_egg", () -> EntityType.Builder.<ThrownFossilizedEgg>of(ThrownFossilizedEgg::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).eyeHeight(0.13F).clientTrackingRange(4).updateInterval(20).build("thrown_fossilized_egg"));




    @SubscribeEvent
    public static void registerEntityRenders(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(THROWN_FOSSILIZED_EGG.get(), ThrownItemRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(StrawHatRenderer.Model.LAYER_LOCATION, StrawHatRenderer.Model::createMesh);
    }
}
