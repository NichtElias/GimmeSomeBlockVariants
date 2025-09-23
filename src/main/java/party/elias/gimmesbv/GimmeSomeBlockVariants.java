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
                    itemGroup.add(ModBlocks.PRISMARINE_BRICK_WALL.asItem());
                }
        );
    }
}
