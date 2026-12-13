package moth.mercurium.piglin;

import moth.mercurium.block.ModBlocks;
import moth.mercurium.item.ModItemTags;
import moth.mercurium.item.ModItems;
import net.minecraft.item.ItemStack;

public final class PiglinBarteringLogic {
    public static final int AURUM_BARTER_ROLLS = 6;
    public static final int AURUM_BLOCK_BARTER_ROLLS = AURUM_BARTER_ROLLS * 9;
    public static final int ENCHANTED_GOLDEN_FOOD_BARTER_ROLLS = 10;
    public static final int AURUM_NUGGET_BARTER_ROLLS = 1;

    private PiglinBarteringLogic() {
    }

    public static boolean isPiglinBarterItem(ItemStack stack) {
        return stack.isIn(ModItemTags.PIGLIN_BARTER_ITEMS);
    }

    public static int getBarterRolls(ItemStack stack) {
        if (stack.isOf(ModItems.AURUM)) {
            return AURUM_BARTER_ROLLS;
        }

        if (stack.isOf(ModBlocks.AURUM_BLOCK.asItem())) {
            return AURUM_BLOCK_BARTER_ROLLS;
        }

        if (stack.isIn(ModItemTags.ENCHANTED_GOLDEN_FOODS)) {
            return ENCHANTED_GOLDEN_FOOD_BARTER_ROLLS;
        }

        return AURUM_NUGGET_BARTER_ROLLS;
    }
}
