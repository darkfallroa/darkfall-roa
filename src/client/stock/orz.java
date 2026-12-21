// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JComponent;

class orz
extends JComponent {
    private Image bwdy = null;
    final /* synthetic */ orx byoj;

    public orz(orx orx2, Dimension dimension) {
        this.byoj = orx2;
        this.setPreferredSize(dimension);
        this.setSize(dimension);
    }

    public Image tfd() {
        return this.bwdy;
    }

    public void aaa(Image image) {
        this.bwdy = image;
    }

    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        if (this.bwdy != null) {
            int n = this.bwdy.getWidth(this);
            int n2 = this.bwdy.getHeight(this);
            int n3 = this.getWidth();
            int n4 = this.getHeight();
            int n5 = (n3 - 128) / 2;
            if (n > 0 && n2 > 0) {
                graphics.drawImage(this.bwdy, n5, 4, 120, 120, this);
            }
        }
    }
}

