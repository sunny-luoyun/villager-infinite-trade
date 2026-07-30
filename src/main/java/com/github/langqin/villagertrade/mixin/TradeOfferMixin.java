package com.github.langqin.villagertrade.mixin;

import net.minecraft.village.TradeOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TradeOffer.class)
public class TradeOfferMixin {

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void onUse(CallbackInfo ci) {
        ci.cancel();
    }
}
