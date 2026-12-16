package net.Alterated.mods.NatImm.data.generation.tags;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class NimBlockTagProvider extends BlockTagsProvider {
    public NimBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, NaturaeImmersus.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(NimBlocks.SALT_CRYSTALS_RED.get())
                .add(NimBlocks.WHITE_SALT_STALAGMITE.get());

        tag(NimTags.SALT_BLOCKS)
                .add(NimBlocks.SALT_CRYSTALS_RED.getKey())
                .add(NimBlocks.SALT_CRYSTALS_WHITE.getKey())
                .add(NimBlocks.SALT_CRYSTALS_GREY.getKey())
                .add(NimBlocks.SALT_CRYSTALS_GREEN.getKey())
                .add(NimBlocks.SALT_CRYSTALS_BLACK.getKey());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(NimBlocks.REDWOOD_LOG.getKey());

        tag(BlockTags.LEAVES)
                .add(NimBlocks.REDWOOD_LEAVES.getKey());
    }
}
