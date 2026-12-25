package com.mrmcclean.betapt.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Alpha 1.0.16 native slider widget (ButtonWidget in a1.0.16 uses private width/height and mouseClicked(x, y)).
 */
public class PtSlider extends ButtonWidget {
    private static final int SLIDER_W = 150;
    private static final int SLIDER_H = 20;
    public float value;
    private boolean dragging;
    private final float steps;
    private final Function<Float, String> label;
    private final Consumer<Float> onChange;

    public PtSlider(int id, int x, int y, float value, float steps, Function<Float, String> label, Consumer<Float> onChange) {
        super(id, x, y, SLIDER_W, SLIDER_H, "");
        this.value = value;
        this.steps = steps;
        this.label = label;
        this.onChange = onChange;
        this.message = label.apply(value);
    }

    private void setFromMouse(int mouseX) {
        float v = (mouseX - (this.x + 4)) / (float) (SLIDER_W - 8);
        v = Math.max(0f, Math.min(1f, v));
        if (steps > 0) v = Math.round(v * steps) / steps;
        if (v != value) {
            value = v;
            onChange.accept(v);
        }
        this.message = label.apply(value);
    }

    @Override
    public void render(Minecraft mc, int mouseX, int mouseY) {
        if (!this.visible) return;
        if (dragging && !Mouse.isButtonDown(0)) dragging = false;
        if (dragging) setFromMouse(mouseX);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.textureManager.load("/gui/gui.png"));
        GL11.glColor4f(1f, 1f, 1f, 1f);
        // Dark slider track (yImage = 0)
        this.drawTexture(this.x, this.y, 0, 46, SLIDER_W / 2, SLIDER_H);
        this.drawTexture(this.x + SLIDER_W / 2, this.y, 200 - SLIDER_W / 2, 46, SLIDER_W / 2, SLIDER_H);
        // Slider knob
        int knob = this.x + (int) (value * (SLIDER_W - 8));
        this.drawTexture(knob, this.y, 0, 66, 4, SLIDER_H);
        this.drawTexture(knob + 4, this.y, 196, 66, 4, SLIDER_H);
        // Centered label
        boolean hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + SLIDER_W && mouseY < this.y + SLIDER_H;
        int col = !this.active ? 0xFFA0A0A0 : (hovered ? 0xFFFFFFA0 : 0xFFE0E0E0);
        this.drawCenteredString(mc.textRenderer, this.message, this.x + SLIDER_W / 2, this.y + (SLIDER_H - 8) / 2, col);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY) {
        if (super.mouseClicked(mouseX, mouseY)) {
            setFromMouse(mouseX);
            dragging = true;
            return true;
        }
        return false;
    }

    public void mouseReleased(int mouseX, int mouseY) {
        dragging = false;
    }
}
