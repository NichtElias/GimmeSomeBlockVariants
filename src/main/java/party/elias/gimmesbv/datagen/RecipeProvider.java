package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class RecipeProvider extends FabricRecipeProvider {
    public RecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                RegistryWrapper.Impl<Item> itemLookup = registries.getOrThrow(RegistryKeys.ITEM);

                for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
                    offerWallRecipe(RecipeCategory.DECORATIONS, variant.variant(), variant.base());
                    offerStonecuttingRecipe(RecipeCategory.DECORATIONS, variant.variant(), variant.base());
                }

                for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
                    createShapeless(RecipeCategory.REDSTONE, variant.variant())
                            .input(variant.base())
                            .criterion(hasItem(variant.base()), conditionsFromItem(variant.base()))
                            .offerTo(this.exporter);
                }

                for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
                    offerPressurePlateRecipe(variant.variant(), variant.base());
                }
            }
        };
    }

    @Override
    public String getName() {
        return "GimmeSomeBlockVariantsRecipeProvider";
    }
}
