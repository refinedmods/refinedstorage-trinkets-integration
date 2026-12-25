package com.refinedmods.refinedstorage.trinkets.fabric;

import com.refinedmods.refinedstorage.common.api.RefinedStorageApi;
import com.refinedmods.refinedstorage.fabric.api.RefinedStoragePlugin;

import static com.refinedmods.refinedstorage.trinkets.common.Common.init;

public class TrinketsRefinedStoragePlugin implements RefinedStoragePlugin {
    @Override
    public void onApiAvailable(final RefinedStorageApi api) {
        init(api);
    }
}
