package moth.mercurium.fire;

import moth.mercurium.entity.attribute.ModEntityAttributes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;

public final class FireAffinityLogic {
    private static final double NETHERITE_ARMOR_FIRE_AFFINITY = 0.125;
    private static final double FIRE_DURATION_TICKS_PER_AFFINITY_POINT = 10.0 / NETHERITE_ARMOR_FIRE_AFFINITY;
    private static final ThreadLocal<Integer> FIRE_ASPECT_IGNITION_DEPTH = ThreadLocal.withInitial(() -> 0);

    private FireAffinityLogic() {}

    public static void withFireAspectIgnition(Runnable action) {
        FIRE_ASPECT_IGNITION_DEPTH.set(FIRE_ASPECT_IGNITION_DEPTH.get() + 1);
        try {
            action.run();
        } finally {
            int depth = FIRE_ASPECT_IGNITION_DEPTH.get() - 1;
            if (depth <= 0) {
                FIRE_ASPECT_IGNITION_DEPTH.remove();
            } else {
                FIRE_ASPECT_IGNITION_DEPTH.set(depth);
            }
        }
    }

    public static boolean isFireAspectIgnition() {
        return FIRE_ASPECT_IGNITION_DEPTH.get() > 0;
    }

    public static boolean hasFireAspect(ServerWorld world, ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }

        Registry<Enchantment> enchantments = world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
        return enchantments.getOptional(Enchantments.FIRE_ASPECT)
                .map(fireAspect -> EnchantmentHelper.getLevel(fireAspect, stack) > 0)
                .orElse(false);
    }

    public static int getExtraFireDurationTicks(LivingEntity entity) {
        return (int)Math.round(getFireAffinity(entity) * FIRE_DURATION_TICKS_PER_AFFINITY_POINT);
    }

    public static double getFireTickRate(LivingEntity entity) {
        return MathHelper.clamp(1.0 - getFireAffinity(entity), 0.0, 1.0);
    }

    private static double getFireAffinity(LivingEntity entity) {
        if (!entity.getAttributes().hasAttribute(ModEntityAttributes.FIRE_AFFINITY)) {
            return 0.0;
        }

        return MathHelper.clamp(entity.getAttributeValue(ModEntityAttributes.FIRE_AFFINITY), 0.0, 1.0);
    }
}
