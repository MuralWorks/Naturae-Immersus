package net.Alterated.mods.NatImm.data.world.features.gen;

import com.mojang.serialization.Codec;
import net.Alterated.mods.NatImm.registries.registry.block.StalagmiteBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;

public class StalagmiteFeature extends Feature<NoneFeatureConfiguration> {
    private final BlockState baseBlock;

    public StalagmiteFeature(Codec<NoneFeatureConfiguration> codec, DeferredHolder<Block, Block> blockRegistryObject) {
        super(codec);

        this.baseBlock = blockRegistryObject.get().defaultBlockState();
    }
    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (!level.isEmptyBlock(origin)) return false;
        BlockPos floorPos = origin.below();

        if (!level.getBlockState(floorPos).isFaceSturdy(level, floorPos, Direction.UP)) {
            return false;
        }
        int maxClearance = 0;

        for (int i = 0; i < 6; i++) {
            if (level.isEmptyBlock(origin.above(i))) {
                maxClearance++;
            } else {
                break;
            }
        }

        if (maxClearance < 1) return false;
        int height = 1 + random.nextInt(Math.min(5, maxClearance));

        for (int y = 0; y < height; y++) {
            DripstoneThickness thickness;
            if (y == height - 1) {
                thickness = DripstoneThickness.TIP;
            } else if (y == 0 && height >= 3) {
                thickness = DripstoneThickness.BASE;
            } else {
                thickness = DripstoneThickness.MIDDLE;
            }
            level.setBlock(origin.above(y), baseBlock.setValue(StalagmiteBlock.THICKNESS,
                    thickness), 2);
        }

        return true;
    }
}
