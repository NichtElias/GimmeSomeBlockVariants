package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;
import net.minecraft.client.data.TextureMap;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.util.Identifier;
import party.elias.gimmesbv.ModBlocks;

public class ModelProvider extends FabricModelProvider {

    public ModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator bsmg) {
        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            genWall(bsmg, variant);
        }

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            genButton(bsmg, variant);
        }

        for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
            genPressurePlate(bsmg, variant);
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

    }

    @Override
    public String getName() {
        return "GimmeSomeBlockVariants Model Provider";
    }

    private void genWall(BlockStateModelGenerator bsmg, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMap textureMap = variant.textureMapSource().apply(variant.base());

        WeightedVariant weightedVariant = BlockStateModelGenerator.createWeightedVariant(
                Models.TEMPLATE_WALL_POST.upload(block, textureMap, bsmg.modelCollector)
        );
        WeightedVariant weightedVariant2 = BlockStateModelGenerator.createWeightedVariant(
                Models.TEMPLATE_WALL_SIDE.upload(block, textureMap, bsmg.modelCollector)
        );
        WeightedVariant weightedVariant3 = BlockStateModelGenerator.createWeightedVariant(
                Models.TEMPLATE_WALL_SIDE_TALL.upload(block, textureMap, bsmg.modelCollector)
        );
        bsmg.blockStateCollector
                .accept(BlockStateModelGenerator.createWallBlockState(block, weightedVariant, weightedVariant2, weightedVariant3));
        Identifier identifier = Models.WALL_INVENTORY.upload(block, textureMap, bsmg.modelCollector);
        bsmg.registerParentedItemModel(block, identifier);
    }

    private void genButton(BlockStateModelGenerator bsmg, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMap textureMap = variant.textureMapSource().apply(variant.base());

        WeightedVariant weightedVariant = BlockStateModelGenerator.createWeightedVariant(
                Models.BUTTON.upload(block, textureMap, bsmg.modelCollector)
        );
        WeightedVariant weightedVariant2 = BlockStateModelGenerator.createWeightedVariant(
                Models.BUTTON_PRESSED.upload(block, textureMap, bsmg.modelCollector)
        );
        bsmg.blockStateCollector.accept(BlockStateModelGenerator.createButtonBlockState(block, weightedVariant, weightedVariant2));
        Identifier identifier = Models.BUTTON_INVENTORY.upload(block, textureMap, bsmg.modelCollector);
        bsmg.registerParentedItemModel(block, identifier);
    }

    private void genPressurePlate(BlockStateModelGenerator bsmg, ModBlocks.BlockVariant variant) {
        Block block = variant.variant();
        TextureMap textureMap = variant.textureMapSource().apply(variant.base());

        WeightedVariant weightedVariant = BlockStateModelGenerator.createWeightedVariant(
                Models.PRESSURE_PLATE_UP.upload(block, textureMap, bsmg.modelCollector)
        );
        WeightedVariant weightedVariant2 = BlockStateModelGenerator.createWeightedVariant(
                Models.PRESSURE_PLATE_DOWN.upload(block, textureMap, bsmg.modelCollector)
        );
        bsmg.blockStateCollector
                .accept(BlockStateModelGenerator.createPressurePlateBlockState(block, weightedVariant, weightedVariant2));
    }
}
