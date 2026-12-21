// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;

public class ayu
implements Icon {
    private Color bra;
    private int size;

    public ayu() {
        this(null, 11);
    }

    public ayu(Color color, int n2) {
        this.bra = color;
        this.size = n2;
    }

    @Override
    public void paintIcon(Component component, Graphics graphics, int n2, int n3) {
        if (this.bra != null) {
            graphics.setColor(this.bra);
            graphics.drawRect(n2, n3, this.size - 1, this.size - 1);
        }
    }

    @Override
    public int getIconWidth() {
        return this.size;
    }

    @Override
    public int getIconHeight() {
        return this.size;
    }
}

