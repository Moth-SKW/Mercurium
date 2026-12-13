package moth.mercurium.mixin;

import moth.mercurium.fire.FireAffinityBurnState;
import moth.mercurium.fire.FireAffinityLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
abstract class EntityMixin implements FireAffinityBurnState {
    @Shadow private int fireTicks;

    @Unique private boolean mercurium$fireAffinityApplies = true;
    @Unique private double mercurium$fireDamageProgress;
    @Unique private boolean mercurium$wasBurnedInLava;

    @Shadow public abstract World getEntityWorld();

    @Shadow public abstract boolean isFireImmune();

    @Shadow public abstract boolean isInLava();

    @Shadow public abstract boolean damage(ServerWorld world, DamageSource source, float amount);

    @Shadow public abstract DamageSources getDamageSources();

    @Inject(method = "baseTick", at = @At("HEAD"))
    private void mercurium$tickFireAffinityDamage(CallbackInfo ci) {
        Entity entity = (Entity)(Object)this;
        if (!(entity instanceof LivingEntity livingEntity) || !this.mercurium$shouldHandleFireDamage(livingEntity)) {
            return;
        }

        double fireTickRate = FireAffinityLogic.getFireTickRate(livingEntity);
        if (fireTickRate <= 0.0) {
            this.mercurium$fireDamageProgress = 0.0;
            return;
        }

        this.mercurium$fireDamageProgress += fireTickRate;
        if (this.mercurium$fireDamageProgress >= 20.0) {
            this.damage((ServerWorld)this.getEntityWorld(), this.getDamageSources().onFire(), 1.0F);
            this.mercurium$fireDamageProgress -= 20.0;
        }
    }

    @Redirect(
            method = "baseTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/Entity;damage(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z"
            )
    )
    private boolean mercurium$replaceVanillaFireDamage(Entity entity, ServerWorld world, DamageSource source, float amount) {
        if (entity instanceof LivingEntity livingEntity && this.mercurium$shouldHandleFireDamage(livingEntity)) {
            return false;
        }

        return entity.damage(world, source, amount);
    }

    @Inject(method = "baseTick", at = @At("TAIL"))
    private void mercurium$extinguishLavaFireTwiceAsFast(CallbackInfo ci) {
        Entity entity = (Entity)(Object)this;
        if (!(entity instanceof LivingEntity livingEntity) || !(this.getEntityWorld() instanceof ServerWorld)) {
            return;
        }

        if (this.isInLava() && this.fireTicks > 0) {
            this.mercurium$wasBurnedInLava = true;
            return;
        }

        if (this.mercurium$wasBurnedInLava
                && this.mercurium$fireAffinityApplies
                && this.fireTicks > 0
                && FireAffinityLogic.getFireTickRate(livingEntity) < 1.0) {
            entity.setFireTicks(this.fireTicks - 1);
        }
    }

    @Inject(method = "extinguish", at = @At("HEAD"))
    private void mercurium$resetFireAffinityOnExtinguish(CallbackInfo ci) {
        this.mercurium$resetFireAffinityDamageProgress();
    }

    @Inject(method = "setFireTicks", at = @At("HEAD"))
    private void mercurium$resetFireAffinityWhenCleared(int fireTicks, CallbackInfo ci) {
        if (fireTicks <= 0) {
            this.mercurium$resetFireAffinityDamageProgress();
            this.mercurium$fireAffinityApplies = true;
            this.mercurium$wasBurnedInLava = false;
        }
    }

    @Override
    public void mercurium$setFireAffinityApplies(boolean applies) {
        this.mercurium$fireAffinityApplies = applies;
        if (!applies) {
            this.mercurium$fireDamageProgress = 0.0;
        }
    }

    @Override
    public boolean mercurium$fireAffinityApplies() {
        return this.mercurium$fireAffinityApplies;
    }

    @Override
    public void mercurium$primeFireAffinityDamageProgress() {
        this.mercurium$fireDamageProgress = 20.0;
    }

    @Override
    public void mercurium$resetFireAffinityDamageProgress() {
        this.mercurium$fireDamageProgress = 0.0;
    }

    @Unique
    private boolean mercurium$shouldHandleFireDamage(LivingEntity entity) {
        return this.mercurium$fireAffinityApplies
                && this.fireTicks > 0
                && this.getEntityWorld() instanceof ServerWorld
                && !this.isFireImmune()
                && !this.isInLava()
                && FireAffinityLogic.getFireTickRate(entity) < 1.0;
    }
}
