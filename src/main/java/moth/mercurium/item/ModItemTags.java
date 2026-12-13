package moth.mercurium.item;

import moth.mercurium.MercuriumMod;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public final class ModItemTags {
    public static final TagKey<Item> ENCHANTED_GOLDEN_FOODS = of("enchanted_golden_foods");
    public static final TagKey<Item> PIGLIN_BARTER_ITEMS = of("piglin_barter_items");

    private ModItemTags() {
    }

    private static TagKey<Item> of(String id) {
        return TagKey.of(RegistryKeys.ITEM, MercuriumMod.id(id));
    }
}
