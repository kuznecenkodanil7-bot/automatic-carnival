package com.example.chathighlight;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import com.example.chathighlight.screen.HighlightScreen;

public class ChatHighlightClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        HighlightConfig.load();
        Keybinds.register();
        ChatListener.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (Keybinds.OPEN_MENU.wasPressed()) {
                MinecraftClient.getInstance().setScreen(new HighlightScreen());
            }
        });
    }
}
