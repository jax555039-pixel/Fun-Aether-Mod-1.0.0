
package com.jax.funaethermod.world;

import com.jax.funaethermod.FunAetherMod;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = FunAetherMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class WorldModeDataHandler {

    @SubscribeEvent
    public static void onLevelLoad(LevelEvent.Load event) {

        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        if (!level.dimension().equals(Level.OVERWORLD)) {
            return;
        }

        // Load existing world data or create it for this world.
        WorldModeData.get(level.getServer());

        // Don't let a selection leak into a later world.
        WorldModeSelection.clearPendingSelection();
    }
}
