package moth.mercurium.item;

import moth.mercurium.MercuriumMod;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;

import java.util.Map;

public final class ModEquipmentMaterials {
    private static final TagKey<Item> FERRUM_REPAIR_MATERIALS = TagKey.of(
            RegistryKeys.ITEM,
            MercuriumMod.id("ferrum_repair_materials")
    );
    private static final TagKey<Item> ROSE_GOLD_REPAIR_MATERIALS = TagKey.of(
            RegistryKeys.ITEM,
            MercuriumMod.id("rose_gold_repair_materials")
    );
    private static final RegistryKey<EquipmentAsset> FERRUM_EQUIPMENT_ASSET = RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY,
            MercuriumMod.id("ferrum")
    );
    private static final RegistryKey<EquipmentAsset> ROSE_GOLD_EQUIPMENT_ASSET = RegistryKey.of(
            EquipmentAssetKeys.REGISTRY_KEY,
            MercuriumMod.id("rose_gold")
    );

    public static final ToolMaterial FERRUM_TOOL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1561,
            8.0F,
            3.0F,
            10,
            FERRUM_REPAIR_MATERIALS
    );

    public static final ArmorMaterial FERRUM_ARMOR = new ArmorMaterial(
            33,
            Map.of(
                    EquipmentType.BOOTS, 3,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.CHESTPLATE, 8,
                    EquipmentType.HELMET, 3,
                    EquipmentType.BODY, 11
            ),
            10,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
            2.0F,
            0.0F,
            FERRUM_REPAIR_MATERIALS,
            FERRUM_EQUIPMENT_ASSET
    );

    public static final ToolMaterial ROSE_GOLD_TOOL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            1561,
            12.0F,
            2.0F,
            22,
            ROSE_GOLD_REPAIR_MATERIALS
    );

    public static final ArmorMaterial ROSE_GOLD_ARMOR = new ArmorMaterial(
            33,
            Map.of(
                    EquipmentType.BOOTS, 3,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.CHESTPLATE, 7,
                    EquipmentType.HELMET, 3,
                    EquipmentType.BODY, 10
            ),
            25,
            SoundEvents.ITEM_ARMOR_EQUIP_GOLD,
            1.5F,
            0.0F,
            ROSE_GOLD_REPAIR_MATERIALS,
            ROSE_GOLD_EQUIPMENT_ASSET
    );

    private ModEquipmentMaterials() {
    }
}
