package dev.doorsdabeater.axiomobile.client;

import java.util.EnumMap;
import java.util.Map;

public final class BuilderSettings {
    public enum Toggle {
        NO_CLIP, ANGEL_PLACEMENT, FAST_PLACE, INFINITE_REACH, TINKER,
        NO_UPDATES, FORCE_PLACE, REPLACE_MODE, TYPE_REPLACE, BULLDOZER
    }
    public enum GameMode { CREATIVE, SURVIVAL, SPECTATOR, ADVENTURE }
    private final Map<Toggle, Boolean> toggles = new EnumMap<>(Toggle.class);
    private double flightSpeed = 1.0;
    private GameMode gameMode = GameMode.CREATIVE;
    public boolean enabled(Toggle toggle) { return toggles.getOrDefault(toggle, false); }
    public void set(Toggle toggle, boolean enabled) { toggles.put(toggle, enabled); }
    public double flightSpeed() { return flightSpeed; }
    public void setFlightSpeed(double speed) {
        if (!Double.isFinite(speed)) throw new IllegalArgumentException("Non-finite speed");
        flightSpeed = Math.max(0.1, Math.min(10.0, speed));
    }
    public GameMode gameMode() { return gameMode; }
    public void setGameMode(GameMode mode) { gameMode = java.util.Objects.requireNonNull(mode); }
}
