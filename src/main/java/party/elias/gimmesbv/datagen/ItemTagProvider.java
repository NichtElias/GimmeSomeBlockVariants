package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.data.tag.ProvidedTagBuilder;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public ItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        ProvidedTagBuilder<Item, Item> wallBuilder = valueLookupBuilder(ItemTags.WALLS);

        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            wallBuilder.add(variant.variant().asItem());
        }

        wallBuilder.setReplace(false);

        ProvidedTagBuilder<Item, Item> buttonBuilder = valueLookupBuilder(ItemTags.STONE_BUTTONS);

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            buttonBuilder.add(variant.variant().asItem());
        }

        buttonBuilder.setReplace(false);
    }
}
