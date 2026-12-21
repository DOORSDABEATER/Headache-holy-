package dev.doorsdabeater.axiomobile.client;

import java.util.Locale;
import java.util.Objects;
import java.util.Properties;

public final class InputRouter {
    public enum Mode { TOUCH_MODE, DESKTOP_MODE }
    public enum Action { PRIMARY, SECONDARY, EXTEND, ORBIT, ZOOM, CONTEXT, EDITOR, UNDO, REDO, COPY, PASTE, REPLACE, ERASE }
    private Mode mode = detect();
    private boolean automatic = true;

    public static Mode detect() {
        String runtime = System.getProperty("java.runtime.name", "").toLowerCase(Locale.ROOT);
        String vm = System.getProperty("java.vm.name", "").toLowerCase(Locale.ROOT);
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return runtime.contains("android") || vm.contains("dalvik") || os.contains("android")
            ? Mode.TOUCH_MODE : Mode.DESKTOP_MODE;
    }

    public Mode mode() { return mode; }
    public boolean automatic() { return automatic; }
    public void setMode(Mode mode) {
        this.mode = Objects.requireNonNull(mode);
        automatic = false;
    }
    public void useAutomatic() { automatic = true; mode = detect(); }
    public void save(Properties properties) {
        properties.setProperty("input.mode", automatic ? "AUTO" : mode.name());
    }
    public void load(Properties properties) {
        String value = properties.getProperty("input.mode", "AUTO");
        try { setMode(Mode.valueOf(value)); }
        catch (IllegalArgumentException e) { useAutomatic(); }
    }
    public Action desktopBinding(int mouseButton) {
        return switch (mouseButton) {
            case 0 -> Action.PRIMARY;
            case 1 -> Action.SECONDARY;
            case 2 -> Action.EXTEND;
            default -> null;
        };
    }
    public Action touchBinding(int fingers, boolean longPress, boolean pinch) {
        if (fingers == 2) return pinch ? Action.ZOOM : Action.ORBIT;
        if (fingers != 1) return null;
        return longPress ? Action.SECONDARY : Action.PRIMARY;
    }
}
