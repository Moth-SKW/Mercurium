package moth.mercurium.interaction;

import moth.mercurium.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;

import java.util.Set;

public final class FerrumToolAutoPickupLogic {
    private static final Set<Item> FERRUM_TOOLS = Set.of(
            ModItems.FERRUM_SWORD,
            ModItems.FERRUM_SHOVEL,
            ModItems.FERRUM_PICKAXE,
            ModItems.FERRUM_AXE,
            ModItems.FERRUM_HOE,
            ModItems.FERRUM_SPEAR
    );
    private static final ThreadLocal<ActiveBreak> ACTIVE_BREAK = new ThreadLocal<>();

    private FerrumToolAutoPickupLogic() {
    }

    public static void runWithAutoPickup(
            PlayerEntity player,
            World world,
            BlockPos pos,
            BlockState state,
            ItemStack tool,
            Runnable afterBreak
    ) {
        if (!isEligible(tool, state)) {
            afterBreak.run();
            return;
        }

        ActiveBreak previousBreak = ACTIVE_BREAK.get();
        ACTIVE_BREAK.set(new ActiveBreak(player, world, pos.toImmutable()));
        try {
            afterBreak.run();
        } finally {
            if (previousBreak == null) {
                ACTIVE_BREAK.remove();
            } else {
                ACTIVE_BREAK.set(previousBreak);
            }
        }
    }

    public static boolean tryInsertDrop(World world, BlockPos pos, ItemStack stack) {
        ActiveBreak activeBreak = ACTIVE_BREAK.get();
        if (activeBreak == null
                || activeBreak.world != world
                || !activeBreak.pos.equals(pos)
                || stack.isEmpty()
                || !(world instanceof ServerWorld serverWorld)
                || !serverWorld.getGameRules().getValue(GameRules.DO_TILE_DROPS)) {
            return false;
        }

        activeBreak.player.getInventory().insertStack(stack);
        return stack.isEmpty();
    }

    private static boolean isEligible(ItemStack tool, BlockState state) {
        return FERRUM_TOOLS.contains(tool.getItem()) && tool.isSuitableFor(state);
    }

    private record ActiveBreak(PlayerEntity player, World world, BlockPos pos) {
    }
}
