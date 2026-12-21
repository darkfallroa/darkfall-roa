// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JComponent;

class hwc
extends JComponent {
    private boolean iCH = false;
    private boolean iCI = false;
    final /* synthetic */ gxw cq;

    public hwc(gxw gxw2) {
        this.cq = gxw2;
        this.addMouseMotionListener(new lcj(this, gxw2));
        this.addMouseListener(new lci(this, gxw2));
    }

    @Override
    public void paint(Graphics graphics) {
        int n2;
        super.paint(graphics);
        int n3 = this.getWidth();
        int n4 = this.getHeight();
        graphics.clearRect(0, 0, n3, n4);
        for (n2 = 0; n2 < 500; ++n2) {
            graphics.drawLine(n2, n4, n2, n4 - gxw.h(this.cq)[n2]);
        }
        graphics.setColor(Color.RED);
        graphics.drawLine(gxw.f(this.cq), 0, gxw.f(this.cq), n4);
        graphics.drawLine(gxw.g(this.cq), 0, gxw.g(this.cq), n4);
        n2 = gxw.i(this.cq) * gxw.f(this.cq) / 500;
        int n5 = gxw.i(this.cq) * gxw.g(this.cq) / 500;
        graphics.drawString(String.valueOf(n2), gxw.f(this.cq) + 2, 40);
        graphics.drawString(String.valueOf(n5), gxw.g(this.cq) + 2, 20);
    }

    static /* synthetic */ boolean a(hwc hwc2) {
        return hwc2.iCH;
    }

    static /* synthetic */ boolean b(hwc hwc2) {
        return hwc2.iCI;
    }

    static /* synthetic */ boolean a(hwc hwc2, boolean bl2) {
        hwc2.iCH = bl2;
        return hwc2.iCH;
    }

    static /* synthetic */ boolean b(hwc hwc2, boolean bl2) {
        hwc2.iCI = bl2;
        return hwc2.iCI;
    }
}

