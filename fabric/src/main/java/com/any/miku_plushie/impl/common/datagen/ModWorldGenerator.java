package com.any.miku_plushie.impl.common.datagen;

import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

public class ModWorldGenerator extends FabricDynamicRegistryProvider {

  public ModWorldGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void configure(HolderLookup.Provider wrapperLookup, Entries entries) {
    entries.addAll(wrapperLookup.lookupOrThrow(Registries.CONFIGURED_FEATURE));
    entries.addAll(wrapperLookup.lookupOrThrow(Registries.PLACED_FEATURE));
  }

  @Override
  public String getName() {
    return "World Gen";
  }
}
