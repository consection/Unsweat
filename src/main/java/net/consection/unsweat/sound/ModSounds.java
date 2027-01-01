package net.consection.unsweat.sound;

import net.consection.unsweat.UnsweatHeat;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent BUTTER_EAT = registerModSounds("butter_eat");

    private static SoundEvent registerModSounds(String id) {
        Identifier identifier = UnsweatHeat.id(id);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, SoundEvent.createVariableRangeEvent(identifier));
    }

    public static void registerSounds() {
        UnsweatHeat.LOGGER.info("Registering" + UnsweatHeat.MOD_ID + " Sounds.");
    }
}
