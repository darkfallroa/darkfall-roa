// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class ezx
extends MouseMotionAdapter {
    final /* synthetic */ bwc aze;

    private ezx(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        if (bwc.h(this.aze)) {
            bwc.a(this.aze, mouseEvent.getPoint());
            bwc.q(this.aze).repaint();
        }
    }

    /* synthetic */ ezx(bwc bwc2, kid kid2) {
        this(bwc2);
    }
}

