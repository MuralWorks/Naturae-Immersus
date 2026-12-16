package net.Alterated.mods.NatImm.data.world.features;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.world.features.gen.StalagmiteFeature;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class NimFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(BuiltInRegistries.FEATURE, NaturaeImmersus.MODID);

    public static final DeferredHolder<Feature<?>, StalagmiteFeature> WHITE_STALAGMITE_FEATURE_KEY =
            FEATURES.register("white_salt_stalagmite", () -> new StalagmiteFeature(NoneFeatureConfiguration.CODEC, NimBlocks.WHITE_SALT_STALAGMITE));

    public static final DeferredHolder<Feature<?>, StalagmiteFeature> RED_STALAGMITE_FEATURE_KEY =
            FEATURES.register("red_salt_stalagmite", () -> new StalagmiteFeature(NoneFeatureConfiguration.CODEC, NimBlocks.WHITE_SALT_STALAGMITE));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
