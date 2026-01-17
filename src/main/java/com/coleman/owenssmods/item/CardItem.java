package com.coleman.owenssmods.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * A magical card that can be used to cast a spell.
 * Cards do standard punch damage but can right-click to activate their effect.
 * Different card types have different effects.
 */
public class CardItem extends Item {

    public enum CardType {
        CLUBS,    // Wither enemies in area
        DIAMONDS, // Swiftness to self
        SPADES,   // Poison enemies in area
        HEARTS    // Heal self
    }

    private final CardType cardType;

    public CardItem(Properties properties, CardType cardType) {
        super(properties);
        this.cardType = cardType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            switch (cardType) {
                case CLUBS -> applyAreaEffect(level, player, MobEffects.WITHER, 100, 1); // 5s Wither II
                case DIAMONDS -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 1)); // 10s Speed II
                case SPADES -> applyAreaEffect(level, player, MobEffects.POISON, 100, 1); // 5s Poison II
                case HEARTS -> {
                    player.heal(6.0f); // Instant heal 3 hearts
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1)); // 5s Regen II
                }
            }
        }

        // 2 second cooldown for cards
        player.getCooldowns().addCooldown(this, 40);

        return InteractionResultHolder.success(stack);
    }

    /**
     * Apply an effect to all enemies within 5 blocks of the player
     */
    private void applyAreaEffect(Level level, Player player, net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect> effect, int duration, int amplifier) {
        double range = 5.0;
        AABB area = player.getBoundingBox().inflate(range);

        List<LivingEntity> entities = level.getEntitiesOfClass(LivingEntity.class, area,
            entity -> entity != player && entity.isAlive());

        for (LivingEntity entity : entities) {
            entity.addEffect(new MobEffectInstance(effect, duration, amplifier));
        }
    }
}
