package net.magister.bookofdragons.compat;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;

public final class Trades {
    private Trades() {
    }

    public static MerchantOffer offer(ItemStack price, ItemStack result, int maxUses, int xp, float priceMultiplier) {
        return new MerchantOffer(new net.minecraft.world.item.trading.ItemCost(price.getItem(), price.getCount()), result, maxUses, xp, priceMultiplier);
    }

    public static MerchantOffer offer(ItemStack price, ItemStack price2, ItemStack result, int maxUses, int xp, float priceMultiplier) {
        java.util.Optional<net.minecraft.world.item.trading.ItemCost> second = price2.isEmpty() ? java.util.Optional.empty() : java.util.Optional.of(new net.minecraft.world.item.trading.ItemCost(price2.getItem(), price2.getCount()));
        return new MerchantOffer(new net.minecraft.world.item.trading.ItemCost(price.getItem(), price.getCount()), second, result, maxUses, xp, priceMultiplier);
    }
}