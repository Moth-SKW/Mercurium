package moth.mercurium.item;

import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class EnchantedGoldenFoodRegistry {
    public static final int BASE_EFFECT_DURATION_TICKS = 5 * 60 * 20;

    private static final List<EffectSpec> BASE_EFFECTS = List.of(
            effect(net.minecraft.entity.effect.StatusEffects.RESISTANCE, BASE_EFFECT_DURATION_TICKS, 0),
            effect(net.minecraft.entity.effect.StatusEffects.FIRE_RESISTANCE, BASE_EFFECT_DURATION_TICKS, 0)
    );
    private static final Map<Item, Definition> DEFINITIONS = new LinkedHashMap<>();

    private EnchantedGoldenFoodRegistry() {
    }

    public static Definition definition(
            int nutrition,
            float saturationModifier,
            EffectSpec firstUniqueEffect,
            EffectSpec secondUniqueEffect
    ) {
        return new Definition(nutrition, saturationModifier, List.of(firstUniqueEffect, secondUniqueEffect));
    }

    public static EffectSpec effect(RegistryEntry<StatusEffect> effect, int durationTicks, int amplifier) {
        return new EffectSpec(effect, durationTicks, amplifier);
    }

    public static Item.Settings apply(Item.Settings settings, Definition definition) {
        return settings
                .food(food(definition), consumable(definition))
                .rarity(Rarity.EPIC)
                .component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
    }

    public static void apply(ComponentMap.Builder builder, Definition definition) {
        ConsumableComponent existingConsumable = builder.getOrDefault(
                DataComponentTypes.CONSUMABLE,
                ConsumableComponent.builder().build()
        );
        builder.add(DataComponentTypes.FOOD, food(definition));
        builder.add(Objects.requireNonNull(DataComponentTypes.CONSUMABLE), consumable(definition, existingConsumable));
        builder.add(DataComponentTypes.RARITY, Rarity.EPIC);
        builder.add(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
    }

    public static void register(Item item, Definition definition) {
        Definition previous = DEFINITIONS.putIfAbsent(item, definition);
        if (previous != null) {
            throw new IllegalStateException("An enchanted golden food definition is already registered for " + item);
        }
    }

    public static Map<Item, Definition> definitions() {
        return Map.copyOf(DEFINITIONS);
    }

    private static FoodComponent food(Definition definition) {
        return new FoodComponent(definition.nutrition(), definition.saturationModifier(), true);
    }

    private static ConsumableComponent consumable(Definition definition) {
        ConsumableComponent.Builder builder = ConsumableComponent.builder();
        for (EffectSpec effect : allEffects(definition)) {
            builder.consumeEffect(consumeEffect(effect));
        }
        return builder.build();
    }

    private static ConsumableComponent consumable(Definition definition, ConsumableComponent template) {
        return new ConsumableComponent(
                template.consumeSeconds(),
                template.useAction(),
                template.sound(),
                template.hasConsumeParticles(),
                allEffects(definition).stream().map(EnchantedGoldenFoodRegistry::consumeEffect).toList()
        );
    }

    private static List<EffectSpec> allEffects(Definition definition) {
        List<EffectSpec> effects = new ArrayList<>(BASE_EFFECTS);
        effects.addAll(definition.uniqueEffects());
        return effects;
    }

    private static ConsumeEffect consumeEffect(EffectSpec effect) {
        return new ApplyEffectsConsumeEffect(
                new StatusEffectInstance(effect.effect(), effect.durationTicks(), effect.amplifier()),
                1.0F
        );
    }

    public record Definition(int nutrition, float saturationModifier, List<EffectSpec> uniqueEffects) {
        public Definition {
            if (nutrition < 0) {
                throw new IllegalArgumentException("Enchanted golden food nutrition cannot be negative");
            }
            if (saturationModifier < 0.0F) {
                throw new IllegalArgumentException("Enchanted golden food saturation cannot be negative");
            }

            uniqueEffects = List.copyOf(uniqueEffects);
            if (uniqueEffects.size() != 2) {
                throw new IllegalArgumentException("Enchanted golden foods must define exactly two unique effects");
            }

            Set<RegistryEntry<StatusEffect>> seenEffects = new HashSet<>();
            for (EffectSpec baseEffect : BASE_EFFECTS) {
                seenEffects.add(baseEffect.effect());
            }
            for (EffectSpec uniqueEffect : uniqueEffects) {
                if (!seenEffects.add(uniqueEffect.effect())) {
                    throw new IllegalArgumentException("Enchanted golden food effects must not duplicate shared or unique effects");
                }
            }
        }
    }

    public record EffectSpec(RegistryEntry<StatusEffect> effect, int durationTicks, int amplifier) {
        public EffectSpec {
            if (durationTicks <= 0) {
                throw new IllegalArgumentException("Effect duration must be positive");
            }
            if (amplifier < 0) {
                throw new IllegalArgumentException("Effect amplifier cannot be negative");
            }
        }
    }
}
