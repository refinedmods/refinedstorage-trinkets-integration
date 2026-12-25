package com.refinedmods.refinedstorage.trinkets.neoforge;

import com.refinedmods.refinedstorage.common.api.RefinedStorageApi;
import com.refinedmods.refinedstorage.trinkets.common.Common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import static com.refinedmods.refinedstorage.trinkets.common.Common.init;

@Mod(Common.MOD_ID)
public final class ModInitializer {
    public ModInitializer(final IEventBus eventBus) {
        eventBus.addListener(ModInitializer::onCommonSetup);
    }

    @SubscribeEvent
    public static void onCommonSetup(final FMLCommonSetupEvent e) {
        init(RefinedStorageApi.INSTANCE);
    }
}
