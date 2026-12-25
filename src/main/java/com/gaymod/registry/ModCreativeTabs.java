package com.gaymod.registry;

import com.gaymod.GayMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GayMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GAYMOD_TAB =
            CREATIVE_TABS.register("gaymod_tab", () -> CreativeModeTab.builder()
                    .title(Component.literal("GayMod"))
                    .icon(() -> new ItemStack(ModItems.DILDO.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.CONDOM.get());
                        output.accept(ModItems.DILDO.get());
                        output.accept(ModItems.PLUG.get());
                        output.accept(ModItems.MASTURBATOR.get());
                        output.accept(ModItems.LUBE.get());
                        output.accept(ModItems.MALE_NPC_SPAWN_EGG.get());
                    })
                    .build());
}
