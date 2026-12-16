package net.Alterated.mods.NatImm.data.world.gen.surface;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.data.world.gen.biome.NimBiomesHolder;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;

import java.util.*;

public class NimSurfaceRules {

    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);

    private static SurfaceRules.RuleSource createBand(int bottom, int top, SurfaceRules.RuleSource blockRule) {
        SurfaceRules.ConditionSource highNoise = SurfaceRules.noiseCondition(Noises.CLAY_BANDS_OFFSET, 0.0D, 1.0D);
        int waveOffset = 2;

        SurfaceRules.RuleSource shiftedBand = SurfaceRules.ifTrue(
                highNoise,
                SurfaceRules.ifTrue(
                        SurfaceRules.yBlockCheck(VerticalAnchor.absolute(bottom + waveOffset), 0),
                        SurfaceRules.ifTrue(
                                SurfaceRules.not(SurfaceRules.yBlockCheck(VerticalAnchor.absolute(top + waveOffset), 0)),
                                blockRule
                        )
                )
        );

        SurfaceRules.RuleSource baseBand = SurfaceRules.ifTrue(
                SurfaceRules.not(highNoise),
                SurfaceRules.ifTrue(
                        SurfaceRules.yBlockCheck(VerticalAnchor.absolute(bottom), 0),
                        SurfaceRules.ifTrue(
                                SurfaceRules.not(SurfaceRules.yBlockCheck(VerticalAnchor.absolute(top), 0)),
                                blockRule
                        )
                )
        );

        return SurfaceRules.sequence(shiftedBand, baseBand);
    }

    private static SurfaceRules.RuleSource createStrata(int bottom, int variance, int top, SurfaceRules.RuleSource... blockRules) {
        if (blockRules.length > 10) {
            NaturaeImmersus.LOGGER.error("Warning: createStrata cannot accept more than 10 VarArgs. Length: " + blockRules.length + ".");
            throw new IllegalArgumentException("Too many values passed into VarArgs.");
        } else if (blockRules.length == 3 && variance > 7) {
            NaturaeImmersus.LOGGER.warn("Warning: bands will look unnaturally large with a variance value too high and too little blockRules.");
        } else if (blockRules.length < 2) {
            NaturaeImmersus.LOGGER.error("Warning: bands will look unnaturally large with a variance value too high");
            throw new IllegalArgumentException("Too little values passed into VarArgs.");
        }

        int count = blockRules.length;
        SurfaceRules.RuleSource[] bandRules = new SurfaceRules.RuleSource[count];

        for (int i = 0; i < count; i++) {
            int bandBottom = (i + 1 == count)
                    ? Math.min(bottom + (i * variance), top - (variance / 4))
                    : bottom + (i * variance);
            int bandTop = (i + 1 == count)
                    ? top
                    : Math.min(top, bottom + ((i + 1) * variance));

            SurfaceRules.RuleSource[] seededChoices = new SurfaceRules.RuleSource[count];
            for (int j = 0; j < count; j++) {
                int shiftedIndex = (i + j) % count;
                double minNoise = -1.0 + (2.0 * j / count);
                double maxNoise = (j + 1 == count) ? 1.0 : -1.0 + (2.0 * (j + 1) / count);

                if (j + 1 < count) {
                    seededChoices[j] = SurfaceRules.ifTrue(
                            SurfaceRules.noiseCondition(Noises.SURFACE_SECONDARY, minNoise, maxNoise),
                            blockRules[shiftedIndex]
                    );
                } else {
                    seededChoices[j] = blockRules[shiftedIndex];
                }
            }

            bandRules[i] = createBand(bandBottom, bandTop, SurfaceRules.sequence(seededChoices));
        }

        return SurfaceRules.sequence(bandRules);
    }

    public static SurfaceRules.RuleSource makeOverworldRules() {
        // Salt Strata
        SurfaceRules.RuleSource layerA = SurfaceRules.state(NimBlocks.SALT_CRYSTALS_RED.get().defaultBlockState());
        SurfaceRules.RuleSource layerB = SurfaceRules.state(NimBlocks.SALT_CRYSTALS_WHITE.get().defaultBlockState());
        SurfaceRules.RuleSource layerC = SurfaceRules.state(NimBlocks.SALT_CRYSTALS_GREY.get().defaultBlockState());
        SurfaceRules.RuleSource layerD = SurfaceRules.state(NimBlocks.SALT_CRYSTALS_GREEN.get().defaultBlockState());
        SurfaceRules.RuleSource layerE = SurfaceRules.state(NimBlocks.SALT_CRYSTALS_BLACK.get().defaultBlockState());

        // Redwood Forest patches
        SurfaceRules.RuleSource PODZOL = SurfaceRules.state(Blocks.PODZOL.defaultBlockState());
        SurfaceRules.RuleSource COARSE_DIRT = SurfaceRules.state(Blocks.COARSE_DIRT.defaultBlockState());

        SurfaceRules.ConditionSource isPodzol = SurfaceRules.noiseCondition(Noises.SURFACE, 0.25D, 1.0D);
        SurfaceRules.ConditionSource isCoarseDirt = SurfaceRules.noiseCondition(Noises.SURFACE, -0.25D, 0.0D);

        // 2. ONLY return a block when a noise condition matches (NO fallback block!)
        SurfaceRules.RuleSource patchPaint = SurfaceRules.sequence(
                SurfaceRules.ifTrue(isPodzol, PODZOL),
                SurfaceRules.ifTrue(isCoarseDirt, COARSE_DIRT)
        );

        // 3. Guard it so patches don't paint underwater or onto sheer cliffs
        SurfaceRules.RuleSource safePatches = SurfaceRules.ifTrue(
                SurfaceRules.ON_FLOOR,
                SurfaceRules.ifTrue(
                        SurfaceRules.waterBlockCheck(0, 0), // Must be above water
                        SurfaceRules.ifTrue(
                                SurfaceRules.not(SurfaceRules.steep()), // Don't paint on vertical cliff faces
                                patchPaint
                        )
                )
        );

        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(
                        SurfaceRules.isBiome(NimBiomesHolder.SALT_CANYON),
                        SurfaceRules.sequence(

                                createStrata(20, 7, 40, layerA, layerB, layerC, layerD, layerE),

                                createStrata(40, 7, 60, layerA, layerB, layerC, layerD, layerE),

                                createStrata(60, 5, 80, layerA, layerB, layerC, layerD, layerE),

                                createStrata(80, 8, 100, layerA, layerB, layerC, layerD, layerE),

                                createStrata(120, 8, 140, layerA, layerB, layerC, layerD, layerE),

                                createStrata(140, 8, 160, layerA, layerB, layerC, layerD, layerE),

                                layerA
                        )
                ),
                SurfaceRules.ifTrue(
                        SurfaceRules.isBiome(NimBiomesHolder.SALT_CAVES),
                        SurfaceRules.sequence(

                                createStrata(-50, 7, -30, layerA, layerB, layerC, layerD, layerE),

                                createStrata(-30, 7, 10, layerA, layerB, layerC, layerD, layerE),

                                createStrata(10, 7, 30, layerA, layerB, layerC, layerD, layerE),

                                createStrata(30, 5, 50, layerA, layerB, layerC, layerD, layerE),

                                createStrata(50, 8, 70, layerA, layerB, layerC, layerD, layerE),

                                createStrata(70, 8, 90, layerA, layerB, layerC, layerD, layerE),

                                layerA
                        )
                ),
                SurfaceRules.ifTrue(
                        SurfaceRules.isBiome(NimBiomesHolder.REDWOOD_FOREST),
                        safePatches
                )
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}
