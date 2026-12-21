package dev.doorsdabeater.axiomobile.client;

import java.util.Objects;

public final class InputRouter {
    public enum Mode { TOUCH_MODE, DESKTOP_MODE }

    private Mode mode = detect();

    private static Mode detect() {
        String runtime = System.getProperty("java.runtime.name", "").toLowerCase(java.util.Locale.ROOT);
        String vm = System.getProperty("java.vm.name", "").toLowerCase(java.util.Locale.ROOT);
        String os = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT);
        return runtime.contains("android") || vm.contains("dalvik") || os.contains("android")
            ? Mode.TOUCH_MODE : Mode.DESKTOP_MODE;
    }

    public Mode mode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = Objects.requireNonNull(mode);
    }
}
