package com.gaymod;

import com.gaymod.command.ManScaleCommands;
import com.gaymod.registry.ModCreativeTabs;
import com.gaymod.registry.ModEntities;
import com.gaymod.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(GayMod.MOD_ID)
public class GayMod {
    public static final String MOD_ID = "gaymod";

    public GayMod(IEventBus modEventBus) {
        ModEntities.ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_TABS.register(modEventBus);

        // Solo registramos el listener de comandos, no la clase entera
        NeoForge.EVENT_BUS.addListener(this::onRegisterCommands);
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        ManScaleCommands.register(event.getDispatcher());
    }
}
