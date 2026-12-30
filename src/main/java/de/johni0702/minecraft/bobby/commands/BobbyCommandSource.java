package de.johni0702.minecraft.bobby.commands;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

/**
 * Small adapter around NeoForge's client-side {@link CommandSourceStack} which exposes the
 * client level and feedback helpers used by Bobby's command implementations.
 */
public final class BobbyCommandSource {
    private final CommandSourceStack source;

    public BobbyCommandSource(CommandSourceStack source) {
        this.source = source;
    }

    public ClientLevel getLevel() {
        return (ClientLevel) source.getUnsidedLevel();
    }

    public void sendFeedback(Component text) {
        source.sendSuccess(() -> text, false);
    }

    public void sendError(Component text) {
        source.sendFailure(text);
    }
}
