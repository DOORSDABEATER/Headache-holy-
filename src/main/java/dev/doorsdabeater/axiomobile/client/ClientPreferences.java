package dev.doorsdabeater.axiomobile.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class ClientPreferences {
    private final Path file = FabricLoader.getInstance().getConfigDir().resolve("axiomobile.properties");
    private final Properties properties = new Properties();
    public void load(InputRouter router) throws IOException {
        if (Files.exists(file)) {
            try (InputStream in = Files.newInputStream(file)) { properties.load(in); }
        }
        router.load(properties);
    }
    public void save(InputRouter router) throws IOException {
        router.save(properties);
        Files.createDirectories(file.getParent());
        try (OutputStream out = Files.newOutputStream(file)) {
            properties.store(out, "Axiomobile client preferences");
        }
    }
}
