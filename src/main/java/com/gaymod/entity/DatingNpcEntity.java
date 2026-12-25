package com.gaymod.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;

/**
 * Base para NPCs de citas con personalidad, fetiches y sistema de relación.
 */
public abstract class DatingNpcEntity extends Mob {
    protected String name;
    protected String role;
    protected String[] fetishes;
    protected int affection = 0;
    protected int trust = 0;
    protected boolean isDating = false;

    public DatingNpcEntity(EntityType<? extends Mob> type, Level level, String name, String role, String... fetishes) {
        super(type, level);
        this.name = name;
        this.role = role;
        this.fetishes = fetishes;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide) {
            player.displayClientMessage(Component.literal("§e" + name + " §7(" + role + ")"), false);
            player.displayClientMessage(Component.literal("Afinidad: " + affection + " | Confianza: " + trust), false);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    public void increaseAffection(int amount) {
        affection = Math.min(100, affection + amount);
    }

    public void increaseTrust(int amount) {
        trust = Math.min(100, trust + amount);
    }

    public String getNpcName() { return name; }
    public int getAffection() { return affection; }
    public boolean isDating() { return isDating; }
    public void setDating(boolean dating) { this.isDating = dating; }
}
