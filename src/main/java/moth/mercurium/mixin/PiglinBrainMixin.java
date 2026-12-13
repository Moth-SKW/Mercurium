package moth.mercurium.mixin;

import moth.mercurium.piglin.AurumPiglinLogic;
import moth.mercurium.piglin.PiglinBarteringLogic;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(PiglinBrain.class)
abstract class PiglinBrainMixin {
    @Unique
    private static final ThreadLocal<ItemStack> mercurium$barterOffer = new ThreadLocal<>();
    @Unique
    private static final ThreadLocal<PiglinEntity> mercurium$barteringPiglin = new ThreadLocal<>();

    @Inject(method = "isWearingPiglinSafeArmor", at = @At("HEAD"), cancellable = true)
    private static void mercurium$acceptAurumTrim(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (AurumPiglinLogic.isWearingAurumTrim(entity)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "acceptsForBarter", at = @At("HEAD"), cancellable = true)
    private static void mercurium$acceptCustomBarterItems(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (PiglinBarteringLogic.isPiglinBarterItem(stack)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "consumeOffHandItem", at = @At("HEAD"))
    private static void mercurium$rememberCustomBarterOffer(
            ServerWorld world,
            PiglinEntity piglin,
            boolean shouldBarter,
            CallbackInfo ci
    ) {
        mercurium$barterOffer.remove();
        mercurium$barteringPiglin.remove();

        ItemStack offer = piglin.getOffHandStack();
        if (shouldBarter && PiglinBarteringLogic.isPiglinBarterItem(offer)) {
            mercurium$barterOffer.set(offer.copy());
            mercurium$barteringPiglin.set(piglin);
        }
    }

    @ModifyArg(
            method = "consumeOffHandItem",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/mob/PiglinBrain;doBarter(Lnet/minecraft/entity/mob/PiglinEntity;Ljava/util/List;)V"
            ),
            index = 1
    )
    private static List<ItemStack> mercurium$addCustomBarterRolls(List<ItemStack> firstRoll) {
        ItemStack offer = mercurium$barterOffer.get();
        PiglinEntity piglin = mercurium$barteringPiglin.get();
        mercurium$barterOffer.remove();
        mercurium$barteringPiglin.remove();

        if (offer == null || piglin == null) {
            return firstRoll;
        }

        int rolls = PiglinBarteringLogic.getBarterRolls(offer);
        if (rolls <= 1) {
            return firstRoll;
        }

        List<ItemStack> allRolls = new ArrayList<>(firstRoll);
        for (int roll = 1; roll < rolls; roll++) {
            allRolls.addAll(PiglinBrainInvoker.mercurium$getBarteredItem(piglin));
        }
        return allRolls;
    }

    @Inject(method = "consumeOffHandItem", at = @At("TAIL"))
    private static void mercurium$clearCustomBarterOffer(
            ServerWorld world,
            PiglinEntity piglin,
            boolean shouldBarter,
            CallbackInfo ci
    ) {
        mercurium$barterOffer.remove();
        mercurium$barteringPiglin.remove();
    }
}
