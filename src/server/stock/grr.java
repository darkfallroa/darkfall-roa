// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

public class grr
extends Canvas {
    protected native int biV();

    protected native String biW();

    public grr() {
        this.setBackground(Color.black);
    }

    private int biX() {
        return this.biV();
    }

    private String biY() {
        return this.biW();
    }

    @Override
    public void paint(Graphics graphics) {
    }
}

