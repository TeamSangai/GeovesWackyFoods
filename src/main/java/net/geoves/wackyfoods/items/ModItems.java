package net.geoves.wackyfoods.items;

import net.geoves.wackyfoods.WackyFoods;
import net.geoves.wackyfoods.blocks.ModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.Optional;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WackyFoods.MODID);

    public static final DeferredItem<Item> POPCORN_SEED = ITEMS.register("popcorn_seed", () -> new ItemNameBlockItem(ModBlocks.POPCRON_CROP.get(), new Item.Properties().food(new FoodProperties(1, 0.2f, false, 0.8f, Optional.empty(), new ArrayList<>()))));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
