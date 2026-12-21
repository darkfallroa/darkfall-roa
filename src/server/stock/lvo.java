// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JButton;

class lvo
extends JButton {
    private Color lzq = Color.WHITE;
    final /* synthetic */ jah dB;

    public lvo(jah jah2) {
        this.dB = jah2;
    }

    public void setColor(Color color) {
        this.lzq = color;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        graphics.setColor(this.lzq);
        graphics.fillRect(0, 0, this.getWidth(), this.getHeight());
    }
}

