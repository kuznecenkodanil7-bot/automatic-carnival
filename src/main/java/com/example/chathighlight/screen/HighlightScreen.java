package com.example.chathighlight.screen;

import com.example.chathighlight.HighlightConfig;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class HighlightScreen extends Screen {

    private TextFieldWidget input;

    public HighlightScreen() {
        super(Text.literal("Chat Highlight"));
    }

    @Override
    protected void init() {

        input = new TextFieldWidget(textRenderer, width/2 - 100, 50, 200, 20, Text.literal("word"));
        addDrawableChild(input);

        addDrawableChild(ButtonWidget.builder(Text.literal("Add"), b -> {
            if (!input.getText().isEmpty()) {
                HighlightConfig.add(input.getText());
                input.setText("");
            }
        }).dimensions(width/2 - 100, 80, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(width/2 - 100, 110, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        context.drawCenteredTextWithShadow(textRenderer, "Chat Highlight", width/2, 20, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }
}
