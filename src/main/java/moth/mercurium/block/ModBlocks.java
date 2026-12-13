package moth.mercurium.block;

import moth.mercurium.MercuriumMod;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.block.MapColor;
import net.minecraft.item.Item;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public final class ModBlocks {
    public static final Block AURUM_BLOCK = registerWithItem("aurum_block",
            new Block(settings("aurum_block", Block.Settings.copy(Blocks.GOLD_BLOCK).mapColor(MapColor.GOLD))),
            new Item.Settings().rarity(Rarity.RARE));
    public static final Block FERRUM_ORE = registerWithItem("ferrum_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),
                    settings("ferrum_ore", Block.Settings.copy(Blocks.DIAMOND_ORE))),
            new Item.Settings());
    public static final Block DEEPSLATE_FERRUM_ORE = registerWithItem("deepslate_ferrum_ore",
            new ExperienceDroppingBlock(UniformIntProvider.create(3, 7),
                    settings("deepslate_ferrum_ore", Block.Settings.copy(Blocks.DEEPSLATE_DIAMOND_ORE))),
            new Item.Settings());
    public static final Block FERRUM_BLOCK = registerWithItem("ferrum_block",
            new Block(settings("ferrum_block", Block.Settings.copy(Blocks.DIAMOND_BLOCK))),
            new Item.Settings());
    public static final Block ROSE_GOLD_BLOCK = registerWithItem("rose_gold_block",
            new Block(settings("rose_gold_block", Block.Settings.copy(Blocks.GOLD_BLOCK).mapColor(MapColor.PINK))),
            new Item.Settings());
    public static final Block RAW_FERRUM_BLOCK = registerWithItem("raw_ferrum_block",
            new Block(settings("raw_ferrum_block", Block.Settings.copy(Blocks.RAW_IRON_BLOCK))),
            new Item.Settings());

    private ModBlocks() {}

    public static void init() {
    }

    private static <T extends Block> T registerWithItem(String name, T block, Item.Settings itemSettings) {
        return MercuriumMod.MOD.block(name, block, itemSettings(name, itemSettings));
    }

    private static Block.Settings settings(String name, Block.Settings settings) {
        return settings.registryKey(MercuriumMod.MOD.blockKey(name));
    }

    private static Item.Settings itemSettings(String name, Item.Settings settings) {
        return settings.registryKey(MercuriumMod.MOD.itemKey(name));
    }
}
