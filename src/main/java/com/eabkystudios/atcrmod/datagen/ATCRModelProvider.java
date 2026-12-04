package com.eabkystudios.atcrmod.datagen;

import com.eabkystudios.atcrmod.AgainstTheCreepingRot;
import com.eabkystudios.atcrmod.block.ATCRBlocks;
import com.eabkystudios.atcrmod.block.custom.RedMetalCableBlock;
import com.eabkystudios.atcrmod.data.enums.ConnectorType;
import com.eabkystudios.atcrmod.item.ATCRItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jspecify.annotations.NonNull;
import net.minecraft.client.data.models.blockstates.ConditionBuilder;



import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import static net.minecraft.client.data.models.BlockModelGenerators.*;
import static net.minecraft.client.data.models.BlockModelGenerators.variants;

public class ATCRModelProvider extends ModelProvider {
    public ATCRModelProvider(PackOutput output, String modId) {
        super(output, modId);
    }

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        /*ITEMS*/
        itemModels.generateFlatItem(ATCRItems.STEEL_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.SILVER_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.RAW_SILVER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.LOTUS_FLOWER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.LEATHER_WRAPPED_HANDLE.get(), ModelTemplates.FLAT_ITEM);
        generateGuiOverrideItem(itemModels, ATCRItems.SILVER_SWORD.get(), "item/silver_sword_2d", "item/silver_sword_3d");
        generateGuiOverrideItem(itemModels, ATCRItems.STEEL_SWORD.get(), "item/steel_sword_2d", "item/steel_sword_3d");
        generateGuiOverrideItem(itemModels, ATCRItems.STEEL_PICKAXE.get(),"item/steel_pickaxe_2d","item/steel_pickaxe_3d");
        generateGuiOverrideItem(itemModels, ATCRItems.STEEL_AXE.get(), "item/steel_axe_2d", "item/steel_axe_3d");
        generateGuiOverrideItem(itemModels, ATCRItems.STEEL_SHOVEL.get(),"item/steel_shovel_2d", "item/steel_shovel_3d");
        itemModels.declareCustomModelItem(ATCRItems.TRAVELER_SWORD.get());
        itemModels.declareCustomModelItem(ATCRItems.TRAVELER_DAGGER.get());
        // itemModels.declareCustomModelItem(ATCRItems.TRAVELER_SHIELD.get());
        itemModels.generateFlatItem(ATCRItems.RED_SHARD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.BATTERY_BASIC.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.LOST_TRAVELER_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.DEER_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.VITALITY_RING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.GOLD_RING.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.AMULET_OF_THE_DEATHLESS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.RED_METAL_INGOT.get(), ModelTemplates.FLAT_ITEM);
        generateGuiOverrideItem(itemModels, ATCRItems.RUINED_IRON_RITUAL_DAGGER.get(), "item/ruined_iron_ritual_dagger_2d", "item/ruined_iron_ritual_dagger_3d");
        itemModels.generateFlatItem(ATCRItems.HEART_OF_RUINOUS_ROT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.STEEL_ARMOR_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.STEEL_ARMOR_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.STEEL_ARMOR_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.STEEL_ARMOR_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.SILVER_ARMOR_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.SILVER_ARMOR_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.SILVER_ARMOR_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.SILVER_ARMOR_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ATCRItems.HARDENED_BRICK.get(), ModelTemplates.FLAT_ITEM);

        /*BLOCKS*/
        blockModels.createTrivialCube(ATCRBlocks.STEEL_BLOCK.get());
        blockModels.createTrivialCube(ATCRBlocks.SILVER_ORE.get());
        blockModels.createTrivialCube(ATCRBlocks.SILVER_DEEPSLATE_ORE.get());
        blockModels.family(ATCRBlocks.GRASSY_COBBLESTONE.get()).stairs(ATCRBlocks.GRASSY_COBBLESTONE_STAIRS.get()).slab(ATCRBlocks.GRASSY_COBBLESTONE_SLAB.get()).wall(ATCRBlocks.GRASSY_COBBLESTONE_WALL.get());
        createPoweredBlock(ATCRBlocks.POWERED_FURNACE.get(), blockModels, TexturedModel.ORIENTABLE, blockModels.modelOutput);
        blockModels.createTrivialCube(ATCRBlocks.CLUSTER_OF_RED.get());
        blockModels.createTrivialCube(ATCRBlocks.DENSE_BLOCK_OF_RED.get());
        blockModels.family(ATCRBlocks.RUINED_STONE.get()).stairs(ATCRBlocks.RUINED_STONE_STAIRS.get()).slab(ATCRBlocks.RUINED_STONE_SLAB.get()).wall(ATCRBlocks.RUINED_STONE_WALL.get());
        blockModels.family(ATCRBlocks.RUINED_COBBLESTONE.get()).stairs(ATCRBlocks.RUINED_COBBLESTONE_STAIRS.get()).slab(ATCRBlocks.RUINED_COBBLESTONE_SLAB.get()).wall(ATCRBlocks.RUINED_COBBLESTONE_WALL.get());
        blockModels.family(ATCRBlocks.RUINED_MOSSY_COBBLESTONE.get()).stairs(ATCRBlocks.RUINED_MOSSY_COBBLESTONE_STAIRS.get()).slab(ATCRBlocks.RUINED_MOSSY_COBBLESTONE_SLAB.get()).wall(ATCRBlocks.RUINED_MOSSY_COBBLESTONE_WALL.get());
        blockModels.family(ATCRBlocks.RUINED_STONE_BRICKS.get()).stairs(ATCRBlocks.RUINED_STONE_BRICKS_STAIRS.get()).slab(ATCRBlocks.RUINED_STONE_BRICKS_SLAB.get()).wall(ATCRBlocks.RUINED_STONE_BRICKS_WALL.get());
        blockModels.family(ATCRBlocks.RUINED_MOSSY_STONE_BRICKS.get()).stairs(ATCRBlocks.RUINED_MOSSY_STONE_BRICKS_STAIRS.get()).slab(ATCRBlocks.RUINED_MOSSY_STONE_BRICKS_SLAB.get()).wall(ATCRBlocks.RUINED_MOSSY_STONE_BRICKS_WALL.get());
        blockModels.family(ATCRBlocks.RUINED_CRACKED_STONE_BRICKS.get()).stairs(ATCRBlocks.RUINED_CRACKED_STONE_BRICKS_STAIRS.get()).slab(ATCRBlocks.RUINED_CRACKED_STONE_BRICKS_SLAB.get()).wall(ATCRBlocks.RUINED_CRACKED_STONE_BRICKS_WALL.get());
        blockModels.createTrivialCube(ATCRBlocks.RUINED_CHISELED_STONE_BRICKS.get());
        createMultipartCable(blockModels, ATCRBlocks.RED_METAL_CABLE.get(), "block/red_metal_cable");
        blockModels.family(ATCRBlocks.HARDENED_BRICKS.get()).stairs(ATCRBlocks.HARDENED_BRICKS_STAIRS.get()).slab(ATCRBlocks.HARDENED_BRICKS_SLAB.get()).wall(ATCRBlocks.HARDENED_BRICKS_WALL.get());

        //TODO: make a family method that generates stairs, slabs and walls blockstates that use either texture_1 or textur_2
        createTwoTexturesCubeBlock(ATCRBlocks.CRACKED_HARDENED_BRICKS.get(), blockModels, blockModels.modelOutput, "block/cracked_hardened_bricks");
        // blockModels.family(ATCRBlocks.CRACKED_HARDENED_BRICKS.get()).stairs(ATCRBlocks.CRACKED_HARDENED_BRICKS_STAIRS.get()).slab(ATCRBlocks.CRACKED_HARDENED_BRICKS_SLAB.get()).wall(ATCRBlocks.CRACKED_HARDENED_BRICKS_WALL.get());
        createTwoTexturesCubeBlock(ATCRBlocks.MOSSY_HARDENED_BRICKS.get(), blockModels, blockModels.modelOutput, "block/mossy_hardened_bricks");
        // blockModels.family(ATCRBlocks.MOSSY_HARDENED_BRICKS.get()).stairs(ATCRBlocks.MOSSY_HARDENED_BRICKS_STAIRS.get()).slab(ATCRBlocks.MOSSY_HARDENED_BRICKS_SLAB.get()).wall(ATCRBlocks.MOSSY_HARDENED_BRICKS_WALL.get());

        blockModels.family(ATCRBlocks.HARDENED_BRICKS_TILES.get()).stairs(ATCRBlocks.HARDENED_BRICKS_TILES_STAIRS.get()).slab(ATCRBlocks.HARDENED_BRICKS_TILES_SLAB.get()).wall(ATCRBlocks.HARDENED_BRICKS_TILES_WALL.get());
        blockModels.family(ATCRBlocks.CRACKED_HARDENED_BRICKS_TILES.get()).stairs(ATCRBlocks.CRACKED_HARDENED_BRICKS_TILES_STAIRS.get()).slab(ATCRBlocks.CRACKED_HARDENED_BRICKS_TILES_SLAB.get()).wall(ATCRBlocks.CRACKED_HARDENED_BRICKS_TILES_WALL.get());
        blockModels.family(ATCRBlocks.MOSSY_HARDENED_BRICKS_TILES.get()).stairs(ATCRBlocks.MOSSY_HARDENED_BRICKS_TILES_STAIRS.get()).slab(ATCRBlocks.MOSSY_HARDENED_BRICKS_TILES_SLAB.get()).wall(ATCRBlocks.MOSSY_HARDENED_BRICKS_TILES_WALL.get());
    }

    /*METHODS*/


    public void createPoweredBlock(Block poweredBlock, BlockModelGenerators blockModels, TexturedModel.Provider provider, BiConsumer<Identifier, ModelInstance> modelOutput) {
        MultiVariant normalModel = plainVariant(provider.create(poweredBlock, modelOutput));
        Material litFrontTexture = TextureMapping.getBlockTexture(poweredBlock, "_front_on");
        Material litTopTexture = TextureMapping.getBlockTexture(poweredBlock, "_top_on");
        MultiVariant litModel = plainVariant(provider.get(poweredBlock).updateTextures(textures -> textures.put(TextureSlot.FRONT, litFrontTexture)).updateTextures(textures -> textures.put(TextureSlot.TOP, litTopTexture)).createWithSuffix(poweredBlock, "_on", modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(poweredBlock).with(createBooleanModelDispatch(BlockStateProperties.LIT, litModel, normalModel)).with(ROTATION_HORIZONTAL_FACING));
    }

    /**
     * Creates a block that has two textures of equal weight.
     */
    public void createTwoTexturesCubeBlock(Block block, BlockModelGenerators blockModels, BiConsumer<Identifier, ModelInstance> modelOutput, String path){
        Material blockTexture1 = TextureMapping.getBlockTexture(block, "_1");
        Material blockTexture2 = TextureMapping.getBlockTexture(block, "_2");
        TextureMapping block1 = new TextureMapping().put(TextureSlot.ALL, blockTexture1);
        TextureMapping block2 = new TextureMapping().put(TextureSlot.ALL, blockTexture2);

        MultiVariant blockVariants = variants(
                plainModel(ModelTemplates.CUBE_ALL.create(ModelLocationUtils.getModelLocation(block, "_1"), block1, modelOutput)),
                plainModel(ModelTemplates.CUBE_ALL.create(ModelLocationUtils.getModelLocation(block, "_2"), block2, modelOutput))
        );

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, blockVariants));
        blockModels.registerSimpleItemModel(block, modelId(path + "_1"));
    }

    /**
     * Creates a model definition that uses one model in the GUI and another in all other display contexts.
     *
     * @param itemModels the item model generator
     * @param item the item to configure
     * @param guiModelId the model to use in the GUI
     * @param fallbackModelId the model to use in other contexts
     */
    private void generateGuiOverrideItem(ItemModelGenerators itemModels, Item item, String guiModelId, String fallbackModelId) {
        // Wrap each model ID in the format expected by the item model system.
        var guiModel = new CuboidItemModelWrapper.Unbaked(modelId(guiModelId), Optional.empty(), List.of());
        var fallbackModel = new CuboidItemModelWrapper.Unbaked(modelId(fallbackModelId), Optional.empty(), List.of());

        // Use guiModel whenever the item is shown in the GUI.
        var guiCase = new SelectItemModel.SwitchCase<ItemDisplayContext>(List.of(ItemDisplayContext.GUI), guiModel);

        // Check the display context and use fallbackModel if no case matches.
        var displayContextSwitch = new SelectItemModel.UnbakedSwitch<DisplayContext, ItemDisplayContext>(new DisplayContext(), List.of(guiCase));

        itemModels.itemModelOutput.accept(item, new SelectItemModel.Unbaked(Optional.empty(), displayContextSwitch, Optional.of(fallbackModel)));
    }

    /**
     * Creates a multipart blockstate for the cable. The core is selected by the {@link BlockStateProperties#LIT} property, and each directional arm is added
     * when its connector property is not {@link ConnectorType#NONE}. Each arm's model is also selected according to the lit state.
     *
     * @param blockModels generator receiving the blockstate and item model
     * @param block the cable block
     * @param path model path prefix, such as {@code "block/red_metal_cable"}
     */
    private void createMultipartCable(BlockModelGenerators blockModels, Block block, String path) {
        var multipart = MultiPartGenerator.multiPart(block);

        multipart.with(new ConditionBuilder().term(BlockStateProperties.LIT, false).build(), plainVariant(modelId(path + "/core")));
        multipart.with(new ConditionBuilder().term(BlockStateProperties.LIT, true).build(), plainVariant(modelId(path + "/core_on")));

        addCableParts(multipart, RedMetalCableBlock.NORTH, path, "north");
        addCableParts(multipart, RedMetalCableBlock.SOUTH, path, "south");
        addCableParts(multipart, RedMetalCableBlock.WEST, path, "west");
        addCableParts(multipart, RedMetalCableBlock.EAST, path, "east");
        addCableParts(multipart, RedMetalCableBlock.UP, path, "up");
        addCableParts(multipart, RedMetalCableBlock.DOWN, path, "down");

        blockModels.blockStateOutput.accept(multipart);
        blockModels.registerSimpleItemModel(block, modelId(path + "/core")); //TODO: change to 2d item for hand and gui.
    }


    /**
     * Adds the unlit and lit variants of a directional cable arm. An arm is added when the connector property is not
     * {@link ConnectorType#NONE}. Its model is chosen using {@link BlockStateProperties#LIT}.
     *
     * @param generator multipart blockstate generator to add the arm conditions to
     * @param property blockstate property for this direction
     * @param path model path prefix, such as {@code "block/red_metal_cable"}
     * @param direction direction name used in the arm model paths, such as
     *                  {@code "north"}
     */
    private void addCableParts(MultiPartGenerator generator, EnumProperty<ConnectorType> property, String path, String direction) {
        for (ConnectorType connectorType : ConnectorType.values()) {
            if (connectorType == ConnectorType.NONE) {
                continue;
            }

            generator.with(new ConditionBuilder().term(property, connectorType).term(BlockStateProperties.LIT, false).build(), plainVariant(modelId(path + "/arm_" + direction)));
            generator.with(new ConditionBuilder().term(property, connectorType).term(BlockStateProperties.LIT, true).build(), plainVariant(modelId(path + "/arm_" + direction + "_on")));
        }
    }

    /**
     * Creates a model identifier in this mod's namespace.
     */
    private Identifier modelId(String path) {
        return Identifier.fromNamespaceAndPath(AgainstTheCreepingRot.MODID, path);
    }

}
