package party.elias.gimmesbv;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;

public class GimmeSomeBlockVariants implements ModInitializer {

    public static final String MODID = "gimmesbv";

    @Override
    public void onInitialize() {
        ModBlocks.init();

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(
                (itemGroup) -> {
                    for (ModBlocks.BlockVariant variant : ModBlocks.VARIANTS) {
                        itemGroup.accept(variant.variant(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                    }
                }
        );
    }
}
