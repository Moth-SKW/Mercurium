package moth.mercurium.mixin;

import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

@Mixin(PiglinBrain.class)
interface PiglinBrainInvoker {
    @Invoker("getBarteredItem")
    static List<ItemStack> mercurium$getBarteredItem(PiglinEntity piglin) {
        throw new AssertionError();
    }
}
