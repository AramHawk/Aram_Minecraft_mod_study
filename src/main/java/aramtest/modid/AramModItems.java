package aramtest.modid;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class AramModItems {
    public static Item register(Item item, String id) {
        // Create the identifier for the item.
        Identifier itemID = Identifier.of(AramtestModInitializer.MOD_ID, id);

        // Register the item.
        Item registeredItem = Registry.register(Registries.ITEM, itemID, item);

        // Return the registered item!
        return registeredItem;
    }

    public static final Item MAGIC_POWDER = new MagicPowderItem(
            new Item.Settings()
    );

    public static void registerItems() {
        Registry.register(Registries.ITEM,
                Identifier.of("aramtest-mod", "magic_powder"),
                MAGIC_POWDER
        );
    }

    public static final FoodComponent SWEET_COOKIE = new FoodComponent.Builder()
            .alwaysEdible()
            .snack()
            .saturationModifier(20)
            .nutrition(2)
            .build();
    public static final Item CHOCOLATE = register(
            new Item(new Item.Settings().food(SWEET_COOKIE)),
            "chocolate"
    );
    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register((itemGroup) -> itemGroup.add(AramModItems.MAGIC_POWDER));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK)
                .register((itemGroup) -> itemGroup.add(AramModItems.CHOCOLATE));

    }
}
