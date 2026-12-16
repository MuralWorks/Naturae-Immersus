package net.Alterated.mods.NatImm.data.world.features;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimTags;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class NimBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_WHITE_SALT_STALAGMITES = registerKey("add_white_salt_stalagmites");
    public static final ResourceKey<BiomeModifier> ADD_RED_SALT_STALAGMITES = registerKey("add_red_salt_stalagmites");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_WHITE_SALT_STALAGMITES, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(NimTags.IS_SALT_BIOME),
                HolderSet.direct(placedFeatures.getOrThrow(NimPlacedFeatures.WHITE_SALT_STALAGMITE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION)
        );
        context.register(ADD_RED_SALT_STALAGMITES, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(NimTags.IS_SALT_BIOME),
                HolderSet.direct(placedFeatures.getOrThrow(NimPlacedFeatures.RED_SALT_STALAGMITE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION)
        );
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(NaturaeImmersus.MODID, name));
    }
}
