// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JButton;

class paz
extends JButton {
    private Color bzih = Color.WHITE;
    final /* synthetic */ ozk bzii;

    public paz(ozk ozk2) {
        this.bzii = ozk2;
    }

    public void aab(Color color) {
        this.bzih = color;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        graphics.setColor(this.bzih);
        graphics.fillRect(0, 0, this.getWidth(), this.getHeight());
    }
}

