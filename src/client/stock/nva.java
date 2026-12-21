// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

public class nva
extends Canvas {
    protected native int sxw();

    protected native String sxx();

    public nva() {
        this.setBackground(Color.black);
    }

    private int sxy() {
        return this.sxw();
    }

    private String sxz() {
        return this.sxx();
    }

    @Override
    public void paint(Graphics graphics) {
    }
}

