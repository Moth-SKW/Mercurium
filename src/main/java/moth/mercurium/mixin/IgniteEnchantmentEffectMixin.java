package moth.mercurium.mixin;

import moth.mercurium.fire.FireAffinityLogic;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.entity.IgniteEnchantmentEffect;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(IgniteEnchantmentEffect.class)
abstract class IgniteEnchantmentEffectMixin {
    @Redirect(
            method = "apply",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/Entity;setOnFireFor(F)V"
            )
    )
    private void mercurium$skipFireAffinityForFireAspect(
            Entity entity,
            float seconds,
            ServerWorld world,
            int level,
            EnchantmentEffectContext context,
            Entity user,
            Vec3d pos
    ) {
        if (FireAffinityLogic.hasFireAspect(world, context.stack())) {
            FireAffinityLogic.withFireAspectIgnition(() -> entity.setOnFireFor(seconds));
        } else {
            entity.setOnFireFor(seconds);
        }
    }
}
