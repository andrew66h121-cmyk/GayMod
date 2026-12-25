package com.gaymod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * NPC masculino básico con interacciones y sistema de gym.
 */
public class MaleNpcEntity extends Mob implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int gymLevel = 0;
    private float cockSize = 1.0f;
    private boolean isHorny = false;

    public MaleNpcEntity(EntityType<? extends Mob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide) {
            if (player.isShiftKeyDown()) {
                gymLevel++;
                cockSize = Math.min(3.0f, 1.0f + gymLevel * 0.1f);
                player.displayClientMessage(net.minecraft.network.chat.Component.literal("Gym level: " + gymLevel + " | Cock size: " + cockSize), true);
            } else {
                isHorny = !isHorny;
                player.displayClientMessage(net.minecraft.network.chat.Component.literal(isHorny ? "Empieza la acción..." : "Para"), true);
            }
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    public int getGymLevel() { return gymLevel; }
    public float getCockSize() { return cockSize; }
    public boolean isHorny() { return isHorny; }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
