package net.Alterated.mods.NatImm.registries.init;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.world.features.tree.NimTreeGrower;
import net.Alterated.mods.NatImm.registries.registry.block.StalagmiteBlock;
import net.Alterated.mods.NatImm.registries.registry.block.wood.FlammableRotatedWoodBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NimBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(BuiltInRegistries.BLOCK, NaturaeImmersus.MODID);

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_RED =
            BLOCKS.register(
                    "salt_crystals_red",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_RED)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_WHITE =
            BLOCKS.register(
                    "salt_crystals_white",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_WHITE)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_GREY =
            BLOCKS.register(
                    "salt_crystals_grey",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_GRAY)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_GREEN =
            BLOCKS.register(
                    "salt_crystals_green",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_GREEN)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> SALT_CRYSTALS_BLACK =
            BLOCKS.register(
                    "salt_crystals_black",
                    () -> new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.TERRACOTTA_BLACK)
                            .strength(0.75F)
                            .explosionResistance(0.37F)
                            .destroyTime(0.75F)
                    )
            );

    public static final DeferredHolder<Block, Block> REDWOOD_LOG =
            BLOCKS.register(
                    "redwood_log",
                    () -> new FlammableRotatedWoodBlock(
                            5,
                            5,
                            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    )
            );
    public static final DeferredHolder<Block, Block> REDWOOD_LEAVES =
            BLOCKS.register(
                    "redwood_leaves",
                    () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES))
            );
    public static final DeferredHolder<Block, Block> REDWOOD_SAPLING =
            BLOCKS.register(
                    "redwood_sapling",
                    () -> new SaplingBlock(
                            NimTreeGrower.REDWOOD,
                            BlockBehaviour.Properties.of()
                                    .noCollission()
                                    .mapColor(MapColor.PLANT)
                                    .ignitedByLava()
                                    .instabreak()
                                    .sound(SoundType.GRASS)
                                    .noOcclusion()
                    )
            );

    public static final DeferredHolder<Block, Block> WHITE_SALT_STALAGMITE = BLOCKS.register(
            "white_salt_stalagmite",
            () -> new StalagmiteBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(1.5F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.POINTED_DRIPSTONE)
                    .noOcclusion())
    );
    public static final DeferredHolder<Block, Block> RED_SALT_STALAGMITE = BLOCKS.register(
            "red_salt_stalagmite",
            () -> new StalagmiteBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(1.5F, 3.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.POINTED_DRIPSTONE)
                    .noOcclusion())
    );

    public static <T extends Block> DeferredHolder<Item, Item> registerBlockItem(String name, DeferredHolder<Block, T> blockHolder) {
        return NimItems.ITEMS.register(name, () -> new BlockItem(blockHolder.get(), new Item.Properties()));
    }

    public static void register(IEventBus modEventbus) {
        BLOCKS.register(modEventbus);
    }
}
