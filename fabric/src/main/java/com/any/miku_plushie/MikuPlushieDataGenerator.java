package com.any.miku_plushie;

import com.any.miku_plushie.impl.common.datagen.ModLootTableProvider;
import com.any.miku_plushie.impl.common.datagen.ModModelProvider;
import com.any.miku_plushie.impl.common.datagen.ModRecipeProvider;
import com.any.miku_plushie.impl.common.datagen.ModWorldGenerator;
import com.any.miku_plushie.impl.common.worldgen.ModConfiguredFeatures;
import com.any.miku_plushie.impl.common.worldgen.ModPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class MikuPlushieDataGenerator implements DataGeneratorEntrypoint {

  @Override
  public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
    FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
    pack.addProvider(ModModelProvider::new);
    pack.addProvider(ModLootTableProvider::new);
    pack.addProvider(ModRecipeProvider::new);
//    pack.addProvider(ModItemTagProvider::new);
//    pack.addProvider(ModEntityTagProvider::new);
    pack.addProvider(ModWorldGenerator::new);
//    pack.addProvider(ModAdvancements::new);
  }

  @Override
  public void buildRegistry(RegistrySetBuilder registryBuilder) {
    registryBuilder.add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
    registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap);
  }
}
