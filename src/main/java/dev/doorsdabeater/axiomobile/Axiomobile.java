package dev.doorsdabeater.axiomobile;

import dev.doorsdabeater.axiomobile.network.BuilderRequest;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public final class Axiomobile implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.serverboundPlay().register(BuilderRequest.TYPE, BuilderRequest.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(BuilderRequest.TYPE, (request, context) -> {
            var player = context.player();
            if (!player.permissions().hasPermission(net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER)) return;
            if (request.action() == 0 && Float.isFinite(request.value())) {
                float multiplier = Math.max(0.1f, Math.min(10.0f, request.value()));
                player.getAbilities().setFlyingSpeed(0.05f * multiplier);
                player.onUpdateAbilities();
            }
        });
    }
}
