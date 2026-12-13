package moth.mercurium.mixin;

import moth.mercurium.interaction.FerrumToolAutoPickupLogic;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
abstract class BlockMixin {
    @Inject(
            method = "dropStack(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/item/ItemStack;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void mercurium$insertFerrumMinedDrops(
            World world,
            BlockPos pos,
            ItemStack stack,
            CallbackInfo ci
    ) {
        if (FerrumToolAutoPickupLogic.tryInsertDrop(world, pos, stack)) {
            ci.cancel();
        }
    }
}
