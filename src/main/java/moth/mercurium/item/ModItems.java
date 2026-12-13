package moth.mercurium.item;

import moth.mercurium.MercuriumMod;
import moth.mercurium.entity.attribute.ModEntityAttributes;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.ProvidesTrimMaterialComponent;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public final class ModItems {
    private static final RegistryKey<ArmorTrimMaterial> AURUM_TRIM_MATERIAL =
            RegistryKey.of(RegistryKeys.TRIM_MATERIAL, MercuriumMod.id("aurum"));
    private static final RegistryKey<ArmorTrimMaterial> FERRUM_TRIM_MATERIAL =
            RegistryKey.of(RegistryKeys.TRIM_MATERIAL, MercuriumMod.id("ferrum"));
    private static final RegistryKey<ArmorTrimMaterial> ROSE_GOLD_TRIM_MATERIAL =
            RegistryKey.of(RegistryKeys.TRIM_MATERIAL, MercuriumMod.id("rose_gold"));
    private static final int GOLDEN_CARROT_NIGHT_VISION_DURATION_TICKS = 30 * 20;
    private static final int ENCHANTED_GOLDEN_POTATO_HASTE_DURATION_TICKS = 5 * 60 * 20;
    private static final int ENCHANTED_GOLDEN_POTATO_STRENGTH_DURATION_TICKS = 5 * 60 * 20;
    private static final double NETHERITE_ARMOR_FIRE_AFFINITY = 0.125;
    private static final double ROSE_GOLD_ARMOR_EXPERIENCE_BONUS = 0.25;
    private static final double FERRUM_ARMOR_BLOCK_INTERACTION_RANGE = 0.75;
    private static final double FERRUM_TOOL_BLOCK_INTERACTION_RANGE = 1.0;
    private static final double FERRUM_WEAPON_ENTITY_INTERACTION_RANGE = 0.25;
    private static final FoodComponent GOLDEN_FOOD = foodWithSaturation(6, 14.4F);
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_APPLE_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    24.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.REGENERATION, 30 * 20, 4),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.ABSORPTION, 2 * 60 * 20, 3)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_CARROT_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.SATURATION, 1, 1),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.NIGHT_VISION, 8 * 60 * 20, 0)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_POTATO_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.HASTE, ENCHANTED_GOLDEN_POTATO_HASTE_DURATION_TICKS, 2),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.STRENGTH, ENCHANTED_GOLDEN_POTATO_STRENGTH_DURATION_TICKS, 1)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_BEETROOT_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.REGENERATION, 60 * 20, 1),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.HEALTH_BOOST, 5 * 60 * 20, 1)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_GLOW_BERRIES_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.NIGHT_VISION, 8 * 60 * 20, 0),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.GLOWING, 5 * 60 * 20, 0)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GOLDEN_SWEET_BERRIES_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.SPEED, 5 * 60 * 20, 1),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.JUMP_BOOST, 5 * 60 * 20, 1)
            );
    private static final EnchantedGoldenFoodRegistry.Definition ENCHANTED_GLISTERING_MELON_SLICE_DEFINITION =
            EnchantedGoldenFoodRegistry.definition(
                    16,
                    28.0F,
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.REGENERATION, 2 * 60 * 20, 1),
                    EnchantedGoldenFoodRegistry.effect(StatusEffects.ABSORPTION, 5 * 60 * 20, 1)
            );

    public static final Item AURUM = register("aurum", settings ->
            new Item(settings
                    .rarity(Rarity.RARE)
                    .component(DataComponentTypes.PROVIDES_TRIM_MATERIAL,
                            providesTrimMaterial(AURUM_TRIM_MATERIAL))));
    public static final Item AURUM_NUGGET = register("aurum_nugget",
            settings -> new Item(settings.rarity(Rarity.RARE)));
    public static final Item RAW_FERRUM = register("raw_ferrum", Item::new);
    public static final Item FERRUM = register("ferrum", settings ->
            new Item(settings
                    .component(DataComponentTypes.PROVIDES_TRIM_MATERIAL,
                            providesTrimMaterial(FERRUM_TRIM_MATERIAL))));
    public static final Item FERRUM_NUGGET = register("ferrum_nugget", Item::new);
    public static final Item FERRUM_SWORD = register("ferrum_sword", settings ->
            new Item(settings.sword(ModEquipmentMaterials.FERRUM_TOOL, 3.0F, -2.4F)));
    public static final Item FERRUM_SHOVEL = register("ferrum_shovel", settings ->
            new ShovelItem(ModEquipmentMaterials.FERRUM_TOOL, 1.5F, -3.0F, settings));
    public static final Item FERRUM_PICKAXE = register("ferrum_pickaxe", settings ->
            new Item(settings.pickaxe(ModEquipmentMaterials.FERRUM_TOOL, 1.0F, -2.8F)));
    public static final Item FERRUM_AXE = register("ferrum_axe", settings ->
            new AxeItem(ModEquipmentMaterials.FERRUM_TOOL, 5.0F, -3.0F, settings));
    public static final Item FERRUM_HOE = register("ferrum_hoe", settings ->
            new HoeItem(ModEquipmentMaterials.FERRUM_TOOL, -3.0F, 0.0F, settings));
    public static final Item FERRUM_SPEAR = register("ferrum_spear", settings ->
            new Item(settings.spear(
                    ModEquipmentMaterials.FERRUM_TOOL,
                    1.05F, 1.075F, 0.5F, 3.0F, 7.5F, 6.5F, 5.1F, 10.0F, 4.6F
            )));
    public static final Item FERRUM_HELMET = register("ferrum_helmet", settings ->
            new Item(settings.armor(ModEquipmentMaterials.FERRUM_ARMOR, EquipmentType.HELMET)));
    public static final Item FERRUM_CHESTPLATE = register("ferrum_chestplate", settings ->
            new Item(settings.armor(ModEquipmentMaterials.FERRUM_ARMOR, EquipmentType.CHESTPLATE)));
    public static final Item FERRUM_LEGGINGS = register("ferrum_leggings", settings ->
            new Item(settings.armor(ModEquipmentMaterials.FERRUM_ARMOR, EquipmentType.LEGGINGS)));
    public static final Item FERRUM_BOOTS = register("ferrum_boots", settings ->
            new Item(settings.armor(ModEquipmentMaterials.FERRUM_ARMOR, EquipmentType.BOOTS)));
    public static final Item ROSE_GOLD_INGOT = register("rose_gold_ingot", settings ->
            new Item(settings
                    .component(DataComponentTypes.PROVIDES_TRIM_MATERIAL,
                            providesTrimMaterial(ROSE_GOLD_TRIM_MATERIAL))));
    public static final Item ROSE_GOLD_NUGGET = register("rose_gold_nugget", Item::new);
    public static final Item ROSE_GOLD_SWORD = register("rose_gold_sword", settings ->
            new Item(settings.sword(ModEquipmentMaterials.ROSE_GOLD_TOOL, 4.5F, -2.4F)));
    public static final Item ROSE_GOLD_SHOVEL = register("rose_gold_shovel", settings ->
            new ShovelItem(ModEquipmentMaterials.ROSE_GOLD_TOOL, 2.0F, -3.0F, settings));
    public static final Item ROSE_GOLD_PICKAXE = register("rose_gold_pickaxe", settings ->
            new Item(settings.pickaxe(ModEquipmentMaterials.ROSE_GOLD_TOOL, 1.5F, -2.8F)));
    public static final Item ROSE_GOLD_AXE = register("rose_gold_axe", settings ->
            new AxeItem(ModEquipmentMaterials.ROSE_GOLD_TOOL, 6.0F, -3.0F, settings));
    public static final Item ROSE_GOLD_HOE = register("rose_gold_hoe", settings ->
            new HoeItem(ModEquipmentMaterials.ROSE_GOLD_TOOL, 1.5F, -2.0F, settings));
    public static final Item ROSE_GOLD_SPEAR = register("rose_gold_spear", settings ->
            new Item(settings.spear(
                    ModEquipmentMaterials.ROSE_GOLD_TOOL,
                    0.95F, 0.7F, 0.7F, 3.5F, 10.0F, 8.5F, 5.1F, 13.75F, 4.6F
            )));
    public static final Item ROSE_GOLD_HELMET = register("rose_gold_helmet", settings ->
            new Item(settings.armor(ModEquipmentMaterials.ROSE_GOLD_ARMOR, EquipmentType.HELMET)));
    public static final Item ROSE_GOLD_CHESTPLATE = register("rose_gold_chestplate", settings ->
            new Item(settings.armor(ModEquipmentMaterials.ROSE_GOLD_ARMOR, EquipmentType.CHESTPLATE)));
    public static final Item ROSE_GOLD_LEGGINGS = register("rose_gold_leggings", settings ->
            new Item(settings.armor(ModEquipmentMaterials.ROSE_GOLD_ARMOR, EquipmentType.LEGGINGS)));
    public static final Item ROSE_GOLD_BOOTS = register("rose_gold_boots", settings ->
            new Item(settings.armor(ModEquipmentMaterials.ROSE_GOLD_ARMOR, EquipmentType.BOOTS)));
    public static final Item GOLDEN_POTATO = register("golden_potato", settings ->
            new Item(settings.food(GOLDEN_FOOD)));
    public static final Item GOLDEN_BEETROOT = register("golden_beetroot", settings ->
            new Item(settings.food(GOLDEN_FOOD)));
    public static final Item GOLDEN_GLOW_BERRIES = register("golden_glow_berries", settings ->
            new Item(settings.food(GOLDEN_FOOD)));
    public static final Item GOLDEN_SWEET_BERRIES = register("golden_sweet_berries", settings ->
            new Item(settings.food(GOLDEN_FOOD)));
    public static final Item ENCHANTED_GOLDEN_POTATO = registerEnchantedGoldenFood(
            "enchanted_golden_potato",
            ENCHANTED_GOLDEN_POTATO_DEFINITION
    );
    public static final Item ENCHANTED_GOLDEN_BEETROOT = registerEnchantedGoldenFood(
            "enchanted_golden_beetroot",
            ENCHANTED_GOLDEN_BEETROOT_DEFINITION
    );
    public static final Item ENCHANTED_GOLDEN_GLOW_BERRIES = registerEnchantedGoldenFood(
            "enchanted_golden_glow_berries",
            ENCHANTED_GOLDEN_GLOW_BERRIES_DEFINITION
    );
    public static final Item ENCHANTED_GOLDEN_SWEET_BERRIES = registerEnchantedGoldenFood(
            "enchanted_golden_sweet_berries",
            ENCHANTED_GOLDEN_SWEET_BERRIES_DEFINITION
    );
    public static final Item ENCHANTED_GLISTERING_MELON_SLICE = registerEnchantedGoldenFood(
            "enchanted_glistering_melon_slice",
            ENCHANTED_GLISTERING_MELON_SLICE_DEFINITION
    );
    public static final Item ENCHANTED_GOLDEN_CARROT = registerEnchantedGoldenFood(
            "enchanted_golden_carrot",
            ENCHANTED_GOLDEN_CARROT_DEFINITION
    );

    static {
        EnchantedGoldenFoodRegistry.register(Items.ENCHANTED_GOLDEN_APPLE, ENCHANTED_GOLDEN_APPLE_DEFINITION);
    }

    private ModItems() {}

    public static void init() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            context.modify(Items.GLISTERING_MELON_SLICE, builder -> {
                builder.add(DataComponentTypes.FOOD, GOLDEN_FOOD);
                builder.add(DataComponentTypes.CONSUMABLE, ConsumableComponent.builder().build());
            });
            context.modify(Objects.requireNonNull(List.of(
                    Items.NETHERITE_HELMET,
                    Items.NETHERITE_CHESTPLATE,
                    Items.NETHERITE_LEGGINGS,
                    Items.NETHERITE_BOOTS
            )), (builder, item) -> builder.add(
                    Objects.requireNonNull(DataComponentTypes.ATTRIBUTE_MODIFIERS),
                    withHiddenFireAffinity(
                            builder.getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT),
                            item
                    )
            ));
            context.modify(Objects.requireNonNull(Items.GOLDEN_CARROT), builder -> {
                ConsumableComponent consumable = builder.getOrDefault(
                        Objects.requireNonNull(DataComponentTypes.CONSUMABLE),
                        ConsumableComponent.builder().build()
                );
                builder.add(Objects.requireNonNull(DataComponentTypes.CONSUMABLE), appendEffects(
                        consumable,
                        new StatusEffectInstance(StatusEffects.NIGHT_VISION, GOLDEN_CARROT_NIGHT_VISION_DURATION_TICKS, 0)
                ));
            });
            context.modify(Objects.requireNonNull(Items.ENCHANTED_GOLDEN_APPLE), builder -> {
                EnchantedGoldenFoodRegistry.apply(builder, ENCHANTED_GOLDEN_APPLE_DEFINITION);
            });
            context.modify(Objects.requireNonNull(List.of(
                    ROSE_GOLD_HELMET,
                    ROSE_GOLD_CHESTPLATE,
                    ROSE_GOLD_LEGGINGS,
                    ROSE_GOLD_BOOTS
            )), (builder, item) -> {
                AttributeModifierSlot slot = roseGoldArmorSlot(item);
                builder.add(
                        Objects.requireNonNull(DataComponentTypes.ATTRIBUTE_MODIFIERS),
                        withAttributeModifier(
                                builder.getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT),
                                ModEntityAttributes.EXPERIENCE_BONUS,
                                new EntityAttributeModifier(
                                        MercuriumMod.id("rose_gold_armor_experience_bonus." + slot.asString()),
                                        ROSE_GOLD_ARMOR_EXPERIENCE_BONUS,
                                        EntityAttributeModifier.Operation.ADD_VALUE
                                ),
                                slot,
                                AttributeModifiersComponent.Display.getDefault()
                        )
                );
            });
            context.modify(Objects.requireNonNull(List.of(
                    FERRUM_HELMET,
                    FERRUM_CHESTPLATE,
                    FERRUM_LEGGINGS,
                    FERRUM_BOOTS
            )), (builder, item) -> {
                AttributeModifierSlot slot = ferrumArmorSlot(item);
                builder.add(
                        Objects.requireNonNull(DataComponentTypes.ATTRIBUTE_MODIFIERS),
                        withAttributeModifier(
                                builder.getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT),
                                EntityAttributes.BLOCK_INTERACTION_RANGE,
                                new EntityAttributeModifier(
                                        MercuriumMod.id("ferrum_armor_block_interaction_range." + slot.asString()),
                                        FERRUM_ARMOR_BLOCK_INTERACTION_RANGE,
                                        EntityAttributeModifier.Operation.ADD_VALUE
                                ),
                                slot,
                                AttributeModifiersComponent.Display.getDefault()
                        )
                );
            });
            context.modify(Objects.requireNonNull(List.of(
                    FERRUM_SWORD,
                    FERRUM_SHOVEL,
                    FERRUM_PICKAXE,
                    FERRUM_AXE,
                    FERRUM_HOE,
                    FERRUM_SPEAR
            )), (builder, item) -> {
                AttributeModifiersComponent component = builder.getOrDefault(
                        Objects.requireNonNull(DataComponentTypes.ATTRIBUTE_MODIFIERS),
                        AttributeModifiersComponent.DEFAULT
                );

                component = withAttributeModifier(
                        component,
                        EntityAttributes.BLOCK_INTERACTION_RANGE,
                        new EntityAttributeModifier(
                                MercuriumMod.id("ferrum_tool_block_interaction_range." + Registries.ITEM.getId(item).getPath()),
                                FERRUM_TOOL_BLOCK_INTERACTION_RANGE,
                                EntityAttributeModifier.Operation.ADD_VALUE
                        ),
                        AttributeModifierSlot.MAINHAND,
                        AttributeModifiersComponent.Display.getDefault()
                );

                if (item == FERRUM_SWORD || item == FERRUM_AXE) {
                    component = withAttributeModifier(
                            component,
                            EntityAttributes.ENTITY_INTERACTION_RANGE,
                            new EntityAttributeModifier(
                                    MercuriumMod.id("ferrum_weapon_entity_interaction_range." + Registries.ITEM.getId(item).getPath()),
                                    FERRUM_WEAPON_ENTITY_INTERACTION_RANGE,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            ),
                            AttributeModifierSlot.MAINHAND,
                            AttributeModifiersComponent.Display.getDefault()
                    );
                }

                builder.add(Objects.requireNonNull(DataComponentTypes.ATTRIBUTE_MODIFIERS), component);
            });
        });
    }

    public static void registerBlockItem(String name, Block block, Item.Settings settings) {
        MercuriumMod.MOD.item(name, new BlockItem(block, settings.registryKey(MercuriumMod.MOD.itemKey(name))));
    }

    private static Item registerEnchantedGoldenFood(
            String name,
            EnchantedGoldenFoodRegistry.Definition definition
    ) {
        Item item = register(name, settings ->
                new Item(EnchantedGoldenFoodRegistry.apply(settings, definition)));
        EnchantedGoldenFoodRegistry.register(item, definition);
        return item;
    }

    private static FoodComponent food(int nutrition, float saturationModifier, boolean alwaysEat) {
        return new FoodComponent(nutrition, saturationModifier, alwaysEat);
    }

    private static FoodComponent foodWithSaturation(int nutrition, float saturation) {
        return foodWithSaturation(nutrition, saturation, false);
    }

    private static FoodComponent foodWithSaturation(int nutrition, float saturation, boolean alwaysEat) {
        return food(nutrition, saturation, alwaysEat);
    }

    private static ConsumableComponent appendEffects(ConsumableComponent consumable, StatusEffectInstance... statusEffects) {
        List<ConsumeEffect> effects = new ArrayList<>(consumable.onConsumeEffects());
        for (StatusEffectInstance effect : statusEffects) {
            effects.add(new ApplyEffectsConsumeEffect(effect, 1.0F));
        }
        return new ConsumableComponent(
                consumable.consumeSeconds(),
                consumable.useAction(),
                consumable.sound(),
                consumable.hasConsumeParticles(),
                List.copyOf(effects)
        );
    }

    private static AttributeModifiersComponent withHiddenFireAffinity(AttributeModifiersComponent component, Item item) {
        AttributeModifierSlot slot = netheriteArmorSlot(item);
        Identifier modifierId = MercuriumMod.id("fire_affinity." + slot.asString());
        return withAttributeModifier(
                component,
                ModEntityAttributes.FIRE_AFFINITY,
                new EntityAttributeModifier(modifierId, NETHERITE_ARMOR_FIRE_AFFINITY, EntityAttributeModifier.Operation.ADD_VALUE),
                slot,
                AttributeModifiersComponent.Display.getHidden()
        );
    }

    private static AttributeModifiersComponent withAttributeModifier(
            AttributeModifiersComponent component,
            RegistryEntry<EntityAttribute> attribute,
            EntityAttributeModifier modifier,
            AttributeModifierSlot slot,
            AttributeModifiersComponent.Display display
    ) {
        AttributeModifiersComponent.Builder builder = AttributeModifiersComponent.builder();
        for (AttributeModifiersComponent.Entry entry : component.modifiers()) {
            if (!entry.matches(attribute, modifier.id())) {
                builder.add(entry.attribute(), entry.modifier(), entry.slot(), entry.display());
            }
        }
        return builder.add(attribute, modifier, slot, display).build();
    }

    private static AttributeModifierSlot netheriteArmorSlot(Item item) {
        if (item == Items.NETHERITE_HELMET) {
            return AttributeModifierSlot.HEAD;
        } else if (item == Items.NETHERITE_CHESTPLATE) {
            return AttributeModifierSlot.CHEST;
        } else if (item == Items.NETHERITE_LEGGINGS) {
            return AttributeModifierSlot.LEGS;
        } else if (item == Items.NETHERITE_BOOTS) {
            return AttributeModifierSlot.FEET;
        }

        throw new IllegalArgumentException("Expected netherite armor item, got " + item);
    }

    private static AttributeModifierSlot ferrumArmorSlot(Item item) {
        if (item == FERRUM_HELMET) {
            return AttributeModifierSlot.HEAD;
        } else if (item == FERRUM_CHESTPLATE) {
            return AttributeModifierSlot.CHEST;
        } else if (item == FERRUM_LEGGINGS) {
            return AttributeModifierSlot.LEGS;
        } else if (item == FERRUM_BOOTS) {
            return AttributeModifierSlot.FEET;
        }

        throw new IllegalArgumentException("Expected ferrum armor item, got " + item);
    }

    private static AttributeModifierSlot roseGoldArmorSlot(Item item) {
        if (item == ROSE_GOLD_HELMET) {
            return AttributeModifierSlot.HEAD;
        } else if (item == ROSE_GOLD_CHESTPLATE) {
            return AttributeModifierSlot.CHEST;
        } else if (item == ROSE_GOLD_LEGGINGS) {
            return AttributeModifierSlot.LEGS;
        } else if (item == ROSE_GOLD_BOOTS) {
            return AttributeModifierSlot.FEET;
        }

        throw new IllegalArgumentException("Expected rose gold armor item, got " + item);
    }

    private static ProvidesTrimMaterialComponent providesTrimMaterial(RegistryKey<ArmorTrimMaterial> material) {
        return new ProvidesTrimMaterialComponent(new LazyRegistryEntryReference<>(material));
    }

    private static <T extends Item> T register(String name, Function<Item.Settings, T> factory) {
        return MercuriumMod.MOD.items().create(name, factory);
    }
}
