package moth.mercurium.item;

import moth.mercurium.MercuriumMod;
import moth.mercurium.block.ModBlocks;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

public final class ModItemGroups {
    private static final ItemConvertible[] AURUM_ITEMS = {
            ModItems.AURUM_NUGGET,
            ModItems.AURUM,
            ModBlocks.AURUM_BLOCK,
            Items.GOLDEN_CARROT,
            ModItems.ENCHANTED_GOLDEN_CARROT,
            ModItems.GOLDEN_POTATO,
            ModItems.ENCHANTED_GOLDEN_POTATO,
            ModItems.GOLDEN_BEETROOT,
            ModItems.ENCHANTED_GOLDEN_BEETROOT,
            ModItems.GOLDEN_GLOW_BERRIES,
            ModItems.ENCHANTED_GOLDEN_GLOW_BERRIES,
            ModItems.GOLDEN_SWEET_BERRIES,
            ModItems.ENCHANTED_GOLDEN_SWEET_BERRIES,
            Items.GLISTERING_MELON_SLICE,
            ModItems.ENCHANTED_GLISTERING_MELON_SLICE,
            Items.GOLDEN_APPLE,
            Items.ENCHANTED_GOLDEN_APPLE
    };
    private static final ItemConvertible[] FERRUM_ITEMS = {
            ModItems.RAW_FERRUM,
            ModBlocks.RAW_FERRUM_BLOCK,
            ModBlocks.FERRUM_ORE,
            ModBlocks.DEEPSLATE_FERRUM_ORE,
            ModItems.FERRUM_NUGGET,
            ModItems.FERRUM,
            ModBlocks.FERRUM_BLOCK,
            ModItems.FERRUM_SWORD,
            ModItems.FERRUM_SPEAR,
            ModItems.FERRUM_SHOVEL,
            ModItems.FERRUM_PICKAXE,
            ModItems.FERRUM_AXE,
            ModItems.FERRUM_HOE,
            ModItems.FERRUM_HELMET,
            ModItems.FERRUM_CHESTPLATE,
            ModItems.FERRUM_LEGGINGS,
            ModItems.FERRUM_BOOTS
    };
    private static final ItemConvertible[] ROSE_GOLD_ITEMS = {
            ModItems.ROSE_GOLD_NUGGET,
            ModItems.ROSE_GOLD_INGOT,
            ModBlocks.ROSE_GOLD_BLOCK,
            ModItems.ROSE_GOLD_SWORD,
            ModItems.ROSE_GOLD_SPEAR,
            ModItems.ROSE_GOLD_SHOVEL,
            ModItems.ROSE_GOLD_PICKAXE,
            ModItems.ROSE_GOLD_AXE,
            ModItems.ROSE_GOLD_HOE,
            ModItems.ROSE_GOLD_HELMET,
            ModItems.ROSE_GOLD_CHESTPLATE,
            ModItems.ROSE_GOLD_LEGGINGS,
            ModItems.ROSE_GOLD_BOOTS
    };

    public static final ItemGroup MERCURIUM = createMercuriumTab();

    private ModItemGroups() {}

    public static void init() {
    }

    private static ItemGroup createMercuriumTab() {
        return MercuriumMod.MOD.tabBuilder("mercurium")
                .icon(() -> new ItemStack(ModItems.AURUM))
                .displayName(Text.translatable("itemGroup.mercurium"))
                .add(AURUM_ITEMS)
                .add(FERRUM_ITEMS)
                .add(ROSE_GOLD_ITEMS)
                .build();
    }
}
