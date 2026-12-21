// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;

public class oky
implements Icon {
    private Color bxmi;
    private int ezm;

    public oky() {
        this(null, 11);
    }

    public oky(Color color, int n) {
        this.bxmi = color;
        this.ezm = n;
    }

    @Override
    public void paintIcon(Component component, Graphics graphics, int n, int n2) {
        if (this.bxmi != null) {
            graphics.setColor(this.bxmi);
            graphics.drawRect(n, n2, this.ezm - 1, this.ezm - 1);
        }
    }

    @Override
    public int getIconWidth() {
        return this.ezm;
    }

    @Override
    public int getIconHeight() {
        return this.ezm;
    }
}

