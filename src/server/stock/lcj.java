// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

class lcj
implements MouseMotionListener {
    final /* synthetic */ gxw kUF;
    final /* synthetic */ hwc kUG;

    lcj(hwc hwc2, gxw gxw2) {
        this.kUG = hwc2;
        this.kUF = gxw2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        int n2 = (int)mouseEvent.getPoint().getX();
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > this.kUG.getWidth() - 1) {
            n2 = this.kUG.getWidth() - 1;
        }
        if (hwc.a(this.kUG)) {
            gxw.a(this.kUG.cq, n2);
        } else if (hwc.b(this.kUG)) {
            gxw.b(this.kUG.cq, n2);
        }
        if (hwc.a(this.kUG) || hwc.b(this.kUG)) {
            this.kUG.repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
    }
}

