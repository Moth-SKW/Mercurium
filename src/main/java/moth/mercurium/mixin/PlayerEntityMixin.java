package moth.mercurium.mixin;

import moth.mercurium.experience.ExperienceBonusState;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerEntity.class)
abstract class PlayerEntityMixin implements ExperienceBonusState {
    @Unique
    private double mercurium$experienceBonusRemainder;

    @Override
    public double mercurium$getExperienceBonusRemainder() {
        return this.mercurium$experienceBonusRemainder;
    }

    @Override
    public void mercurium$setExperienceBonusRemainder(double remainder) {
        this.mercurium$experienceBonusRemainder = remainder;
    }
}
