package com.refinedmods.refinedstorage.trinkets.common;

import com.refinedmods.refinedstorage.common.api.RefinedStorageApi;

import net.minecraft.resources.Identifier;

public final class Common {
    public static final String MOD_ID = "refinedstorage_trinkets_integration";

    private Common() {
    }

    public static void init(final RefinedStorageApi api) {
        api.getPlayerSlotReferenceFactories().register(
            Identifier.fromNamespaceAndPath(MOD_ID, "trinkets"),
            TrinketsPlayerSlotReference.STREAM_CODEC
        );
        api.addPlayerSlotReferenceProvider(new TrinketsPlayerSlotReferenceProvider());
    }
}
