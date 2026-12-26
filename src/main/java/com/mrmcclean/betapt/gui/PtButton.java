package com.mrmcclean.betapt.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.lwjgl.opengl.GL11;

/**
 * Alpha responsive button widget: renders crisp 4-quadrant sliced textures at ANY width/height
 * (e.g. 12..20px tall) with vertically centered labels so compact layouts never overlap.
 */
public class PtButton extends ButtonWidget {
    private final int bw;
    private final int bh;

    public PtButton(int id, int x, int y, String text) {
        this(id, x, y, 200, 20, text);
    }

    public PtButton(int id, int x, int y, int width, int height, String text) {
        super(id, x, y, width, height, text);
        this.bw = width;
        this.bh = height;
    }

    @Override
    public void render(Minecraft mc, int mouseX, int mouseY) {
        if (!this.visible) return;
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, mc.textureManager.load("/gui/gui.png"));
        GL11.glColor4f(1f, 1f, 1f, 1f);
        boolean hovered = mouseX >= this.x && mouseY >= this.y && mouseX < this.x + this.bw && mouseY < this.y + this.bh;
        int state = !this.active ? 0 : (hovered ? 2 : 1);
        int v = 46 + state * 20;
        int wL = this.bw / 2;
        int wR = this.bw - wL;
        int hT = this.bh / 2;
        int hB = this.bh - hT;
        this.drawTexture(this.x, this.y, 0, v, wL, hT);
        this.drawTexture(this.x + wL, this.y, 200 - wR, v, wR, hT);
        this.drawTexture(this.x, this.y + hT, 0, v + 20 - hB, wL, hB);
        this.drawTexture(this.x + wL, this.y + hT, 200 - wR, v + 20 - hB, wR, hB);
        int col = !this.active ? 0xFFA0A0A0 : (hovered ? 0xFFFFFFA0 : 0xFFE0E0E0);
        this.drawCenteredString(mc.textRenderer, this.message, this.x + this.bw / 2, this.y + (this.bh - 8) / 2, col);
    }
}
