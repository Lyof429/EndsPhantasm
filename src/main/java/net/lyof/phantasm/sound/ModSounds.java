package net.lyof.phantasm.sound;

import net.lyof.phantasm.Phantasm;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static void register() {}

    public static SoundEvent register(String name) {
        ResourceLocation id = Phantasm.MOD.makeID(name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }


    public static final SoundEvent MUSIC_DISC_ABRUPTION = register("music_disc_abruption");
    public static final SoundEvent CHALLENGE = register("challenge");

    public static final SoundEvent BEHEMOTH_AMBIENT = register("entity.behemoth.ambient");
    public static final SoundEvent BEHEMOTH_DYING = register("entity.behemoth.dying");
}
