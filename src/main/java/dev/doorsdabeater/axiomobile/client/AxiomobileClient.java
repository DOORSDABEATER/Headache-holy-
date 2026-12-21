package dev.doorsdabeater.axiomobile.client;

import java.io.IOException;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import java.util.logging.Logger;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import dev.doorsdabeater.axiomobile.network.BuilderRequest;
import net.minecraft.network.chat.Component;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public final class AxiomobileClient implements ClientModInitializer {
    public static final InputRouter INPUT = new InputRouter();
    public static final ClientPreferences PREFERENCES = new ClientPreferences();
    public static final BuilderSettings SETTINGS = new BuilderSettings();
    public static final SelectionBounds SELECTION = new SelectionBounds();

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            var root = literal("axiomobile");
            for (InputRouter.Mode mode : InputRouter.Mode.values()) {
                root.then(literal(mode.name().toLowerCase(java.util.Locale.ROOT)).executes(ctx -> {
                    INPUT.setMode(mode);
                    try { saveInputMode(); } catch (IOException e) { return 0; }
                    ctx.getSource().sendFeedback(Component.literal("Input: " + INPUT.mode()));
                    return 1;
                }));
            }
            root.then(literal("auto").executes(ctx -> {
                INPUT.useAutomatic();
                try { saveInputMode(); } catch (IOException e) { return 0; }
                ctx.getSource().sendFeedback(Component.literal("Input: " + INPUT.mode()));
                return 1;
            }));
            var selection = literal("selection");
            for (boolean first : new boolean[]{true, false}) {
                selection.then(literal(first ? "pos1" : "pos2")
                    .then(argument("x", IntegerArgumentType.integer())
                    .then(argument("y", IntegerArgumentType.integer())
                    .then(argument("z", IntegerArgumentType.integer())
                    .executes(ctx -> {
                        var point = new SelectionBounds.Point(
                            IntegerArgumentType.getInteger(ctx, "x"),
                            IntegerArgumentType.getInteger(ctx, "y"),
                            IntegerArgumentType.getInteger(ctx, "z"));
                        if (first) SELECTION.setFirst(point); else SELECTION.setSecond(point);
                        ctx.getSource().sendFeedback(Component.literal("Selection point: " + point));
                        return 1;
                    })))));
            }
            selection.then(literal("clear").executes(ctx -> {
                SELECTION.clear();
                ctx.getSource().sendFeedback(Component.literal("Selection cleared"));
                return 1;
            }));
            selection.then(literal("info").executes(ctx -> {
                var bounds = SELECTION.bounds();
                ctx.getSource().sendFeedback(Component.literal(bounds == null
                    ? "Selection incomplete" : bounds + " | blocks: " + bounds.volume()));
                return 1;
            }));
            root.then(selection);
            dispatcher.register(root);
        });
        try {
            PREFERENCES.load(INPUT);
        } catch (IOException e) {
            Logger.getLogger("axiomobile").warning("Could not load preferences: " + e.getMessage());
        }
    }

    public static boolean requestFlightSpeed(float multiplier) {
        if (!Float.isFinite(multiplier) || !ClientPlayNetworking.canSend(BuilderRequest.TYPE)) return false;
        ClientPlayNetworking.send(new BuilderRequest(0, Math.max(0.1f, Math.min(10f, multiplier))));
        return true;
    }

    public static void saveInputMode() throws IOException {
        PREFERENCES.save(INPUT);
    }
}
