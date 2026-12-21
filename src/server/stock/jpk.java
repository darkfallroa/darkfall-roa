// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JButton;

class jpk
extends JButton {
    private int avk = 0;
    final /* synthetic */ bnn aCG;

    private jpk(bnn bnn2) {
        this.aCG = bnn2;
    }

    public int vO() {
        return this.avk;
    }

    public void dI(int n2) {
        this.avk = n2;
        this.repaint();
    }

    @Override
    public void paint(Graphics graphics) {
        Dimension dimension = this.getSize();
        graphics.setColor(new Color(255, 255, 255));
        graphics.fillRoundRect(0, 0, (int)dimension.getWidth() - 2, (int)dimension.getHeight() - 2, 8, 8);
        graphics.setColor(new Color(55, 55, 55));
        graphics.drawRoundRect(0, 0, (int)dimension.getWidth() - 2, (int)dimension.getHeight() - 2, 8, 8);
        int n2 = 0;
        int n3 = 0;
        float f2 = 6.0f;
        graphics.setColor(new Color(0, 0, 0));
        for (float f3 = 0.0f; f3 <= 1.0f; f3 += 0.05f) {
            int n4 = (int)(f3 * ((float)dimension.getWidth() - f2) + f2 / 2.0f);
            int n5 = (int)(this.aQ(f3) * ((float)dimension.getHeight() - f2) + f2 / 2.0f);
            if (f3 > 0.0f) {
                graphics.drawLine(n2, n3, n4, n5);
            }
            n2 = n4;
            n3 = n5;
        }
    }

    float aQ(float f2) {
        f2 = 1.0f - f2;
        float f3 = 1.0f;
        if (this.avk == 0) {
            f3 = f2;
        } else if (this.avk == 1) {
            f3 = f2 * f2;
        } else if (this.avk == 2) {
            f3 = 1.0f - (1.0f - f2) * (1.0f - f2);
        } else if (this.avk == 3) {
            f3 = 1.0f;
        }
        return 1.0f - f3;
    }

    /* synthetic */ jpk(bnn bnn2, jmw jmw2) {
        this(bnn2);
    }
}

