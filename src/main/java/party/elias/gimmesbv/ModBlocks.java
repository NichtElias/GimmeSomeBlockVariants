package party.elias.gimmesbv;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.client.data.TextureKey;
import net.minecraft.client.data.TextureMap;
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
    public static final HashSet<BlockVariant> BUTTON_VARIANTS = new HashSet<>();
    public static final HashSet<BlockVariant> PRESSURE_PLATE_VARIANTS = new HashSet<>();

    public static final HashSet<BlockVariant> VARIANTS = new HashSet<>();

    private static Block registerWallVariant(String name, Block base) {
        return registerWallVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMap::all);
    }

    private static Block registerWallVariant(String name, Block base, Function<Block, TextureMap> textureMapSource) {
        Block variant = register(name, WallBlock::new, AbstractBlock.Settings.copyShallow(base).solid());
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            WALL_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
        return variant;
    }

    private static Block registerButtonVariant(String name, Block base) {
        return registerButtonVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMap::all);
    }

    private static Block registerButtonVariant(String name, Block base, Function<Block, TextureMap> textureMapSource) {
        Block variant = register(name, settings -> new ButtonBlock(BlockSetType.STONE, 20, settings), Blocks.createButtonSettings());
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            BUTTON_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
        return variant;
    }

    private static Block registerPressurePlateVariant(String name, Block base) {
        return registerPressurePlateVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMap::all);
    }

    private static Block registerPressurePlateVariant(String name, Block base, Function<Block, TextureMap> textureMapSource) {
        Block variant = register(name, settings -> new PressurePlateBlock(BlockSetType.STONE, settings),
                AbstractBlock.Settings.copyShallow(base)
                        .noCollision()
                        .strength(0.5F)
                        .pistonBehavior(PistonBehavior.DESTROY)
        );
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            PRESSURE_PLATE_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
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

    public static final Block STONE_WALL = registerWallVariant("stone_wall", Blocks.STONE);

    public static final Block PURPUR_WALL = registerWallVariant("purpur_wall", Blocks.PURPUR_BLOCK);

    public static final Block QUARTZ_WALL = registerWallVariant("quartz_wall", Blocks.QUARTZ_BLOCK, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : BlockVariant.TEXTURE_MAP_SOURCE_SIDE);

    public static final Block SMOOTH_QUARTZ_WALL = registerWallVariant("smooth_quartz_wall", Blocks.SMOOTH_QUARTZ,
            FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : BlockVariant.textureMapAllFromVanilla("block/quartz_block_bottom"));

    public static final Block POLISHED_ANDESITE_WALL = registerWallVariant("polished_andesite_wall", Blocks.POLISHED_ANDESITE);

    public static final Block POLISHED_DIORITE_WALL = registerWallVariant("polished_diorite_wall", Blocks.POLISHED_DIORITE);

    public static final Block POLISHED_GRANITE_WALL = registerWallVariant("polished_granite_wall", Blocks.POLISHED_GRANITE);

    public static final Block SMOOTH_SANDSTONE_WALL = registerWallVariant("smooth_sandstone_wall", Blocks.SMOOTH_SANDSTONE,
            FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : BlockVariant.textureMapAllFromVanilla("block/sandstone_top"));

    public static final Block SMOOTH_RED_SANDSTONE_WALL = registerWallVariant("smooth_red_sandstone_wall", Blocks.SMOOTH_RED_SANDSTONE,
            FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : BlockVariant.textureMapAllFromVanilla("block/red_sandstone_top"));

    public static final Block POLISHED_ANDESITE_BUTTON = registerButtonVariant("polished_andesite_button", Blocks.POLISHED_ANDESITE);

    public static final Block POLISHED_DIORITE_BUTTON = registerButtonVariant("polished_diorite_button", Blocks.POLISHED_DIORITE);

    public static final Block POLISHED_GRANITE_BUTTON = registerButtonVariant("polished_granite_button", Blocks.POLISHED_GRANITE);

    public static final Block POLISHED_TUFF_BUTTON = registerButtonVariant("polished_tuff_button", Blocks.POLISHED_TUFF);

    public static final Block POLISHED_DEEPSLATE_BUTTON = registerButtonVariant("polished_deepslate_button", Blocks.POLISHED_DEEPSLATE);

    public static final Block POLISHED_ANDESITE_PRESSURE_PLATE = registerPressurePlateVariant("polished_andesite_pressure_plate", Blocks.POLISHED_ANDESITE);

    public static final Block POLISHED_DIORITE_PRESSURE_PLATE = registerPressurePlateVariant("polished_diorite_pressure_plate", Blocks.POLISHED_DIORITE);

    public static final Block POLISHED_GRANITE_PRESSURE_PLATE = registerPressurePlateVariant("polished_granite_pressure_plate", Blocks.POLISHED_GRANITE);

    public static final Block POLISHED_TUFF_PRESSURE_PLATE = registerPressurePlateVariant("polished_tuff_pressure_plate", Blocks.POLISHED_TUFF);

    public static final Block POLISHED_DEEPSLATE_PRESSURE_PLATE = registerPressurePlateVariant("polished_deepslate_pressure_plate", Blocks.POLISHED_DEEPSLATE);

    static {
        VARIANTS.addAll(WALL_VARIANTS);
        VARIANTS.addAll(BUTTON_VARIANTS);
        VARIANTS.addAll(PRESSURE_PLATE_VARIANTS);
    }

    public record BlockVariant(Block base, Block variant, Function<Block, TextureMap> textureMapSource) {

        public static final Function<Block, TextureMap> TEXTURE_MAP_SOURCE_SIDE =
                base -> new TextureMap().put(TextureKey.ALL, Registries.BLOCK.getId(base).withPath(path -> "block/" + path + "_side"));

        public static Function<Block, TextureMap> textureMapAllFromVanilla(String vanillaTexturePath) {
            return base -> new TextureMap().put(TextureKey.ALL, Identifier.ofVanilla(vanillaTexturePath));
        }

    }
}
