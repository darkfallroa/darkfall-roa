// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Graphics;
import javax.swing.JLabel;

class bvq
extends JLabel {
    final /* synthetic */ bwc aze;

    private bvq(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        int n2;
        int n3;
        super.paintComponent(graphics);
        graphics.drawImage(bwc.j(this.aze), 0, 0, this);
        if (bwc.k(this.aze)) {
            for (n3 = 0; n3 < bwc.l(this.aze).length; ++n3) {
                for (n2 = 0; n2 < bwc.l(this.aze).length; ++n2) {
                    if (bwc.l(this.aze)[n3][n2] == 0) continue;
                    int n4 = n3 * 24;
                    int n5 = n2 * 24;
                    graphics.setColor(bwc.m(this.aze));
                    graphics.fillRect(n4 + 0, n5 + 0, 24, 24);
                }
            }
        }
        if (bwc.n(this.aze) && bwc.o(this.aze) != null) {
            n3 = bwc.o((bwc)this.aze).x * 24;
            n2 = bwc.o((bwc)this.aze).y * 24;
            graphics.setColor(bwc.p(this.aze));
            graphics.drawRoundRect(n3 + 0, n2 + 0, 24, 24, 2, 2);
        }
    }

    /* synthetic */ bvq(bwc bwc2, kid kid2) {
        this(bwc2);
    }
}

