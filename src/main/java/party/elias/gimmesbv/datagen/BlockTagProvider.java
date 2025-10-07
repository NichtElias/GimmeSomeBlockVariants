package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.data.tag.ProvidedTagBuilder;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class BlockTagProvider extends FabricTagProvider.BlockTagProvider {

    public BlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        ProvidedTagBuilder<Block, Block> wallBuilder = valueLookupBuilder(BlockTags.WALLS);

        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            wallBuilder.add(variant.variant());
        }

        wallBuilder.setReplace(false);

        ProvidedTagBuilder<Block, Block> buttonBuilder = valueLookupBuilder(BlockTags.STONE_BUTTONS);

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            buttonBuilder.add(variant.variant());
        }

        buttonBuilder.setReplace(false);

        ProvidedTagBuilder<Block, Block> pressurePlateBuilder = valueLookupBuilder(BlockTags.STONE_PRESSURE_PLATES);

        for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
            pressurePlateBuilder.add(variant.variant());
        }

        pressurePlateBuilder.setReplace(false);
    }
}
