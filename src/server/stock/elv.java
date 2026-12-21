// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.Icon;
import javax.swing.UIManager;

public class elv
implements Icon {
    public static final int UP = 0;
    public static final int DOWN = 1;
    private static final int DEFAULT_SIZE = 11;
    private Color frw;
    private Color frx;
    private Color fry;
    private int size;
    private int direction;

    public elv(int n2, boolean bl2, boolean bl3) {
        if (bl2) {
            if (bl3) {
                this.a(UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlDkShadow"), UIManager.getColor("controlShadow"), 11, n2);
            } else {
                this.a(UIManager.getColor("controlHighlight"), UIManager.getColor("controlShadow"), UIManager.getColor("control"), 11, n2);
            }
        } else if (bl3) {
            this.a(UIManager.getColor("controlDkShadow"), UIManager.getColor("controlLtHighlight"), UIManager.getColor("controlShadow"), 11, n2);
        } else {
            this.a(UIManager.getColor("controlShadow"), UIManager.getColor("controlHighlight"), UIManager.getColor("control"), 11, n2);
        }
    }

    public elv(Color color, Color color2, Color color3, int n2, int n3) {
        this.a(color, color2, color3, n2, n3);
    }

    @Override
    public void paintIcon(Component component, Graphics graphics, int n2, int n3) {
        switch (this.direction) {
            case 1: {
                this.a(graphics, n2, n3);
                break;
            }
            case 0: {
                this.b(graphics, n2, n3);
            }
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

    private void a(Color color, Color color2, Color color3, int n2, int n3) {
        this.frw = color;
        this.frx = color2;
        this.fry = color3;
        this.size = n2;
        this.direction = n3;
    }

    private void a(Graphics graphics, int n2, int n3) {
        graphics.setColor(this.frw);
        graphics.drawLine(n2, n3, n2 + this.size - 1, n3);
        graphics.drawLine(n2, n3 + 1, n2 + this.size - 3, n3 + 1);
        graphics.setColor(this.frx);
        graphics.drawLine(n2 + this.size - 2, n3 + 1, n2 + this.size - 1, n3 + 1);
        int n4 = n2 + 1;
        int n5 = n3 + 2;
        int n6 = this.size - 6;
        while (n5 + 1 < n3 + this.size) {
            graphics.setColor(this.frw);
            graphics.drawLine(n4, n5, n4 + 1, n5);
            graphics.drawLine(n4, n5 + 1, n4 + 1, n5 + 1);
            if (0 < n6) {
                graphics.setColor(this.fry);
                graphics.drawLine(n4 + 2, n5, n4 + 1 + n6, n5);
                graphics.drawLine(n4 + 2, n5 + 1, n4 + 1 + n6, n5 + 1);
            }
            graphics.setColor(this.frx);
            graphics.drawLine(n4 + n6 + 2, n5, n4 + n6 + 3, n5);
            graphics.drawLine(n4 + n6 + 2, n5 + 1, n4 + n6 + 3, n5 + 1);
            ++n4;
            n5 += 2;
            n6 -= 2;
        }
        graphics.setColor(this.frw);
        graphics.drawLine(n2 + this.size / 2, n3 + this.size - 1, n2 + this.size / 2, n3 + this.size - 1);
    }

    private void b(Graphics graphics, int n2, int n3) {
        graphics.setColor(this.frw);
        int n4 = n2 + this.size / 2;
        graphics.drawLine(n4, n3, n4, n3);
        --n4;
        int n5 = n3 + 1;
        int n6 = 0;
        while (n5 + 3 < n3 + this.size) {
            graphics.setColor(this.frw);
            graphics.drawLine(n4, n5, n4 + 1, n5);
            graphics.drawLine(n4, n5 + 1, n4 + 1, n5 + 1);
            if (0 < n6) {
                graphics.setColor(this.fry);
                graphics.drawLine(n4 + 2, n5, n4 + 1 + n6, n5);
                graphics.drawLine(n4 + 2, n5 + 1, n4 + 1 + n6, n5 + 1);
            }
            graphics.setColor(this.frx);
            graphics.drawLine(n4 + n6 + 2, n5, n4 + n6 + 3, n5);
            graphics.drawLine(n4 + n6 + 2, n5 + 1, n4 + n6 + 3, n5 + 1);
            --n4;
            n5 += 2;
            n6 += 2;
        }
        graphics.setColor(this.frw);
        graphics.drawLine(n2, n3 + this.size - 3, n2 + 1, n3 + this.size - 3);
        graphics.setColor(this.frx);
        graphics.drawLine(n2 + 2, n3 + this.size - 2, n2 + this.size - 1, n3 + this.size - 2);
        graphics.drawLine(n2, n3 + this.size - 1, n2 + this.size, n3 + this.size - 1);
    }
}

