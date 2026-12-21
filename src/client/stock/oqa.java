// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JComponent;

class oqa
extends JComponent {
    boolean byge = false;
    boolean bygf = false;
    final /* synthetic */ ops bygg;

    public oqa(ops ops2) {
        this.bygg = ops2;
        this.addMouseMotionListener(new oqb(this, ops2));
        this.addMouseListener(new oqc(this, ops2));
    }

    @Override
    public void paint(Graphics graphics) {
        int n;
        super.paint(graphics);
        int n2 = this.getWidth();
        int n3 = this.getHeight();
        graphics.clearRect(0, 0, n2, n3);
        for (n = 0; n < 500; ++n) {
            graphics.drawLine(n, n3, n, n3 - this.bygg.byfr[n]);
        }
        graphics.setColor(Color.RED);
        graphics.drawLine(this.bygg.byft, 0, this.bygg.byft, n3);
        graphics.drawLine(this.bygg.byfu, 0, this.bygg.byfu, n3);
        n = this.bygg.byfq * this.bygg.byft / 500;
        int n4 = this.bygg.byfq * this.bygg.byfu / 500;
        graphics.drawString(String.valueOf(n), this.bygg.byft + 2, 40);
        graphics.drawString(String.valueOf(n4), this.bygg.byfu + 2, 20);
    }
}

