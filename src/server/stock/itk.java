// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

class itk
extends JPanel {
    private Image jdH = null;
    final /* synthetic */ aoq ii;

    public itk(aoq aoq2, Dimension dimension) {
        this.ii = aoq2;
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
            if (n2 > 0 && n3 > 0) {
                graphics.drawImage(this.jdH, 0, 0, n2, n3, this);
            }
        }
    }
}

