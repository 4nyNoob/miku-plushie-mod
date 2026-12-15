package com.any.miku_plushie.impl.common.worldgen;

import com.any.miku_plushie.Constants;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.placement.*;

public class ModPlacedFeatures {

  public static final ResourceKey<PlacedFeature> LEEK_PLACED_KEY = registerKey("leek_placed");

  public static void bootstrap(BootstrapContext<PlacedFeature> context) {
    var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

    register(
      context,
      LEEK_PLACED_KEY,
        configuredFeatures.getOrThrow(ModConfiguredFeatures.LEEK_KEY),
        List.of(
          RarityFilter.onAverageOnceEvery(64),
          InSquarePlacement.spread(),
          PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
          BiomeFilter.biome(),
          CountPlacement.of(24),
          RandomOffsetPlacement.ofTriangle(5,3),
          BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
        )
    );
    

  }

  public static ResourceKey<PlacedFeature> registerKey(String name) {
    return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
  }

  private static void register(
      BootstrapContext<PlacedFeature> context,
      ResourceKey<PlacedFeature> key,
      Holder<ConfiguredFeature<?, ?>> configuration,
      List<PlacementModifier> modifiers
  ) {
    context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
  }

  private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
      BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
      Holder<ConfiguredFeature<?, ?>> configuration,
      PlacementModifier... modifiers
  ) {
    register(context, key, configuration, List.of(modifiers));
  }
}
