package aramtest.modid.events;

import aramtest.modid.ModSounds;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;

import static aramtest.modid.AramModItems.MAGIC_POWDER;

public class ModEvents {

    public static void registerEvents() {
        // 注册实体交互事件
        registerEntityTransformation();
        // 这里可以注册其他事件...
        // registerOtherEvents();
    }

    private static void registerEntityTransformation() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClient) {
                return ActionResult.PASS;
            }

            ItemStack stack = player.getStackInHand(hand);

            // 检查是否持有我们的自定义物品
            if (stack.getItem() == MAGIC_POWDER) {
                if (entity.getType() == EntityType.WARDEN) {
                    // 坚守者 -> 猪
                    convertEntity(entity, EntityType.PIG, world);
                    // 可选：消耗物品
                    stack.decrement(1);
                    return ActionResult.SUCCESS;

                } else if (entity.getType() == EntityType.PIG) {
                    // 猪 -> 坚守者
                    convertEntity(entity, EntityType.WARDEN, world);
                    String angerCommand = String.format(
                            "data modify entity @e[type=minecraft:warden,tag=angry_warden,limit=1] Anger set value {target:%s, amount:5}",
                            player.getUuidAsString()
                    );
                    // 可选：消耗物品
                    stack.decrement(1);
                    return ActionResult.SUCCESS;
                }
            }

            return ActionResult.PASS;
        });
    }

    private static void convertEntity(Entity originalEntity, EntityType<?> targetType, World world) {
        // 保存原实体的位置和旋转
        double x = originalEntity.getX();
        double y = originalEntity.getY();
        double z = originalEntity.getZ();
        float yaw = originalEntity.getYaw();
        float pitch = originalEntity.getPitch();

        // 移除原实体
        originalEntity.discard();

        // 创建新实体
        Entity newEntity = targetType.create(world);
        if (newEntity != null) {
            newEntity.refreshPositionAndAngles(x, y, z, yaw, pitch);
            world.spawnEntity(newEntity);
            spawnNewEntityEffects((ServerWorld)world,newEntity);

        }

    }
    private static void spawnNewEntityEffects(ServerWorld world, Entity newEntity) {
        double x = newEntity.getX();
        double y = newEntity.getY() + newEntity.getHeight() / 2;
        double z = newEntity.getZ();

        // 新实体出现时的白烟
        world.spawnParticles(
                ParticleTypes.POOF,
                x, y, z,
                15,
                newEntity.getWidth() / 2,
                newEntity.getHeight() / 2,
                newEntity.getWidth() / 2,
                0.1
        );
        world.playSound(
                null,
                x, y, z,
                ModSounds.MAGIC_POWDER_USE,
                newEntity.getSoundCategory(),
                0.7f,
                1.2f
        );
    }
}