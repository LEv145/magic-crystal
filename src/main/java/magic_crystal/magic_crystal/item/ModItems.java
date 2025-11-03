package magic_crystal.magic_crystal.item;

import magic_crystal.magic_crystal.Magiccrystal;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class ModItems {
    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK)
                .register((itemGroup) -> itemGroup.add(ModItems.MAGIC_CRYSTAL));
    }

    public static Item register(Item item, String id) {
        Identifier itemID = new Identifier(Magiccrystal.MOD_ID, id);
        return Registry.register(Registries.ITEM, itemID, item);
    }

    public static final FoodComponent MAGIC_CRYSTAL_FOOD_COMPONENT = new FoodComponent.Builder()
            .alwaysEdible()
            .snack()
            // The duration is in ticks, 20 ticks = 1 second
            .statusEffect(new StatusEffectInstance(StatusEffects.INSTANT_HEALTH, 1, 0), 1.0f)
            .build();

    public static final Item MAGIC_CRYSTAL = register(
        new MagicCrystalItem(
                new FabricItemSettings().food(MAGIC_CRYSTAL_FOOD_COMPONENT).maxCount(16)
        ),"magic_crystal"
    );

}