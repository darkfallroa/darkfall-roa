// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JButton;

class owq
extends JButton {
    private int bmpr = 0;
    final /* synthetic */ ovg byxk;

    owq(ovg ovg2) {
        this.byxk = ovg2;
    }

    public int tsf() {
        return this.bmpr;
    }

    public void edd(int n) {
        this.bmpr = n;
        this.repaint();
    }

    @Override
    public void paint(Graphics graphics) {
        Dimension dimension = this.getSize();
        graphics.setColor(new Color(255, 255, 255));
        graphics.fillRoundRect(0, 0, (int)dimension.getWidth() - 2, (int)dimension.getHeight() - 2, 8, 8);
        graphics.setColor(new Color(55, 55, 55));
        graphics.drawRoundRect(0, 0, (int)dimension.getWidth() - 2, (int)dimension.getHeight() - 2, 8, 8);
        int n = 0;
        int n2 = 0;
        float f = 6.0f;
        graphics.setColor(new Color(0, 0, 0));
        for (float f2 = 0.0f; f2 <= 1.0f; f2 += 0.05f) {
            int n3 = (int)(f2 * ((float)dimension.getWidth() - f) + f / 2.0f);
            int n4 = (int)(this.bag(f2) * ((float)dimension.getHeight() - f) + f / 2.0f);
            if (f2 > 0.0f) {
                graphics.drawLine(n, n2, n3, n4);
            }
            n = n3;
            n2 = n4;
        }
    }

    float bag(float f) {
        f = 1.0f - f;
        float f2 = 1.0f;
        if (this.bmpr == 0) {
            f2 = f;
        } else if (this.bmpr == 1) {
            f2 = f * f;
        } else if (this.bmpr == 2) {
            f2 = 1.0f - (1.0f - f) * (1.0f - f);
        } else if (this.bmpr == 3) {
            f2 = 1.0f;
        }
        return 1.0f - f2;
    }
}

