package net.Alterated.mods.NatImm.data.world.features;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;

public class NimConfiguredFeatures {
    public static ResourceKey<ConfiguredFeature<?, ?>> REDWOOD_KEY = registerKey("redwood_tree");
    public static ResourceKey<ConfiguredFeature<?, ?>> WHITE_SALT_STALAGMITE_KEY = registerKey("white_salt_stalagmite");
    public static ResourceKey<ConfiguredFeature<?, ?>> RED_SALT_STALAGMITE_KEY = registerKey("red_salt_stalagmite");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        register(context, REDWOOD_KEY, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(NimBlocks.REDWOOD_LOG.get()),
                new GiantTrunkPlacer(
                        18,
                        8,
                        4),

                BlockStateProvider.simple(NimBlocks.REDWOOD_LEAVES.get()),
                new MegaPineFoliagePlacer(
                        UniformInt.of(0, 1),   // Keeps max outer radius within the 6-block decay limit
                        UniformInt.of(1, 3),   // Offset
                        UniformInt.of(16, 24)  // Crown height
                ),

                new TwoLayersFeatureSize(1, 1, 2)).build()
        );

        // Evaluated lazily when the bootstrap runs, avoiding the early initialization crash
        context.register(WHITE_SALT_STALAGMITE_KEY, new ConfiguredFeature<>(
                NimFeatures.WHITE_STALAGMITE_FEATURE_KEY.get(),
                NoneFeatureConfiguration.INSTANCE
        ));
        context.register(RED_SALT_STALAGMITE_KEY, new ConfiguredFeature<>(
                NimFeatures.RED_STALAGMITE_FEATURE_KEY.get(),
                NoneFeatureConfiguration.INSTANCE
        ));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }
    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC configurations) {
        context.register(key, new ConfiguredFeature<>(feature, configurations));
    }
}
