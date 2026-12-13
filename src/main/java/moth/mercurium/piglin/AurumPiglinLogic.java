package moth.mercurium.piglin;

import moth.mercurium.MercuriumMod;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.trim.ArmorTrim;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class AurumPiglinLogic {
    private static final RegistryKey<ArmorTrimMaterial> AURUM_TRIM_MATERIAL =
            RegistryKey.of(RegistryKeys.TRIM_MATERIAL, MercuriumMod.id("aurum"));

    private AurumPiglinLogic() {
    }

    public static boolean isWearingAurumTrim(LivingEntity entity) {
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD,
                EquipmentSlot.CHEST,
                EquipmentSlot.LEGS,
                EquipmentSlot.FEET
        }) {
            ItemStack armorStack = entity.getEquippedStack(slot);
            ArmorTrim trim = armorStack.get(DataComponentTypes.TRIM);
            if (trim != null && trim.material().matchesKey(AURUM_TRIM_MATERIAL)) {
                return true;
            }
        }

        return false;
    }
}
