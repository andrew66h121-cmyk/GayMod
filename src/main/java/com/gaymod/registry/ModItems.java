package com.gaymod.registry;

import com.gaymod.GayMod;
import com.gaymod.item.SexToyItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ITEM, GayMod.MOD_ID);

    public static final DeferredHolder<Item, SexToyItem> CONDOM =
            ITEMS.register("condom", () -> new SexToyItem(new Item.Properties(), "condom"));

    public static final DeferredHolder<Item, SexToyItem> DILDO =
            ITEMS.register("dildo", () -> new SexToyItem(new Item.Properties(), "dildo"));

    public static final DeferredHolder<Item, SexToyItem> PLUG =
            ITEMS.register("plug", () -> new SexToyItem(new Item.Properties(), "plug"));

    public static final DeferredHolder<Item, SexToyItem> MASTURBATOR =
            ITEMS.register("masturbator", () -> new SexToyItem(new Item.Properties(), "masturbator"));

    public static final DeferredHolder<Item, SexToyItem> LUBE =
            ITEMS.register("lube", () -> new SexToyItem(new Item.Properties(), "lube"));

    public static final DeferredHolder<Item, SpawnEggItem> MALE_NPC_SPAWN_EGG =
            ITEMS.register("male_npc_spawn_egg", () -> new SpawnEggItem(
                    ModEntities.MALE_NPC.get(),
                    0x3D5A80,
                    0x98C1D9,
                    new Item.Properties()
            ));
}
