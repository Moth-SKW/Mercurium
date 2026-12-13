package moth.mercurium;

import moth.butterflyapi.ButterflyApi;
import moth.butterflyapi.mod.ModContext;
import moth.mercurium.block.ModBlocks;
import moth.mercurium.entity.attribute.ModEntityAttributes;
import moth.mercurium.interaction.FerrumArmorReachLogic;
import moth.mercurium.item.ModItemGroups;
import moth.mercurium.item.ModItems;
import moth.mercurium.loot.ModLootTableModifiers;
import moth.mercurium.worldgen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

public class MercuriumMod implements ModInitializer {
    public static final String MOD_ID = "mercurium";
    public static final String MOD_NAME = "Mercurium";
    public static final ModContext MOD = ButterflyApi.mod(MOD_ID, MOD_NAME);
    public static final Logger LOGGER = MOD.logger();

    @Override
    public void onInitialize() {
        registerContent();
        registerGameplaySystems();
        LOGGER.info("{} initialized", MOD_NAME);
    }

    private static void registerContent() {
        ModEntityAttributes.init();
        ModItems.init();
        ModBlocks.init();
        ModItemGroups.init();
    }

    private static void registerGameplaySystems() {
        ModLootTableModifiers.init();
        ModWorldGeneration.init();
        FerrumArmorReachLogic.init();
    }

    public static Identifier id(String path) {
        return MOD.id(path);
    }
}
