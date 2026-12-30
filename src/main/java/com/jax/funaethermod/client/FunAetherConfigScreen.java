
package com.jax.funaethermod.client;

import com.jax.funaethermod.config.FunAetherConfig;
import com.jax.funaethermod.client.FunAetherIndividualChancesScreen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class FunAetherConfigScreen extends Screen {

    private final Screen parent;

    // Draft settings. Changes aren't applied until Save is clicked.
    private boolean draftSpawning;
    private boolean draftTxtCreation;

    private int draftFirstSpawnDay;
    private int draftMinInterval;
    private int draftMaxInterval;
    private int draftMinDistance;
    private int draftMaxDistance;

    private double draftArgChance;
    private double draftAggressiveChance;

    // Buttons whose labels change when settings are adjusted.
    private Button spawningButton;
    private Button txtCreationButton;
    private Button firstDayButton;
    private Button minIntervalButton;
    private Button maxIntervalButton;
    private Button argChanceButton;
    private Button aggressiveChanceButton;
    private Button individualChancesButton;
    private Button minDistanceButton;
    private Button maxDistanceButton;

    public FunAetherConfigScreen(Screen parent) {
        super(Component.literal("Fun Aether Configuration"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;

        // Load the current settings into temporary values.
        draftSpawning =
                FunAetherConfig.ENTITY_SPAWNING_ENABLED.get();

        draftTxtCreation =
                FunAetherConfig.TXT_FILE_CREATION_ENABLED.get();

        draftFirstSpawnDay =
                FunAetherConfig.FIRST_SPAWN_DAY.get();

        draftMinInterval =
                FunAetherConfig.MIN_SPAWN_INTERVAL.get();

        draftMaxInterval =
                FunAetherConfig.MAX_SPAWN_INTERVAL.get();

        draftArgChance =
                FunAetherConfig.ARG_SPAWN_CHANCE.get();

        draftAggressiveChance =
                FunAetherConfig.AGGRESSIVE_SPAWN_CHANCE.get();

        draftMinDistance =
                FunAetherConfig.MIN_SPAWN_DISTANCE.get();

        draftMaxDistance =
                FunAetherConfig.MAX_SPAWN_DISTANCE.get();

        /*
         * ROW 1: ENTITY SPAWNING
         */
        spawningButton = Button.builder(
                Component.empty(),
                button -> {
                    draftSpawning = !draftSpawning;
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 78, 180, 20).build();

        addRenderableWidget(spawningButton);

        /*
         * ROW 2: FIRST SPAWN DAY
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftFirstSpawnDay =
                            Math.max(1, draftFirstSpawnDay - 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 106, 30, 20).build());

        firstDayButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 106, 105, 20).build();

        addRenderableWidget(firstDayButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftFirstSpawnDay =
                            Math.min(1000000, draftFirstSpawnDay + 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 106, 30, 20).build());

        /*
         * ROW 3: MINIMUM SPAWN INTERVAL
         * Displayed in minutes; stored in ticks.
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftMinInterval =
                            Math.max(20, draftMinInterval - 1200);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 134, 30, 20).build());

        minIntervalButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 134, 105, 20).build();

        addRenderableWidget(minIntervalButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftMinInterval =
                            Math.min(720000, draftMinInterval + 1200);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 134, 30, 20).build());

        /*
         * ROW 4: MAXIMUM SPAWN INTERVAL
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftMaxInterval =
                            Math.max(20, draftMaxInterval - 1200);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 162, 30, 20).build());

        maxIntervalButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 162, 105, 20).build();

        addRenderableWidget(maxIntervalButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftMaxInterval =
                            Math.min(720000, draftMaxInterval + 1200);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 162, 30, 20).build());

        /*
         * ROW 5: ARG MODE SPAWN CHANCE
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftArgChance =
                            Math.max(0.0, draftArgChance - 0.05);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 190, 30, 20).build());

        argChanceButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 190, 105, 20).build();

        addRenderableWidget(argChanceButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftArgChance =
                            Math.min(1.0, draftArgChance + 0.05);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 190, 30, 20).build());

        /*
         * ROW 6: AGGRESSIVE MODE SPAWN CHANCE
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftAggressiveChance =
                            Math.max(0.0, draftAggressiveChance - 0.05);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 218, 30, 20).build());

        aggressiveChanceButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 218, 105, 20).build();

        addRenderableWidget(aggressiveChanceButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftAggressiveChance =
                            Math.min(1.0, draftAggressiveChance + 0.05);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 218, 30, 20).build());

        /*
 * INDIVIDUAL ENTITY CHANCES BUTTON
 */
individualChancesButton = Button.builder(
        Component.literal("Individual Entity Chances"),
        button -> this.minecraft.setScreen(
                new FunAetherIndividualChancesScreen(this)
        )
).bounds(centerX + 20, 330, 180, 20).build();

addRenderableWidget(individualChancesButton);

        /*
         * ROW 7: MINIMUM SPAWN DISTANCE
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftMinDistance =
                            Math.max(1, draftMinDistance - 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 246, 30, 20).build());

        minDistanceButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 246, 105, 20).build();

        addRenderableWidget(minDistanceButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftMinDistance =
                            Math.min(256, draftMinDistance + 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 246, 30, 20).build());

        /*
         * ROW 8: MAXIMUM SPAWN DISTANCE
         */
        addRenderableWidget(Button.builder(
                Component.literal("-"),
                button -> {
                    draftMaxDistance =
                            Math.max(1, draftMaxDistance - 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 274, 30, 20).build());

        maxDistanceButton = Button.builder(
                Component.empty(),
                button -> {}
        ).bounds(centerX + 52, 274, 105, 20).build();

        addRenderableWidget(maxDistanceButton);

        addRenderableWidget(Button.builder(
                Component.literal("+"),
                button -> {
                    draftMaxDistance =
                            Math.min(256, draftMaxDistance + 1);
                    updateButtonLabels();
                }
        ).bounds(centerX + 159, 274, 30, 20).build());

        /*
         * ROW 9: TEXT FILE CREATION
         */
        txtCreationButton = Button.builder(
                Component.empty(),
                button -> {
                    draftTxtCreation = !draftTxtCreation;
                    updateButtonLabels();
                }
        ).bounds(centerX + 20, 302, 180, 20).build();

        addRenderableWidget(txtCreationButton);

        /*
         * SAVE BUTTON
         */
        addRenderableWidget(Button.builder(
                Component.literal("Save"),
                button -> saveSettings()
        ).bounds(centerX - 100, this.height - 35, 95, 20).build());

        /*
         * DONE BUTTON
         */
        addRenderableWidget(Button.builder(
                Component.literal("Done"),
                button -> this.minecraft.setScreen(parent)
        ).bounds(centerX + 5, this.height - 35, 95, 20).build());

        updateButtonLabels();
    }

    /*
     * =========================================================
     * UPDATE BUTTON LABELS
     * =========================================================
     */

    private void updateButtonLabels() {
        if (spawningButton == null) {
            return;
        }

        spawningButton.setMessage(Component.literal(
                "Entity Spawning: " + (draftSpawning ? "ON" : "OFF")
        ));

        txtCreationButton.setMessage(Component.literal(
                "Text File Creation: " + (draftTxtCreation ? "ON" : "OFF")
        ));

        firstDayButton.setMessage(Component.literal(
                "Day " + draftFirstSpawnDay
        ));

        minIntervalButton.setMessage(Component.literal(
                formatMinutes(draftMinInterval)
        ));

        maxIntervalButton.setMessage(Component.literal(
                formatMinutes(draftMaxInterval)
        ));

        argChanceButton.setMessage(Component.literal(
                String.format("ARG: %.0f%%", draftArgChance * 100)
        ));

        aggressiveChanceButton.setMessage(Component.literal(
                String.format(
                        "Aggressive: %.0f%%",
                        draftAggressiveChance * 100
                )
        ));

        minDistanceButton.setMessage(Component.literal(
                draftMinDistance + " blocks"
        ));

        maxDistanceButton.setMessage(Component.literal(
                draftMaxDistance + " blocks"
        ));
    }

    private String formatMinutes(int ticks) {
        double minutes = ticks / 1200.0;
        return String.format("%.1f min", minutes);
    }

    /*
     * =========================================================
     * SAVE SETTINGS
     * =========================================================
     */

    private void saveSettings() {
        // Keep the interval range valid.
        if (draftMaxInterval < draftMinInterval) {
            draftMaxInterval = draftMinInterval;
        }

        // Keep the distance range valid.
        if (draftMaxDistance < draftMinDistance) {
            draftMaxDistance = draftMinDistance;
        }

        FunAetherConfig.ENTITY_SPAWNING_ENABLED.set(draftSpawning);
        FunAetherConfig.TXT_FILE_CREATION_ENABLED.set(draftTxtCreation);

        FunAetherConfig.FIRST_SPAWN_DAY.set(draftFirstSpawnDay);
        FunAetherConfig.MIN_SPAWN_INTERVAL.set(draftMinInterval);
        FunAetherConfig.MAX_SPAWN_INTERVAL.set(draftMaxInterval);
        FunAetherConfig.MIN_SPAWN_DISTANCE.set(draftMinDistance);
        FunAetherConfig.MAX_SPAWN_DISTANCE.set(draftMaxDistance);

        FunAetherConfig.ARG_SPAWN_CHANCE.set(draftArgChance);
        FunAetherConfig.AGGRESSIVE_SPAWN_CHANCE.set(
                draftAggressiveChance
        );

        FunAetherConfig.SPEC.save();

        this.minecraft.setScreen(parent);
    }

    /*
     * =========================================================
     * RENDER SCREEN
     * =========================================================
     */

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        this.renderBackground(graphics);

        graphics.drawCenteredString(
                this.font,
                this.title,
                this.width / 2,
                25,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "Entity Spawning",
                this.width / 2 - 220,
                84,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "First Spawn Day",
                this.width / 2 - 220,
                112,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "Minimum Interval",
                this.width / 2 - 220,
                140,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "Maximum Interval",
                this.width / 2 - 220,
                168,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "ARG Mode Chance",
                this.width / 2 - 220,
                196,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "Aggressive Mode Chance",
                this.width / 2 - 220,
                224,
                0xFFFFFF
        );

        graphics.drawString(
        this.font,
        "Spawn Chances",
        this.width / 2 - 220,
        336,
        0xFFFFFF
);

        graphics.drawString(
                this.font,
                "Minimum Distance",
                this.width / 2 - 220,
                252,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "Maximum Distance",
                this.width / 2 - 220,
                280,
                0xFFFFFF
        );

        graphics.drawString(
                this.font,
                "File Creation",
                this.width / 2 - 220,
                308,
                0xFFFFFF
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
