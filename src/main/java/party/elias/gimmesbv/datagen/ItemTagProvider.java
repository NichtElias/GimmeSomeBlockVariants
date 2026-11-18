package party.elias.gimmesbv.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        TagAppender<Item, Item> wallBuilder = valueLookupBuilder(ItemTags.WALLS);

        for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
            wallBuilder.add(variant.variant().asItem());
        }

        wallBuilder.setReplace(false);

        TagAppender<Item, Item> buttonBuilder = valueLookupBuilder(ItemTags.STONE_BUTTONS);

        for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
            buttonBuilder.add(variant.variant().asItem());
        }

        buttonBuilder.setReplace(false);
    }
}
