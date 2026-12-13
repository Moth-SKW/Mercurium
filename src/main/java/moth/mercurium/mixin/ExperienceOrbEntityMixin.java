package moth.mercurium.mixin;

import moth.mercurium.experience.ExperienceBonusLogic;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.entity.ExperienceOrbEntity.class)
abstract class ExperienceOrbEntityMixin {
    @Redirect(
            method = "onPlayerCollision",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/PlayerEntity;addExperience(I)V"
            )
    )
    private void mercurium$applyExperienceBonus(PlayerEntity player, int experience) {
        player.addExperience(ExperienceBonusLogic.apply(player, experience));
    }
}
