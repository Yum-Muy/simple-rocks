package com.yummuy.worldgen;

import com.yummuy.SimpleRocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;


public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> PATCH_ROCK_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleRocks.MOD_ID, "patch_rock_placed")
            );

    public static final ResourceKey<PlacedFeature> PATCH_ROCK_WATER_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleRocks.MOD_ID, "patch_rock_water_placed")
            );

    public static void configure(BootstrapContext<PlacedFeature> context){
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        BlockPredicate ONLY_IN_WATER_PREDICATE = BlockPredicate.anyOf(BlockPredicate.matchesBlocks(Blocks.WATER));

        List<PlacementModifier> rockPatchPlacedModifiers = List.of(
                BiomeFilter.biome(),
                NoiseBasedCountPlacement.of(80, 80.0, 0.0),
                InSquarePlacement.spread(), //makes spread more randomly
                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                CountPlacement.of(4),
                RandomOffsetPlacement.ofTriangle(7, 3),
                BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE),
                RarityFilter.onAverageOnceEvery(8)
        );

        List<PlacementModifier> rockPatchPlacedWaterModifiers = List.of(
                BiomeFilter.biome(),
                NoiseBasedCountPlacement.of(80, 80.0, 0.0),
                CountPlacement.of(4),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                RandomOffsetPlacement.ofTriangle(7, 3),
                BlockPredicateFilter.forPredicate(ONLY_IN_WATER_PREDICATE),
                RarityFilter.onAverageOnceEvery(2)
        );

        context.register(
                PATCH_ROCK_PLACED_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_ROCK_CONFIGURED_KEY),
                        rockPatchPlacedModifiers
                )
        );
        context.register(
                PATCH_ROCK_WATER_PLACED_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(ModConfiguredFeatures.PATCH_ROCK_WATER_CONFIGURED_KEY),
                        rockPatchPlacedWaterModifiers
                )
        );

    }
}
