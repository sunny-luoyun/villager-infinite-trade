package com.github.langqin.villagertrade.mixin;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.village.Merchant;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Merchant.class)
public interface MerchantMixin {
    @Shadow
    TradeOfferList getOffers();

    @Inject(method = "sendOffers", at = @At("HEAD"))
    default void onSendOffers(PlayerEntity player, Text title, int level, CallbackInfo ci) {
        this.getOffers().forEach(TradeOffer::resetUses);
    }
}
