package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class BlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    public BlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        TagAppender<Block> wallBuilder = builder(BlockTags.WALLS);

        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            wallBuilder.add(BuiltInRegistries.BLOCK.getResourceKey(variant.variant()).orElseThrow());
        }

        wallBuilder.setReplace(false);

        TagAppender<Block> buttonBuilder = builder(BlockTags.STONE_BUTTONS);

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            buttonBuilder.add(BuiltInRegistries.BLOCK.getResourceKey(variant.variant()).orElseThrow());
        }

        buttonBuilder.setReplace(false);


        TagAppender<Block> pressurePlateBuilder = builder(BlockTags.STONE_PRESSURE_PLATES);

        for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
            pressurePlateBuilder.add(BuiltInRegistries.BLOCK.getResourceKey(variant.variant()).orElseThrow());
        }

        pressurePlateBuilder.setReplace(false);
    }
}
