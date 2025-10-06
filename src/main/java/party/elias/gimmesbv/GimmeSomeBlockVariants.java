package party.elias.gimmesbv;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

public class GimmeSomeBlockVariants implements ModInitializer {

    public static final String MODID = "gimmesbv";

    @Override
    public void onInitialize() {
        ModBlocks.init();

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(
                (itemGroup) -> {
                    for (ModBlocks.BlockVariant variant : ModBlocks.VARIANTS) {
                        itemGroup.add(variant.variant());
                    }
                }
        );
    }
}
