package com.example.viewmodel;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ViewModelScreen extends Screen {
    public ViewModelScreen() {
        super(Text.literal("ViewModel Settings"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 2 - 40;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("X + 0.1"), b -> ViewModelConfig.posX += 0.1)
                .dimensions(centerX - 105, y, 100, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("X - 0.1"), b -> ViewModelConfig.posX -= 0.1)
                .dimensions(centerX + 5, y, 100, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Y + 0.1"), b -> ViewModelConfig.posY += 0.1)
                .dimensions(centerX - 105, y + 25, 100, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Y - 0.1"), b -> ViewModelConfig.posY -= 0.1)
                .dimensions(centerX + 5, y + 25, 100, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Z + 0.1"), b -> ViewModelConfig.posZ += 0.1)
                .dimensions(centerX - 105, y + 50, 100, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Z - 0.1"), b -> ViewModelConfig.posZ -= 0.1)
                .dimensions(centerX + 5, y + 50, 100, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Scale + 0.1"), b -> ViewModelConfig.scale += 0.1)
                .dimensions(centerX - 105, y + 75, 100, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Scale - 0.1"), b -> ViewModelConfig.scale = Math.max(0.1, ViewModelConfig.scale - 0.1))
                .dimensions(centerX + 5, y + 75, 100, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Reset"), b -> {
            ViewModelConfig.posX = 0;
            ViewModelConfig.posY = 0;
            ViewModelConfig.posZ = 0;
            ViewModelConfig.scale = 1.0;
        }).dimensions(centerX - 50, y + 105, 100, 20).build());
    }
}
