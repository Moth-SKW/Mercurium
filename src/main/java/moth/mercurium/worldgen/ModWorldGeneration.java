package moth.mercurium.worldgen;

import moth.mercurium.MercuriumMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

import java.util.Set;
import java.util.Objects;

public final class ModWorldGeneration {
    private static final float COLD_BIOME_TEMPERATURE_CEILING = 0.0F;
    private static final RegistryKey<PlacedFeature> FERRUM_ORE = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE,
            MercuriumMod.id("ferrum_ore")
    );
    private static final Set<RegistryKey<Biome>> VANILLA_SNOWY_OR_FROZEN_BIOMES = Set.of(
            BiomeKeys.SNOWY_PLAINS,
            BiomeKeys.ICE_SPIKES,
            BiomeKeys.SNOWY_TAIGA,
            BiomeKeys.SNOWY_SLOPES,
            BiomeKeys.FROZEN_PEAKS,
            BiomeKeys.FROZEN_RIVER,
            BiomeKeys.SNOWY_BEACH,
            BiomeKeys.DEEP_FROZEN_OCEAN
    );

    private ModWorldGeneration() {
    }

    public static void init() {
        BiomeModifications.addFeature(
                Objects.requireNonNull(BiomeSelectors.foundInOverworld().and(context ->
                        context.getBiome().getTemperature() <= COLD_BIOME_TEMPERATURE_CEILING
                                || VANILLA_SNOWY_OR_FROZEN_BIOMES.contains(context.getBiomeKey())
                )),
                GenerationStep.Feature.UNDERGROUND_ORES,
                Objects.requireNonNull(FERRUM_ORE)
        );
    }
}
