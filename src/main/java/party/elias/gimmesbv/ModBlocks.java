package party.elias.gimmesbv;

import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.HashSet;
import java.util.function.Function;

public class ModBlocks {

    public static final HashSet<BlockVariant> WALL_VARIANTS = new HashSet<>();

    public static final HashSet<BlockVariant> VARIANTS = new HashSet<>();

    private static Block registerWallVariant(String name, Block base) {
        Block variant = register(name, WallBlock::new, AbstractBlock.Settings.copy(base));
        WALL_VARIANTS.add(new BlockVariant(base, variant));
        return variant;
    }

    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings blockSettings) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(GimmeSomeBlockVariants.MODID, name));
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(GimmeSomeBlockVariants.MODID, name));

        Block block = blockFactory.apply(blockSettings.registryKey(blockKey));
        BlockItem item = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());

        Registry.register(Registries.ITEM, itemKey, item);
        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    public static void init() {}

    public static final Block PRISMARINE_BRICK_WALL = registerWallVariant("prismarine_brick_wall", Blocks.PRISMARINE_BRICKS);

    public static final Block DARK_PRISMARINE_WALL = registerWallVariant("dark_prismarine_wall", Blocks.DARK_PRISMARINE);

    static {
        VARIANTS.addAll(WALL_VARIANTS);
    }

    public record BlockVariant(Block base, Block variant) { }
}
