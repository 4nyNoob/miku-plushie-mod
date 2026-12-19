package com.any.miku_plushie.impl.common.datagen;

import com.any.miku_plushie.impl.common.registry.ModBlocks;
import com.any.miku_plushie.impl.common.registry.ModItems;
import java.util.List;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;

public class ModModelProvider extends FabricModelProvider {

  public ModModelProvider(FabricPackOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
    //REGISTER PLUSH BLOCK STATES AUTOMATICALLY
    List<Block> plushBlocks = ModBlocks.PLUSH_BLOCKS;
    for (Block plushBlock : plushBlocks) {
      blockStateModelGenerator.createNonTemplateHorizontalBlock(plushBlock);
    }

    ModBlockModels.registerLeekCrop(blockStateModelGenerator, ModBlocks.LEEK_CROP, CropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);
    ModBlockModels.registerWildCrop(blockStateModelGenerator, ModBlocks.WILD_LEEK_CROP, ModBlocks.LEEK_CROP);
  }

  @Override
  public void generateItemModels(ItemModelGenerators itemModelGenerator) {
    itemModelGenerator.generateFlatItem(ModItems.CANUDINHO, ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(ModItems.LEEK_SEEDS, ModelTemplates.FLAT_ITEM);
    itemModelGenerator.generateFlatItem(ModItems.VOCALOID_HEART, ModelTemplates.FLAT_HANDHELD_ITEM);
    itemModelGenerator.generateFlatItem(ModItems.LEEK, ModelTemplates.FLAT_HANDHELD_ITEM);
  }
}
