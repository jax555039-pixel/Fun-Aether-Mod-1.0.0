
package com.jax.funaethermod.client;

import com.jax.funaethermod.config.FunAetherConfig;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class FunAetherIndividualChancesScreen extends Screen {

    private final Screen parent;

    private static final double STEP = 0.05;
    private static final double MAX_CHANCE = 0.85;

    private final List<ChanceEntry> chances = new ArrayList<>();

    private int scrollOffset = 0;

    public FunAetherIndividualChancesScreen(Screen parent) {
        super(Component.literal("Individual Entity Chances"));
        this.parent = parent;
    }

    private static class ChanceEntry {
        String name;
        double value;
        Button valueButton;

        ChanceEntry(String name, double value) {
            this.name = name;
            this.value = value;
        }
    }

    @Override
    protected void init() {
        chances.clear();

        addChance("Poorboy", FunAetherConfig.POORBOY_CHANCE.get());
        addChance("Real Observe", FunAetherConfig.REAL_OBSERVE_CHANCE.get());
        addChance("Fake", FunAetherConfig.FAKE_CHANCE.get());
        addChance("Fake Aggro", FunAetherConfig.FAKE_AGGRO_CHANCE.get());
        addChance("Trick", FunAetherConfig.TRICK_CHANCE.get());
        addChance("Gluttony", FunAetherConfig.GLUTTONY_CHANCE.get());
        addChance("Hollow", FunAetherConfig.HOLLOW_CHANCE.get());
        addChance("Real Stalk", FunAetherConfig.REAL_STALK_CHANCE.get());
        addChance("Spore", FunAetherConfig.SPORE_CHANCE.get());
        addChance("Corrupt", FunAetherConfig.CORRUPT_CHANCE.get());
        addChance("Anomaly 221", FunAetherConfig.ANOMALY_221_CHANCE.get());
        addChance("Entity 2020", FunAetherConfig.ENTITY2020_CHANCE.get());
        addChance("Entity 2020 Attack",
                FunAetherConfig.ENTITY2020_ATTACK_CHANCE.get());

        rebuildChanceWidgets();
    }

    private void addChance(String name, double value) {
        chances.add(new ChanceEntry(name, value));
    }

    private void rebuildChanceWidgets() {
        clearWidgets();

        int centerX = this.width / 2;
        int visibleRows = getVisibleRows();

        for (int i = 0; i < chances.size(); i++) {
            final ChanceEntry entry = chances.get(i);

            int row = i - scrollOffset;

            if (row < 0 || row >= visibleRows) {
                entry.valueButton = null;
                continue;
            }

            int y = 65 + row * 24;

            addRenderableWidget(Button.builder(
                    Component.literal("-"),
                    button -> {
                        entry.value = Math.max(0.0, entry.value - STEP);
                        updateValueLabel(entry);
                    }
            ).bounds(centerX + 15, y, 30, 20).build());

            entry.valueButton = Button.builder(
                    Component.empty(),
                    button -> {}
            ).bounds(centerX + 50, y, 90, 20).build();

            addRenderableWidget(entry.valueButton);

            addRenderableWidget(Button.builder(
                    Component.literal("+"),
                    button -> {
                        entry.value = Math.min(
                                MAX_CHANCE,
                                entry.value + STEP
                        );
                        updateValueLabel(entry);
                    }
            ).bounds(centerX + 145, y, 30, 20).build());

            updateValueLabel(entry);
        }

        addRenderableWidget(Button.builder(
                Component.literal("Up"),
                button -> {
                    scrollOffset = Math.max(0, scrollOffset - 1);
                    rebuildChanceWidgets();
                }
        ).bounds(centerX + 85, this.height - 65, 55, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Down"),
                button -> {
                    scrollOffset = Math.min(
                            Math.max(0, chances.size() - getVisibleRows()),
                            scrollOffset + 1
                    );
                    rebuildChanceWidgets();
                }
        ).bounds(centerX + 145, this.height - 65, 65, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Save"),
                button -> saveSettings()
        ).bounds(centerX - 100, this.height - 35, 95, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Done"),
                button -> this.minecraft.setScreen(parent)
        ).bounds(centerX + 5, this.height - 35, 95, 20).build());
    }

    private int getVisibleRows() {
        return Math.max(1, (this.height - 155) / 24);
    }

    private void updateValueLabel(ChanceEntry entry) {
        if (entry.valueButton != null) {
            entry.valueButton.setMessage(Component.literal(
                    String.format("%.0f%%", entry.value * 100)
            ));
        }
    }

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

        graphics.drawCenteredString(
                this.font,
                "Adjust each entity's individual spawn chance",
                this.width / 2,
                43,
                0xAAAAAA
        );

        int centerX = this.width / 2;
        int visibleRows = getVisibleRows();

        for (int i = 0; i < chances.size(); i++) {
            int row = i - scrollOffset;

            if (row < 0 || row >= visibleRows) {
                continue;
            }

            graphics.drawString(
                    this.font,
                    chances.get(i).name,
                    centerX - 145,
                    71 + row * 24,
                    0xFFFFFF
            );
        }

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private void saveSettings() {
        FunAetherConfig.POORBOY_CHANCE.set(chances.get(0).value);
        FunAetherConfig.REAL_OBSERVE_CHANCE.set(chances.get(1).value);
        FunAetherConfig.FAKE_CHANCE.set(chances.get(2).value);
        FunAetherConfig.FAKE_AGGRO_CHANCE.set(chances.get(3).value);
        FunAetherConfig.TRICK_CHANCE.set(chances.get(4).value);
        FunAetherConfig.GLUTTONY_CHANCE.set(chances.get(5).value);
        FunAetherConfig.HOLLOW_CHANCE.set(chances.get(6).value);
        FunAetherConfig.REAL_STALK_CHANCE.set(chances.get(7).value);
        FunAetherConfig.SPORE_CHANCE.set(chances.get(8).value);
        FunAetherConfig.CORRUPT_CHANCE.set(chances.get(9).value);
        FunAetherConfig.ANOMALY_221_CHANCE.set(chances.get(10).value);
        FunAetherConfig.ENTITY2020_CHANCE.set(chances.get(11).value);
        FunAetherConfig.ENTITY2020_ATTACK_CHANCE.set(chances.get(12).value);

        FunAetherConfig.SPEC.save();

        this.minecraft.setScreen(parent);
    }
}
