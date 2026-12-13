package moth.mercurium.mixin;

import moth.mercurium.entity.attribute.ModEntityAttributes;
import moth.mercurium.fire.FireAffinityBurnState;
import moth.mercurium.fire.FireAffinityLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin extends Entity {
    private LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Shadow public abstract double getAttributeValue(RegistryEntry<EntityAttribute> attribute);

    @Inject(method = "createLivingAttributes", at = @At("RETURN"))
    private static void mercurium$addMercuriumAttributes(CallbackInfoReturnable<DefaultAttributeContainer.Builder> cir) {
        cir.getReturnValue()
                .add(ModEntityAttributes.FIRE_AFFINITY)
                .add(ModEntityAttributes.EXPERIENCE_BONUS);
    }

    @Inject(method = "setOnFireForTicks", at = @At("HEAD"), cancellable = true)
    private void mercurium$applyFireAffinityDuration(int ticks, CallbackInfo ci) {
        LivingEntity entity = (LivingEntity)(Object)this;
        int oldFireTicks = this.getFireTicks();
        boolean useFireAffinity = !FireAffinityLogic.isFireAspectIgnition();
        int adjustedTicks = MathHelper.ceil(ticks * this.getAttributeValue(EntityAttributes.BURNING_TIME));

        if (useFireAffinity) {
            adjustedTicks += FireAffinityLogic.getExtraFireDurationTicks(entity);
        }

        super.setOnFireForTicks(adjustedTicks);

        if (this.getFireTicks() > oldFireTicks && entity instanceof FireAffinityBurnState burnState) {
            burnState.mercurium$setFireAffinityApplies(useFireAffinity);
            if (useFireAffinity && oldFireTicks <= 0) {
                burnState.mercurium$primeFireAffinityDamageProgress();
            }
        }

        ci.cancel();
    }
}
