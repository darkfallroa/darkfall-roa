// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class lci
extends MouseAdapter {
    final /* synthetic */ gxw kUF;
    final /* synthetic */ hwc kUG;

    lci(hwc hwc2, gxw gxw2) {
        this.kUG = hwc2;
        this.kUF = gxw2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        int n2 = (int)mouseEvent.getPoint().getX();
        if (Math.abs(gxw.f(this.kUG.cq) - n2) <= 3) {
            hwc.a(this.kUG, true);
        } else if (Math.abs(gxw.g(this.kUG.cq) - n2) <= 3) {
            hwc.b(this.kUG, true);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        hwc.a(this.kUG, hwc.b(this.kUG, false));
    }
}

