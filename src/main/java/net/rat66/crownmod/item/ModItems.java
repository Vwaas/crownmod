package net.rat66.crownmod.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.rat66.crownmod.Crownmod;

public class ModItems {
    public static final Item GOLD_CROWN = registerItem("gold_crown",
            new Item(new FabricItemSettings()
                    .maxCount(1)));
    public static final Item RUBY = registerItem("ruby",
            new Item(new FabricItemSettings().
                    maxCount(16)));

    private static void addItemsToIngredients(FabricItemGroupEntries entries) {
        entries.add(RUBY);
    }
    private static void addItemsToWeapons(FabricItemGroupEntries entries) {
        entries.add(GOLD_CROWN);
    }




    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Crownmod.MOD_ID, name), item);
    }


    public static void registerModItems() {
        Crownmod.LOGGER.info("Registering Mod Items for" + Crownmod.MOD_ID);

    ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemsToIngredients);
    ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(ModItems::addItemsToWeapons);
    }
}
