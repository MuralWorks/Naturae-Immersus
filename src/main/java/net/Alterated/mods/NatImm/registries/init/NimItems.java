package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NimItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(BuiltInRegistries.ITEM, NaturaeImmersus.MODID);

    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_RED_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_red",
            NimBlocks.SALT_CRYSTALS_RED
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_WHITE_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_white",
            NimBlocks.SALT_CRYSTALS_WHITE
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_GREY_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_grey",
            NimBlocks.SALT_CRYSTALS_GREY
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_GREEN_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_green",
            NimBlocks.SALT_CRYSTALS_GREEN
    );
    public static final DeferredHolder<Item, Item> SALT_CRYSTALS_BLACK_ITEM = NimBlocks.registerBlockItem(
            "salt_crystals_black",
            NimBlocks.SALT_CRYSTALS_BLACK
    );

    public static final DeferredHolder<Item, Item> SALT_CRYSTALS = ITEMS.register(
            "salt_crystals",
            () -> new Item(NaturaeImmersus.props())
    );

    public static final DeferredHolder<Item, Item> REDWOOD_LOG_ITEM = NimBlocks.registerBlockItem(
            "redwood_log",
            NimBlocks.REDWOOD_LOG
    );
    public static final DeferredHolder<Item, Item> REDWOOD_LEAVES_ITEM = NimBlocks.registerBlockItem(
            "redwood_leaves",
            NimBlocks.REDWOOD_LEAVES
    );
    public static final DeferredHolder<Item, Item> REDWOOD_SAPLING_ITEM = NimBlocks.registerBlockItem(
            "redwood_sapling",
            NimBlocks.REDWOOD_SAPLING
    );

    public static final DeferredHolder<Item, Item> WHITE_SALT_STALAGMITE_ITEM = NimBlocks.registerBlockItem(
            "white_salt_stalagmite",
            NimBlocks.WHITE_SALT_STALAGMITE
    );
    public static final DeferredHolder<Item, Item> RED_SALT_STALAGMITE_ITEM = NimBlocks.registerBlockItem(
            "red_salt_stalagmite",
            NimBlocks.RED_SALT_STALAGMITE
    );

    public static void register(IEventBus modEventbus) {
        ITEMS.register(modEventbus);
    }
}
