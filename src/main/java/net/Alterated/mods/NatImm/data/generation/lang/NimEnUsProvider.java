package net.Alterated.mods.NatImm.data.generation.lang;

import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.function.Supplier;

public class NimEnUsProvider extends LanguageProvider {
    public NimEnUsProvider(PackOutput output, String modid) {
        super(output, modid, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Creative Mode Tab
        add("creativemodetab.naturae_immersus.naturae_immersus_common", "Naturae Immersus Common");

        // Blocks
        add(NimBlocks.SALT_CRYSTALS_RED.get(), "Red Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_WHITE.get(), "White Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_GREY.get(), "Grey Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_GREEN.get(), "Green Salt Crystal Block");
        add(NimBlocks.SALT_CRYSTALS_BLACK.get(), "Black Salt Crystal Block");

        add(NimBlocks.REDWOOD_LOG.get(), "Redwood Logs");
        add(NimBlocks.REDWOOD_LEAVES.get(), "Redwood Leaves");
        add(NimBlocks.REDWOOD_SAPLING.get(), "Redwood Sapling");

        add(NimBlocks.WHITE_SALT_STALAGMITE.get(), "White Salt Stalagmite");
        add(NimBlocks.RED_SALT_STALAGMITE.get(), "Red Salt Stalagmite");

        // Items
        add(NimItems.SALT_CRYSTALS.get(), "Salt Crystals");
    }
}
