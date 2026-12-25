package com.gaymod.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import com.gaymod.entity.DatingNpcEntity;

/**
 * Items de juguetes / sexo que afectan la relación según el NPC.
 */
public class SexToyItem extends Item {
    private final String toyType;

    public SexToyItem(Properties properties, String toyType) {
        super(properties);
        this.toyType = toyType;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (target instanceof DatingNpcEntity npc && !player.level().isClientSide) {
            switch (toyType) {
                case "plug" -> {
                    npc.increaseAffection(8);
                    npc.increaseTrust(5);
                    player.displayClientMessage(net.minecraft.network.chat.Component.literal(npc.getNpcName() + " reacciona al plug..."), true);
                }
                case "dildo" -> {
                    npc.increaseAffection(10);
                    player.displayClientMessage(net.minecraft.network.chat.Component.literal("Usas el dildo con " + npc.getNpcName()), true);
                }
                case "condom" -> {
                    npc.increaseTrust(12);
                    player.displayClientMessage(net.minecraft.network.chat.Component.literal(npc.getNpcName() + " se siente más seguro."), true);
                }
                case "masturbator" -> {
                    npc.increaseAffection(6);
                    player.displayClientMessage(net.minecraft.network.chat.Component.literal("Se divierten con el masturbador."), true);
                }
                default -> npc.increaseAffection(4);
            }
            stack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
