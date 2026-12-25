package com.refinedmods.refinedstorage.trinkets.common;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketInventory;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

record TrinketsPlayerSlotReference(String slotId, int index) implements PlayerSlotReference {
    static final StreamCodec<RegistryFriendlyByteBuf, TrinketsPlayerSlotReference> STREAM_CODEC =
        StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, TrinketsPlayerSlotReference::slotId,
            ByteBufCodecs.INT, TrinketsPlayerSlotReference::index,
            TrinketsPlayerSlotReference::new
        );

    @Override
    public boolean isDisabled(final int playerSlotIndex) {
        return false;
    }

    @Override
    public ItemStack get(final Player player) {
        final TrinketInventory inventory = getInventory(player);
        if (inventory == null) {
            return ItemStack.EMPTY;
        }
        return inventory.getItem(index);
    }

    @Override
    public void set(final Player player, final ItemStack stack) {
        final TrinketInventory inventory = getInventory(player);
        if (inventory != null) {
            inventory.setItem(index, stack);
        }
    }

    @Nullable
    private TrinketInventory getInventory(final Player player) {
        final TrinketAttachment attachment = TrinketsApi.getAttachment(player);
        if (attachment == null) {
            return null;
        }
        final TrinketInventory inventory = attachment.getInventory(slotId);
        if (inventory == null || index < 0 || index >= inventory.getContainerSize()) {
            return null;
        }
        return inventory;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, ? extends PlayerSlotReference> getStreamCodec() {
        return STREAM_CODEC;
    }
}
