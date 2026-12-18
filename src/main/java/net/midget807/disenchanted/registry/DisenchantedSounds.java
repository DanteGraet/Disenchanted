package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class DisenchantedSounds {
    public static final SoundEvent SONAR_PULSE = register("sonar_pulse");
    public static final SoundEvent HAHA = register("haha");
    public static final SoundEvent CAT_LAUGH = register("cat_laugh");

    private static SoundEvent register(String name) {
        Identifier id = DisenchantedMain.id(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerModSounds() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Sounds");
    }
}
