package com.addyberry.tinytrinkets.core.registry;

import com.addyberry.tinytrinkets.TinyTrinkets;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TTSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, TinyTrinkets.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> FOSSILIZED_EGG_THROW = registerSound("entity.fossilized_egg.throw");
    public static final DeferredHolder<SoundEvent, SoundEvent> FOSSILIZED_EGG_HIT = registerSound("entity.fossilized_egg.hit");

    protected static DeferredHolder<SoundEvent, SoundEvent> registerSound(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(TinyTrinkets.location(name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
