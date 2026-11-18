package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import party.elias.gimmesbv.ModBlocks;

public class ModelProvider extends FabricModelProvider {

    public ModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            genWall(blockModelGenerators, variant);
        }

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            genButton(blockModelGenerators, variant);
        }

        for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
            genPressurePlate(blockModelGenerators, variant);
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }

    @Override
    public String getName() {
        return "GimmeSomeBlockVariants Model Provider";
    }

    private void genWall(BlockModelGenerators blockModelGenerators, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMapping textureMap = variant.textureMapSource().apply(variant.base());

        MultiVariant weightedVariant = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_POST.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        MultiVariant weightedVariant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_LOW_SIDE.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        MultiVariant weightedVariant3 = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_TALL_SIDE.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        blockModelGenerators.blockStateOutput
                .accept(BlockModelGenerators.createWall(block, weightedVariant, weightedVariant2, weightedVariant3));
        Identifier identifier = ModelTemplates.WALL_INVENTORY.create(block, textureMap, blockModelGenerators.modelOutput);
        blockModelGenerators.registerSimpleItemModel(block, identifier);
    }

    private void genButton(BlockModelGenerators blockModelGenerators, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMapping textureMap = variant.textureMapSource().apply(variant.base());

        MultiVariant weightedVariant = BlockModelGenerators.plainVariant(
                ModelTemplates.BUTTON.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        MultiVariant weightedVariant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.BUTTON_PRESSED.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createButton(block, weightedVariant, weightedVariant2));
        Identifier identifier = ModelTemplates.BUTTON_INVENTORY.create(block, textureMap, blockModelGenerators.modelOutput);
        blockModelGenerators.registerSimpleItemModel(block, identifier);
    }

    private void genPressurePlate(BlockModelGenerators blockModelGenerators, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMapping textureMap = variant.textureMapSource().apply(variant.base());

        MultiVariant weightedVariant = BlockModelGenerators.plainVariant(
                ModelTemplates.PRESSURE_PLATE_UP.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        MultiVariant weightedVariant2 = BlockModelGenerators.plainVariant(
                ModelTemplates.PRESSURE_PLATE_DOWN.create(block, textureMap, blockModelGenerators.modelOutput)
        );
        blockModelGenerators.blockStateOutput
                .accept(BlockModelGenerators.createPressurePlate(block, weightedVariant, weightedVariant2));
    }
}
