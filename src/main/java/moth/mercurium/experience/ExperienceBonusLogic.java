package moth.mercurium.experience;

import moth.mercurium.entity.attribute.ModEntityAttributes;
import net.minecraft.entity.player.PlayerEntity;

public final class ExperienceBonusLogic {
    private ExperienceBonusLogic() {
    }

    public static int apply(PlayerEntity player, int experience) {
        if (experience <= 0 || !(player instanceof ExperienceBonusState state)) {
            return experience;
        }

        double bonus = player.getAttributeValue(ModEntityAttributes.EXPERIENCE_BONUS);
        if (bonus <= 0.0) {
            state.mercurium$setExperienceBonusRemainder(0.0);
            return experience;
        }

        double adjustedExperience = experience * (1.0 + bonus) + state.mercurium$getExperienceBonusRemainder();
        int awardedExperience = (int)Math.min(Math.floor(adjustedExperience), Integer.MAX_VALUE);
        state.mercurium$setExperienceBonusRemainder(adjustedExperience - awardedExperience);
        return awardedExperience;
    }
}
