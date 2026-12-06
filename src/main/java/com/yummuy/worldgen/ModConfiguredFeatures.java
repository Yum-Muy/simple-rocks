package com.yummuy.worldgen;

import com.yummuy.SimpleRocks;
import com.yummuy.blocks.ModBlocks;
import com.yummuy.blocks.RockBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.NoiseProvider;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;

public class ModConfiguredFeatures {


    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_ROCK_CONFIGURED_KEY =
        ResourceKey.create(
            Registries.CONFIGURED_FEATURE,
            Identifier.fromNamespaceAndPath(SimpleRocks.MOD_ID, "patch_rock")
        );

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_ROCK_WATER_CONFIGURED_KEY =
        ResourceKey.create(
            Registries.CONFIGURED_FEATURE,
            Identifier.fromNamespaceAndPath(SimpleRocks.MOD_ID, "patch_rock_water")
        );

    public static void configure(BootstrapContext<ConfiguredFeature<?, ?>> context){

        context.register(
                PATCH_ROCK_CONFIGURED_KEY,
                new ConfiguredFeature<>(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(
                                new NoiseProvider(
                                        2345L,
                                        new NormalNoise.NoiseParameters(0, 1.0),
                                        0.020833334F,
                                        List.of(ModBlocks.ROCK.defaultBlockState())
                                )
                        )
                )
        );

        context.register(
                PATCH_ROCK_WATER_CONFIGURED_KEY,
                new ConfiguredFeature<>(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(
                                new NoiseProvider(
                                        2345L,
                                        new NormalNoise.NoiseParameters(0, 1.0),
                                        0.020833334F,
                                        List.of(((RockBlock)ModBlocks.ROCK).waterloggedBlockState()) //i wish there was a better way to do this
                                )
                        )
                )
        );


    }
}
