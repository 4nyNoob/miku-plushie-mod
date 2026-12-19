package com.any.miku_plushie.impl.common.datagen;

import com.any.miku_plushie.Constants;
import com.any.miku_plushie.impl.common.util.ModUtil;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Optional;

public class ModBlockModels {
  
  public static final ModelTemplate LEEK_MODEL = block("leek", TextureSlot.CROSS);
  
  // LEEK CROP
  public static void registerLeekCrop(BlockModelGenerators blockModelGenerator, Block block, Property<Integer> property, int... stages) {
    if (property.getPossibleValues().size() != stages.length){
      throw new IllegalArgumentException();
    } else {
      Int2ObjectMap<Identifier> models = new Int2ObjectOpenHashMap<>();
      blockModelGenerator.blockStateOutput.accept(
        MultiVariantGenerator.dispatch(block)
          .with(
            PropertyDispatch.initial(property)
              .generate(
                integer -> {
                  int stage = stages[integer];
                  return plainVariant(
                    models.computeIfAbsent(
                      stage, integer2 -> blockModelGenerator.createSuffixedVariant(block, "_stage" + integer2, LEEK_MODEL, TextureMapping::cross)
                    )
                  );
                }
              )
          )
      );
    }
  }
  
  // WILD CROPS
  public static void registerWildCrop(BlockModelGenerators blockModelGenerator, Block block, Block tamedBlock) {
    int maxAge = CropBlock.MAX_AGE;
    blockModelGenerator.blockStateOutput.accept(
      createSimpleBlock(block,
        plainVariant(Identifier.fromNamespaceAndPath(
          Constants.MOD_ID, "block/" + ModUtil.getBlockIdFromBlock(tamedBlock) + "_stage" + maxAge)
        )
      )
    );
  }
  
  private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
    return new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "block/" + parent)), Optional.empty(), requiredTextureKeys);
  }
  
  public static MultiVariantGenerator createSimpleBlock(Block block, MultiVariant variant) {
    return MultiVariantGenerator.dispatch(block, variant);
  }
  
  public static MultiVariant plainVariant(Identifier model) {
    return variant(plainModel(model));
  }
  
  public static MultiVariant variant(Variant variant) {
    return new MultiVariant(WeightedList.of(variant));
  }
  
  public static Variant plainModel(Identifier model){
    return new Variant(model);
  }
}
