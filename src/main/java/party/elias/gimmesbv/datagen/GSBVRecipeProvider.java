package party.elias.gimmesbv.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import org.jspecify.annotations.NonNull;
import party.elias.gimmesbv.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class GSBVRecipeProvider extends FabricRecipeProvider {
    public GSBVRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registryLookup, @NonNull BootstrapContext<Recipe<?>> recipeExporter, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipeExporter, advancements) {
            @Override
            public void buildRecipes() {
                // Holder.Reference<Registry<Item>> itemLookup = registries.getOrThrow(Registries.ITEM);

                for (ModBlocks.BlockVariant variant : ModBlocks.WALL_VARIANTS) {
                    wall(RecipeCategory.DECORATIONS, variant.variant(), variant.base());
                    stonecutterResultFromBase(RecipeCategory.DECORATIONS, variant.variant(), variant.base());
                }

                for (ModBlocks.BlockVariant variant : ModBlocks.BUTTON_VARIANTS) {
                    shapeless(RecipeCategory.REDSTONE, variant.variant())
                            .requires(variant.base())
                            .unlockedBy(getHasName(variant.base()), has(variant.base()))
                            .save(this.output);
                }

                for (ModBlocks.BlockVariant variant : ModBlocks.PRESSURE_PLATE_VARIANTS) {
                    pressurePlate(variant.variant(), variant.base());
                }
            }
        };
    }

    @Override
    public String getName() {
        return "GimmeSomeBlockVariantsRecipeProvider";
    }
}
