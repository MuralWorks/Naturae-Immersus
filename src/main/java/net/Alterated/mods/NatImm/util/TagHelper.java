package net.Alterated.mods.NatImm.util;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class TagHelper {

    /**
     * Gets all Blocks registered to a Block TagKey.
     */
    public static List<Block> getFromTags(TagKey<Block> tagKey) {
        return BuiltInRegistries.BLOCK.getTag(tagKey)
                .map(holderSet -> holderSet.stream().map(Holder::value).toList())
                .orElse(List.of());
    }

    /**
     * Gets all Items registered to an Item TagKey.
     * Note: Uses a dummy parameter or distinct helper to avoid type erasure conflicts if needed,
     * OR see the unified generic approach below.
     */
    public static List<Item> getFromItemTags(TagKey<Item> tagKey) {
        return BuiltInRegistries.ITEM.getTag(tagKey)
                .map(holderSet -> holderSet.stream().map(Holder::value).toList())
                .orElse(List.of());
    }
}