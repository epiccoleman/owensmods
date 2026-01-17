package com.coleman.owenssmods.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

import java.util.List;

/**
 * A magical staff that works as both a melee weapon and a spellcasting tool.
 * Each staff type has different damage and spell effects.
 */
public class StaffItem extends SwordItem {

    public enum StaffType {
        CLUBS,    // 11 damage, Wither enemies in area
        DIAMONDS, // 8 damage, Swiftness to self
        SPADES,   // 7 damage, Poison enemies in area
        HEARTS    // 6 damage, Heal self
    }

    private final StaffType staffType;

    public StaffItem(Tier tier, Properties properties, StaffType staffType) {
        super(tier, properties);
        this.staffType = staffType;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            switch (staffType) {
                case CLUBS -> applyAreaEffect(level, player, MobEffects.WITHER, 200, 1); // 10s Wither II
                case DIAMONDS -> player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 1)); // 10s Speed II
                case SPADES -> applyAreaEffect(level, player, MobEffects.POISON, 200, 1); // 10s Poison II
                case HEARTS -> {
                    player.heal(8.0f); // Instant heal 4 hearts
                    player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1)); // 10s Regen II
                }
            }
        }

        // 1 second cooldown for staffs
        player.getCooldowns().addCooldown(this, 20);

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

    /**
     * Get the base attack damage for each staff type.
     * This is the value added to the base 1 damage.
     */
    public static int getAttackDamageForType(StaffType type) {
        return switch (type) {
            case CLUBS -> 10;    // 10 + 1 = 11 damage
            case DIAMONDS -> 7;  // 7 + 1 = 8 damage
            case SPADES -> 6;    // 6 + 1 = 7 damage
            case HEARTS -> 5;    // 5 + 1 = 6 damage
        };
    }
}
