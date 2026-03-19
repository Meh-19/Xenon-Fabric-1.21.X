package net.meh.xenon.sound;

import net.meh.xenon.Xenon;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class ModSounds {

    public static final SoundEvent RUBY_LOSE = register("ruby_lose");
    public static final SoundEvent TURKEY_IDLE_1 = register("entity.turkey.idle1");
    public static final SoundEvent TURKEY_IDLE_2 = register("entity.turkey.idle2");
    public static final SoundEvent TURKEY_HURT   = register("entity.turkey.hurt");
    public static final SoundEvent GRIZZLY_BEAR_ROAR   = register("entity.grizzly_bear.roar");

    private static SoundEvent register(String name) {
        Identifier id = Identifier.of(Xenon.MOD_ID, name);
        return Registry.register(
                Registries.SOUND_EVENT,
                id,
                SoundEvent.of(id)
        );
    }

    public static void registerSounds() {}
}
