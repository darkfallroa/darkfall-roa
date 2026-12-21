// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JComponent;

class nxa
extends JComponent {
    private Image bwdy = null;
    final /* synthetic */ nwx bwdz;

    public nxa(nwx nwx2, Dimension dimension) {
        this.bwdz = nwx2;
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
        if (this.bwdy != null) {
            int n = this.bwdy.getWidth(this);
            int n2 = this.bwdy.getHeight(this);
            if (n > 0 && n2 > 0) {
                graphics.drawImage(this.bwdy, 0, 0, n, n2, this);
            }
        }
    }
}

