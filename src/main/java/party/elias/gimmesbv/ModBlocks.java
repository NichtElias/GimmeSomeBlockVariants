package party.elias.gimmesbv;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.PushReaction;

import java.util.HashSet;
import java.util.function.Function;

public class ModBlocks {

    public static final HashSet<BlockVariant> WALL_VARIANTS = new HashSet<>();
    public static final HashSet<BlockVariant> BUTTON_VARIANTS = new HashSet<>();
    public static final HashSet<BlockVariant> PRESSURE_PLATE_VARIANTS = new HashSet<>();

    public static final HashSet<BlockVariant> VARIANTS = new HashSet<>();

    private static Block registerWallVariant(String name, Block base) {
        return registerWallVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMapping::cube);
    }

    private static Block registerWallVariant(String name, Block base, Function<Block, TextureMapping> textureMapSource) {
        Block variant = register(name, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(base).forceSolidOn());
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            WALL_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
        return variant;
    }

    private static Block registerButtonVariant(String name, Block base) {
        return registerButtonVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMapping::cube);
    }

    private static Block registerButtonVariant(String name, Block base, Function<Block, TextureMapping> textureMapSource) {
        Block variant = register(name, settings -> new ButtonBlock(BlockSetType.STONE, 20, settings), Blocks.buttonProperties());
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            BUTTON_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
        return variant;
    }

    private static Block registerPressurePlateVariant(String name, Block base) {
        return registerPressurePlateVariant(name, base, FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER ? null : TextureMapping::cube);
    }

    private static Block registerPressurePlateVariant(String name, Block base, Function<Block, TextureMapping> textureMapSource) {
        Block variant = register(name, settings -> new PressurePlateBlock(BlockSetType.STONE, settings),
                BlockBehaviour.Properties.ofFullCopy(base)
                        .noCollision()
                        .strength(0.5F)
                        .pushReaction(PushReaction.DESTROY)
        );
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT)
            PRESSURE_PLATE_VARIANTS.add(new BlockVariant(base, variant, textureMapSource));
        return variant;
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties blockSettings) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(GimmeSomeBlockVariants.MODID, name));
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GimmeSomeBlockVariants.MODID, name));

        Block block = blockFactory.apply(blockSettings.setId(blockKey));
        BlockItem item = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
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

    public record BlockVariant(Block base, Block variant, Function<Block, TextureMapping> textureMapSource) {

        public static final Function<Block, TextureMapping> TEXTURE_MAP_SOURCE_SIDE =
                base -> new TextureMapping().put(TextureSlot.ALL, new Material(BuiltInRegistries.BLOCK.getKey(base).withPath(path -> "block/" + path + "_side")));

        public static Function<Block, TextureMapping> textureMapAllFromVanilla(String vanillaTexturePath) {
            return base -> new TextureMapping().put(TextureSlot.ALL, new Material(Identifier.withDefaultNamespace(vanillaTexturePath)));
        }

    }
}
