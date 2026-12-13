package moth.mercurium.loot;

import moth.mercurium.block.ModBlocks;
import moth.mercurium.item.ModItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.random.Random;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class ModLootTableModifiers {
    private static final float ANCIENT_CITY_AURUM_INGOT_BONUS_CHANCE = 0.20F;
    private static final float DEFAULT_AURUM_NUGGET_CHANCE = 0.45F;
    private static final float ANCIENT_CITY_AURUM_NUGGET_CHANCE = DEFAULT_AURUM_NUGGET_CHANCE * 0.20F;
    private static final float ANCIENT_CITY_AURUM_INGOT_CHANCE = 0.084F;
    private static final float FISHING_AURUM_NUGGET_CHANCE = 0.005F;
    private static final float FISHING_AURUM_INGOT_CHANCE = 0.0005F;
    private static final float TREASURE_BASTION_AURUM_BLOCK_CHANCE = 0.05F;
    private static final Set<RegistryKey<LootTable>> NORMAL_BASTION_CHESTS = Set.of(
            LootTables.BASTION_OTHER_CHEST,
            LootTables.BASTION_BRIDGE_CHEST,
            LootTables.BASTION_HOGLIN_STABLE_CHEST
    );
    private static final Set<RegistryKey<LootTable>> AURUM_NUGGET_TABLES = Set.of(
            LootTables.NETHER_BRIDGE_CHEST,
            LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY,
            LootTables.TRAIL_RUINS_RARE_ARCHAEOLOGY
    );

    private ModLootTableModifiers() {
    }

    public static void init() {
        LootTableEvents.MODIFY_DROPS.register(ModLootTableModifiers::modifyDrops);
    }

    private static void modifyDrops(RegistryEntry<LootTable> entry, LootContext context, List<ItemStack> drops) {
        Optional<RegistryKey<LootTable>> key = entry.getKey();
        key.ifPresent(tableKey -> addStructureAurumLoot(tableKey, context, drops));
    }

    private static void addStructureAurumLoot(RegistryKey<LootTable> tableKey, LootContext context, List<ItemStack> drops) {
        Random random = context.getRandom();
        replaceEnchantedGoldenApples(drops);

        if (tableKey.equals(LootTables.ANCIENT_CITY_CHEST)) {
            addAncientCityAurumBonus(random, drops);
            addAurumNuggets(random, drops, ANCIENT_CITY_AURUM_NUGGET_CHANCE, 2, 6);
        } else if (NORMAL_BASTION_CHESTS.contains(tableKey)) {
            addAurumIngot(random, drops, ANCIENT_CITY_AURUM_INGOT_CHANCE);
            addAurumNuggets(random, drops, ANCIENT_CITY_AURUM_NUGGET_CHANCE, 2, 6);
        } else if (tableKey.equals(LootTables.BASTION_TREASURE_CHEST)) {
            addTreasureBastionAurum(random, drops);
        } else if (tableKey.equals(LootTables.FISHING_GAMEPLAY)) {
            addFishingAurum(context, random, drops);
        }

        if (AURUM_NUGGET_TABLES.contains(tableKey) && random.nextFloat() < aurumNuggetChance(tableKey)) {
            drops.add(new ItemStack(ModItems.AURUM_NUGGET, random.nextBetween(2, 6)));
        }
    }

    private static void replaceEnchantedGoldenApples(List<ItemStack> drops) {
        for (int index = 0; index < drops.size(); index++) {
            ItemStack drop = drops.get(index);
            if (drop.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
                drops.set(index, new ItemStack(ModItems.AURUM, drop.getCount()));
            }
        }
    }

    private static void addAncientCityAurumBonus(Random random, List<ItemStack> drops) {
        int ingotCount = drops.stream()
                .filter(drop -> drop.isOf(ModItems.AURUM))
                .mapToInt(ItemStack::getCount)
                .sum();
        for (int ingot = 0; ingot < ingotCount; ingot++) {
            addAurumIngot(random, drops, ANCIENT_CITY_AURUM_INGOT_BONUS_CHANCE);
        }
    }

    private static void addTreasureBastionAurum(Random random, List<ItemStack> drops) {
        drops.add(new ItemStack(
                random.nextFloat() < TREASURE_BASTION_AURUM_BLOCK_CHANCE ? ModBlocks.AURUM_BLOCK : ModItems.AURUM
        ));
        drops.add(new ItemStack(ModItems.AURUM_NUGGET, random.nextBetween(5, 12)));
    }

    private static void addFishingAurum(LootContext context, Random random, List<ItemStack> drops) {
        ItemStack fishingRod = context.get(LootContextParameters.TOOL);
        if (fishingRod == null || !hasLuckOfTheSea(context.getWorld(), fishingRod)) {
            return;
        }

        if (random.nextFloat() < FISHING_AURUM_NUGGET_CHANCE) {
            drops.add(new ItemStack(ModItems.AURUM_NUGGET));
        }
        if (random.nextFloat() < FISHING_AURUM_INGOT_CHANCE) {
            drops.add(new ItemStack(ModItems.AURUM));
        }
    }

    private static boolean hasLuckOfTheSea(ServerWorld world, ItemStack stack) {
        Registry<Enchantment> enchantments = world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
        return enchantments.getOptional(Enchantments.LUCK_OF_THE_SEA)
                .map(luckOfTheSea -> EnchantmentHelper.getLevel(luckOfTheSea, stack) > 0)
                .orElse(false);
    }

    private static void addAurumIngot(Random random, List<ItemStack> drops, float chance) {
        if (random.nextFloat() < chance) {
            drops.add(new ItemStack(ModItems.AURUM));
        }
    }

    private static void addAurumNuggets(Random random, List<ItemStack> drops, float chance, int minimum, int maximum) {
        if (random.nextFloat() < chance) {
            drops.add(new ItemStack(ModItems.AURUM_NUGGET, random.nextBetween(minimum, maximum)));
        }
    }

    private static float aurumNuggetChance(RegistryKey<LootTable> tableKey) {
        return tableKey.equals(LootTables.ANCIENT_CITY_CHEST)
                ? ANCIENT_CITY_AURUM_NUGGET_CHANCE
                : DEFAULT_AURUM_NUGGET_CHANCE;
    }
}
