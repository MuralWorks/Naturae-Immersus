package net.Alterated.mods.NatImm.data.world.features;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimTags;
import net.Alterated.mods.NatImm.util.TagHelper;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class NimPlacedFeatures {
    public static ResourceKey<PlacedFeature> REDWOOD_TREE_PLACED = registerKey("redwood_tree_placed");
    public static ResourceKey<PlacedFeature> WHITE_SALT_STALAGMITE_PLACED_KEY = registerKey("white_salt_stalagmite_placed");
    public static ResourceKey<PlacedFeature> WHITE_SALT_STALAGMITE_UP_PLACED_KEY = registerKey("white_salt_stalagmite_up_placed");
    public static ResourceKey<PlacedFeature> RED_SALT_STALAGMITE_PLACED_KEY = registerKey("red_salt_stalagmite_placed");
    public static ResourceKey<PlacedFeature> RED_SALT_STALAGMITE_UP_PLACED_KEY = registerKey("red_salt_stalagmite_up_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, REDWOOD_TREE_PLACED, configuredFeatures.getOrThrow(NimConfiguredFeatures.REDWOOD_KEY),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(10, 0.1F, 1),
                        NimBlocks.REDWOOD_SAPLING.get()));

        stalagmitePlaced(
                context,
                WHITE_SALT_STALAGMITE_PLACED_KEY,
                WHITE_SALT_STALAGMITE_UP_PLACED_KEY,
                NimConfiguredFeatures.WHITE_SALT_STALAGMITE_KEY,
                NimTags.SALT_BLOCKS
        );
        stalagmitePlaced(
                context,
                RED_SALT_STALAGMITE_PLACED_KEY,
                RED_SALT_STALAGMITE_UP_PLACED_KEY,
                NimConfiguredFeatures.RED_SALT_STALAGMITE_KEY,
                NimTags.SALT_BLOCKS
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }

    private static void register(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> key,
            Holder<ConfiguredFeature<?, ?>> configuration,
            List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static void stalagmitePlaced(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> pFeature,
            ResourceKey<PlacedFeature> upFeature,
            ResourceKey<ConfiguredFeature<?, ?>> cFeature,
            TagKey<Block> tagKey
    ) {
        context.register(pFeature, new PlacedFeature(
                context.lookup(Registries.CONFIGURED_FEATURE)
                        .getOrThrow(cFeature),
                List.of(
                        CountPlacement.of(28),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(8), VerticalAnchor.absolute(50)),
                        EnvironmentScanPlacement.scanningFor(
                                Direction.DOWN,
                                BlockPredicate.matchesBlocks(TagHelper.getFromTags(tagKey)),
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                12
                        ),
                        RandomOffsetPlacement.vertical(UniformInt.of(1, 3)),
                        BiomeFilter.biome()
                )
        ));
        context.register(upFeature, new PlacedFeature(
                context.lookup(Registries.CONFIGURED_FEATURE)
                        .getOrThrow(cFeature),
                List.of(
                        CountPlacement.of(28),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(8), VerticalAnchor.absolute(50)),
                        EnvironmentScanPlacement.scanningFor(
                                Direction.UP,
                                BlockPredicate.matchesBlocks(TagHelper.getFromTags(tagKey)),
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                12
                        ),
                        RandomOffsetPlacement.vertical(UniformInt.of(-3, -1)),
                        BiomeFilter.biome()
                )
        ));
    }
}
