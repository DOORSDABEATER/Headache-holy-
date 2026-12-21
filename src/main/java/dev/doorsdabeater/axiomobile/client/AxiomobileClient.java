package dev.doorsdabeater.axiomobile.client;

import java.io.IOException;
import java.util.logging.Logger;
import net.fabricmc.api.ClientModInitializer;

public final class AxiomobileClient implements ClientModInitializer {
    public static final InputRouter INPUT = new InputRouter();
    public static final ClientPreferences PREFERENCES = new ClientPreferences();
    public static final BuilderSettings SETTINGS = new BuilderSettings();

    @Override
    public void onInitializeClient() {
        try {
            PREFERENCES.load(INPUT);
        } catch (IOException e) {
            Logger.getLogger("axiomobile").warning("Could not load preferences: " + e.getMessage());
        }
    }

    public static void saveInputMode() throws IOException {
        PREFERENCES.save(INPUT);
    }
}
