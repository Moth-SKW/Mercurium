package moth.mercurium.entity.attribute;

import moth.mercurium.MercuriumMod;
import net.minecraft.entity.attribute.ClampedEntityAttribute;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public final class ModEntityAttributes {
    public static final RegistryEntry<EntityAttribute> FIRE_AFFINITY = Registry.registerReference(
            Registries.ATTRIBUTE,
            MercuriumMod.id("fire_affinity"),
            new ClampedEntityAttribute("attribute.name.mercurium.fire_affinity", 0.0, 0.0, 1.0).setTracked(true)
    );
    public static final RegistryEntry<EntityAttribute> EXPERIENCE_BONUS = Registry.registerReference(
            Registries.ATTRIBUTE,
            MercuriumMod.id("experience_bonus"),
            new ClampedEntityAttribute("attribute.name.mercurium.experience_bonus", 0.0, 0.0, 10.0).setTracked(true)
    );

    private ModEntityAttributes() {}

    public static void init() {}
}
