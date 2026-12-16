package net.Alterated.mods.NatImm.data.generation.loot;

import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.init.NimItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class NimBlockLootTables extends BlockLootSubProvider {
    public NimBlockLootTables(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        this.dropSelf(
                NimBlocks.REDWOOD_SAPLING.get(),
                NimBlocks.REDWOOD_LOG.get(),

                NimBlocks.WHITE_SALT_STALAGMITE.get(),
                NimBlocks.RED_SALT_STALAGMITE.get()
        );

        this.add(NimBlocks.REDWOOD_LEAVES.get(), createLeavesDrops(NimBlocks.REDWOOD_LEAVES.get(), NimBlocks.REDWOOD_SAPLING.get(), 0.2F));

        this.createSaltCrystalBlockDrops(NimBlocks.SALT_CRYSTALS_RED.get(), NimItems.SALT_CRYSTALS.get(), 3.0F, 6.0F);
        this.createSaltCrystalBlockDrops(NimBlocks.SALT_CRYSTALS_WHITE.get(), NimItems.SALT_CRYSTALS.get(), 3.0F, 6.0F);
        this.createSaltCrystalBlockDrops(NimBlocks.SALT_CRYSTALS_GREY.get(), NimItems.SALT_CRYSTALS.get(), 3.0F, 6.0F);
        this.createSaltCrystalBlockDrops(NimBlocks.SALT_CRYSTALS_GREEN.get(), NimItems.SALT_CRYSTALS.get(), 3.0F, 6.0F);
        this.createSaltCrystalBlockDrops(NimBlocks.SALT_CRYSTALS_BLACK.get(), NimItems.SALT_CRYSTALS.get(), 3.0F, 6.0F);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return NimBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    protected void createSaltCrystalBlockDrops(
            Block block,
            Item item,
            float lowerBound, float higherBound
    ) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        this.add(
                block,
                this.createSilkTouchDispatchTable(block,
                        this.applyExplosionDecay(block, LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(lowerBound, higherBound)))
                                .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                        )
                )
        );

    }
    protected void createSaltCrystalBlockDrops(
            Block block,
            Item itemA, int weightA,
            Item itemB, int weightB,
            float lowerBoundA, float higherBoundA,
            float lowerBoundB, float higherBoundB
    ) {

        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        this.add(
                block,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .when(this.hasSilkTouch())
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(LootItem.lootTableItem(block))
                        )
                        .withPool(this.applyExplosionDecay(block,
                                LootPool.lootPool()
                                        .when(this.hasSilkTouch().invert())
                                        .setRolls(ConstantValue.exactly(1.0F))
                                        .add(LootItem.lootTableItem(itemA)
                                                .setWeight(weightA)
                                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(lowerBoundA, higherBoundA)))
                                                .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE))))
                                        .add(LootItem.lootTableItem(itemB)
                                                .setWeight(weightB)
                                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(lowerBoundB, higherBoundB)))
                                                .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE))))
                        ))
        );
    }

    protected void dropSelf(Block... block) {
        for (Block value : block) {
            this.dropOther(value, value);
        }
    }
}
