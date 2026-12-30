
package com.jax.funaethermod.world;

public final class WorldModeSelection {

    public enum Mode {
        ARG,
        AGGRESSIVE
    }

    private static Mode selectedMode = Mode.ARG;
    private static boolean pendingSelection = false;

    private WorldModeSelection() {
    }

    public static Mode getSelectedMode() {
        return selectedMode;
    }

    public static void cycleMode() {
        selectedMode = selectedMode == Mode.ARG
                ? Mode.AGGRESSIVE
                : Mode.ARG;

        pendingSelection = true;
    }

    public static Mode consumePendingMode() {
        if (!pendingSelection) {
            return Mode.ARG;
        }

        pendingSelection = false;
        return selectedMode;
    }

    
    public static void clearPendingSelection() {
        pendingSelection = false;
    }

    public static void prepareForWorldCreation() {
    pendingSelection = true;
}

}
