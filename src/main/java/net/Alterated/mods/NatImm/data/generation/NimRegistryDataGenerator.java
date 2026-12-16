package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.world.features.NimBiomeModifiers;
import net.Alterated.mods.NatImm.data.world.features.NimConfiguredFeatures;
import net.Alterated.mods.NatImm.data.world.features.NimPlacedFeatures;
import net.Alterated.mods.NatImm.data.world.gen.biome.NimBiomesHolder;
import net.Alterated.mods.NatImm.registries.init.NimDamageTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class NimRegistryDataGenerator extends DatapackBuiltinEntriesProvider {
    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.BIOME, NimBiomesHolder::bootstrap)
            .add(Registries.DAMAGE_TYPE, NimDamageTypes::bootstrap)
            .add(Registries.CONFIGURED_FEATURE, NimConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, NimPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, NimBiomeModifiers::bootstrap);

    public NimRegistryDataGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, BUILDER, Set.of("minecraft", NaturaeImmersus.MODID));
    }
}
