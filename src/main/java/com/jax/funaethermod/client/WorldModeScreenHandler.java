
package com.jax.funaethermod.client;

import com.jax.funaethermod.FunAetherMod;
import com.jax.funaethermod.world.WorldModeSelection;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.Component;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = FunAetherMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class WorldModeScreenHandler {

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {

        if (!(event.getScreen() instanceof CreateWorldScreen screen)) {
            return;
        }

        WorldModeSelection.prepareForWorldCreation();

        Button modeButton = Button.builder(
                getButtonText(),
                button -> {
                    WorldModeSelection.cycleMode();
                    button.setMessage(getButtonText());
                }
        ).bounds(
        screen.width / 2 + 5,
        screen.height / 2 + 75,
        190,
        20
        ).build();

        event.addListener(modeButton);
    }

    private static Component getButtonText() {
        return Component.literal(
                "Fun Aether Mode: "
                        + WorldModeSelection.getSelectedMode().name()
        );
    }
}
