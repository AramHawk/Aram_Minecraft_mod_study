package aramtest.modid;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    // 定义声音事件的标识符
    public static final Identifier CUSTOM_RECORD_SOUND_ID =
            Identifier.of(AramtestModInitializer.MOD_ID, "magic_powder_use");

    // 创建声音事件实例
    public static final SoundEvent MAGIC_POWDER_USE =
            SoundEvent.of(CUSTOM_RECORD_SOUND_ID);

    public static void registerSounds() {
        Registry.register(Registries.SOUND_EVENT, CUSTOM_RECORD_SOUND_ID, MAGIC_POWDER_USE);
    }
}