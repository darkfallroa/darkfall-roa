// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JComponent;

class ipw
extends JComponent {
    private Image jdH = null;
    final /* synthetic */ lsg WO;

    public ipw(lsg lsg2, Dimension dimension) {
        this.WO = lsg2;
        this.setPreferredSize(dimension);
        this.setSize(dimension);
    }

    public Image bIf() {
        return this.jdH;
    }

    public void a(Image image) {
        this.jdH = image;
    }

    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        if (this.jdH != null) {
            int n2 = this.jdH.getWidth(this);
            int n3 = this.jdH.getHeight(this);
            int n4 = this.getWidth();
            int n5 = this.getHeight();
            int n6 = (n4 - 128) / 2;
            if (n2 > 0 && n3 > 0) {
                graphics.drawImage(this.jdH, n6, 4, 120, 120, this);
            }
        }
    }
}

