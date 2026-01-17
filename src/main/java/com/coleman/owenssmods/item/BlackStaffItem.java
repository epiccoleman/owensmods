package com.coleman.owenssmods.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;

/**
 * A magical staff that functions as both a weapon and a buff tool.
 * - Melee: Deals 10 damage when swung (like a sword)
 * - Right-click: Applies Strength II (10s) and Glowing (10s) to the player
 */
public class BlackStaffItem extends SwordItem {

    public BlackStaffItem(Properties properties) {
        // In 1.21.1, SwordItem takes (Tier, Properties)
        // Attack damage/speed are configured via properties.attributes()
        super(Tiers.NETHERITE, properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Only apply effects on the server side to prevent desync
        if (!level.isClientSide()) {
            // Strength II for 10 seconds (200 ticks)
            // Amplifier 1 = Strength II (amplifiers are 0-indexed)
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 1));

            // Glowing for 10 seconds (200 ticks)
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0));
        }

        // Add a cooldown to prevent spamming (1 second = 20 ticks)
        player.getCooldowns().addCooldown(this, 20);

        return InteractionResultHolder.success(stack);
    }
}
