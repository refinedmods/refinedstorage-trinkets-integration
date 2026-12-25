package com.refinedmods.refinedstorage.trinkets.common;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;
import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReferenceProvider;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

class TrinketsPlayerSlotReferenceProvider implements PlayerSlotReferenceProvider {
    @Override
    public List<PlayerSlotReference> find(final Player player, final Set<Item> validItems) {
        final TrinketAttachment attachment = TrinketsApi.getAttachment(player);
        if (attachment == null) {
            return Collections.emptyList();
        }
        return attachment.equipped(stack -> validItems.contains(stack.getItem()), false)
            .stream()
            .filter(slotAccess -> !slotAccess.cosmetic())
            .map(slotAccess -> (PlayerSlotReference) new TrinketsPlayerSlotReference(
                slotAccess.slotType().getId(),
                slotAccess.index()
            ))
            .toList();
    }
}
