package com.any.miku_plushie.impl.common.registry;

import com.any.miku_plushie.Constants;
import com.any.miku_plushie.MikuPlushieFabric;
import com.any.miku_plushie.impl.common.registry.ModItems;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.TradeSet;

public class ModVillagerTradesFabric {

  public static void initialize() {

    MikuPlushieFabric.LOGGER.info("Registering " + Constants.MOD_ID + " Villager Trades");
    // TODO RE-ADD VILLAGER TRADES
//    TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 1, factories -> {
//      //BUY LEEK SEEDS
//      factories.add((entity, random) -> new MerchantOffer(
//          new ItemCost(Items.EMERALD, 1),
//          new ItemStack(ModItems.LEEK_SEEDS, 3), 6, 2, 0.02f
//      ));
//      //SELL LEEK
//      factories.add((entity, random) -> new MerchantOffer(
//          new ItemCost(ModItems.LEEK, 16),
//          new ItemStack(Items.EMERALD, 1), 6, 2, 0.02f
//      ));
//    });
//
//    TradeOfferHelper.registerWanderingTraderOffers(1, factories -> {
//      //RANDOM PLUSH TRADE
//      factories.add((entity, random) -> new MerchantOffer(
//          new ItemCost(Items.EMERALD, 1),
//          new ItemStack(ModItems.PLUSH_ITEMS.get(random.nextInt(ModItems.PLUSH_ITEMS.size())), 1),
//          6, 2, 0.02f
//      ));
//    });

  }
}
