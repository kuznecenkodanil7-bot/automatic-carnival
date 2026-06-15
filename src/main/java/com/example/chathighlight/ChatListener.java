package com.example.chathighlight;

import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class ChatListener {

    public static void register() {

        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {

            String original = message.getString();
            MutableText out = Text.literal("");

            String[] words = original.split(" ");

            for (String w : words) {

                boolean hit = HighlightConfig.keywords.stream()
                        .anyMatch(k -> w.toLowerCase().contains(k.toLowerCase()));

                if (hit) {
                    out.append(Text.literal(w + " ").formatted(Formatting.YELLOW, Formatting.BOLD));
                } else {
                    out.append(Text.literal(w + " "));
                }
            }

            return out;
        });
    }
}
