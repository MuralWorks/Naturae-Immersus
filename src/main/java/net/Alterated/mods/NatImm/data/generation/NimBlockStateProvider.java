package net.Alterated.mods.NatImm.data.generation;

import net.Alterated.mods.NatImm.NaturaeImmersus;
import net.Alterated.mods.NatImm.registries.init.NimBlocks;
import net.Alterated.mods.NatImm.registries.registry.block.StalagmiteBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

public class NimBlockStateProvider extends BlockStateProvider {
    public NimBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NaturaeImmersus.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(
                NimBlocks.REDWOOD_LEAVES
        );

        saltStalagmiteBlock(NimBlocks.WHITE_SALT_STALAGMITE, NimBlocks.SALT_CRYSTALS_WHITE);
        saltStalagmiteBlock(NimBlocks.RED_SALT_STALAGMITE, NimBlocks.SALT_CRYSTALS_RED);

        saplingBlock(NimBlocks.REDWOOD_SAPLING);
    }

    protected void stalagmiteBlock(DeferredHolder<Block, Block> blockRegistryObject) {
        String blockName = blockRegistryObject.getId().getPath();

        ModelFile tipMergeModel = models().cross(blockName + "_tip_merge", modLoc("block/" + blockName + "_tip_merge"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile tipModel = models().cross(blockName + "_tip", modLoc("block/" + blockName + "_tip"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile frustumModel = models().cross(blockName + "_frustum", modLoc("block/" + blockName + "_frustum"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile middleModel = models().cross(blockName + "_middle", modLoc("block/" + blockName + "_middle"))
                .renderType("minecraft:cutout")
                .ao(false);

        ModelFile baseModel = models().withExistingParent(blockName + "_base", mcLoc("block/block"))
                .renderType("minecraft:cutout")
                .ao(false);

        getVariantBuilder(blockRegistryObject.get())
                .forAllStates(state -> {
                    DripstoneThickness thickness = state.getValue(StalagmiteBlock.THICKNESS);
                    net.minecraft.core.Direction direction = state.getValue(StalagmiteBlock.TIP_DIRECTION);

                    ModelFile model = switch (thickness) {
                        case TIP_MERGE -> tipMergeModel;
                        case FRUSTUM -> frustumModel;
                        case TIP -> tipModel;
                        case MIDDLE -> middleModel;
                        case BASE -> baseModel;
                    };

                    int xRot = (direction == net.minecraft.core.Direction.DOWN) ? 180 : 0;

                    return ConfiguredModel.builder()
                            .modelFile(model)
                            .rotationX(xRot)
                            .build();
                });

        itemModels()
                .singleTexture(
                        blockName,
                        mcLoc("item/generated"),
                        "layer0",
                        modLoc(
                                "block/" + blockName + "_tip"
                        )
                );
    }
    protected void saltStalagmiteBlock(DeferredHolder<Block, Block> blockRegistryObject, DeferredHolder<Block, Block> baseTexture) {
        String blockName = blockRegistryObject.getId().getPath();
        String baseText = baseTexture.getId().getPath();

        ModelFile tipMergeModel = models().cross(blockName + "_tip_merge", modLoc("block/" + blockName + "_tip_merge"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile tipModel = models().cross(blockName + "_tip", modLoc("block/" + blockName + "_tip"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile frustumModel = models().cross(blockName + "_frustum", modLoc("block/" + blockName + "_frustum"))
                .renderType("minecraft:cutout")
                .ao(false);
        ModelFile middleModel = models().cross(blockName + "_middle", modLoc("block/" + blockName + "_middle"))
                .renderType("minecraft:cutout")
                .ao(false);

        ModelFile baseModel = models().withExistingParent(blockName + "_base", mcLoc("block/block"))
                .ao(false)
                .renderType("minecraft:cutout")
                .texture("base", modLoc("block/" + blockName + "_base"))
                .texture("particle", modLoc("block/" + blockName + "_base"))
                .texture("side", modLoc("block/" + blockName + "_side"))
                .texture("bottom", modLoc("block/" + baseText))

                .element()
                    .from(0f, 0f, 0f)
                    .to(16f, 16f, 0f)
                    .allFaces((dir, face) -> {
                        face.texture("#side");
                    })
                .end()

                .element()
                    .from(0f, 0f, 16f)
                    .to(16f, 16f, 16f)
                    .allFaces((dir, face) -> {
                        face.texture("#side");
                    })
                .end()

                .element()
                    .from(0f, 0f, 0f)
                    .to(0f, 16f, 16f)
                    .allFaces((dir, face) -> {
                        face.texture("#side");
                    })
                .end()

                .element()
                    .from(16f, 0f, 0f)
                    .to(16f, 16f, 16f)
                    .allFaces((dir, face) -> {
                        face.texture("#side");
                    })
                .end()

                .element()
                        .from(8f, 0f, -2.2f)
                        .to(8f, 16f, 18.2f)
                        .shade(false)
                        .rotation()
                                .origin(8f, 8f, 8f)
                                .axis(net.minecraft.core.Direction.Axis.Y)
                                .angle(45f)
                                .rescale(false)
                        .end()
                        .allFaces((dir, face) -> face.texture("#base")
                                .uvs(0f, 0f, 16f, 16f))
                .end()

                .element()
                        .from(8f, 0f, -2.2f)
                        .to(8f, 16f, 18.2f)
                        .shade(false)
                        .rotation()
                            .origin(8f, 8f, 8f)
                            .axis(net.minecraft.core.Direction.Axis.Y)
                            .angle(-45f)
                            .rescale(false)
                        .end()
                        .allFaces((dir, face) -> face.texture("#base")
                                .uvs(0f, 0f, 16f, 16f))
                .end();

        getVariantBuilder(blockRegistryObject.get())
                .forAllStates(state -> {
                    DripstoneThickness thickness = state.getValue(StalagmiteBlock.THICKNESS);
                    net.minecraft.core.Direction direction = state.getValue(StalagmiteBlock.TIP_DIRECTION);

                    ModelFile model = switch (thickness) {
                        case TIP_MERGE -> tipMergeModel;
                        case FRUSTUM -> frustumModel;
                        case TIP -> tipModel;
                        case MIDDLE -> middleModel;
                        case BASE -> baseModel;
                    };

                    int xRot = (direction == net.minecraft.core.Direction.DOWN) ? 180 : 0;

                    return ConfiguredModel.builder()
                            .modelFile(model)
                            .rotationX(xRot)
                            .build();
                });

        itemModels()
                .singleTexture(
                        blockName,
                        mcLoc("item/generated"),
                        "layer0",
                        modLoc(
                                "block/" + blockName + "_tip"
                        )
                );
    }

    private void blockWithItem(DeferredHolder<Block, Block>... blockRegistryObject) {
        for (DeferredHolder<Block, Block> value : blockRegistryObject) {
            simpleBlockWithItem(value.get(), cubeAll(value.get()));
        }
    }

    private void saplingBlock(DeferredHolder<Block, ? extends Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));

        String blockName = blockRegistryObject.getId().getPath();

        itemModels()
                .singleTexture(
                        blockName,
                        mcLoc("item/generated"),
                        "layer0",
                        modLoc(
                                "block/" + blockName
                        )
                );
    }

    private void blockWithItem(DeferredHolder<Block, Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
