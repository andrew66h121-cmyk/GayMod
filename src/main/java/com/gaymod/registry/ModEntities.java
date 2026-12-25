package com.gaymod.registry;

import com.gaymod.GayMod;
import com.gaymod.entity.MaleNpcEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, GayMod.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<MaleNpcEntity>> MALE_NPC =
            ENTITIES.register("male_npc", () ->
                    EntityType.Builder.of(MaleNpcEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.95f)
                            .build("male_npc")
            );
}
