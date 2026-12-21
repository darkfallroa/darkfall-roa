// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

class htl
extends MouseMotionAdapter {
    final /* synthetic */ lfw dSR;

    private htl(lfw lfw2) {
        this.dSR = lfw2;
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        lfw.a(this.dSR, mouseEvent.getPoint());
        this.dSR.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        lfw.a(this.dSR, mouseEvent.getPoint());
        if (!lfw.a(this.dSR)) {
            if ((mouseEvent.getModifiers() & 0x10) != 0) {
                lfw.a(this.dSR, mouseEvent.getPoint(), true);
            } else if ((mouseEvent.getModifiers() & 4) != 0) {
                lfw.a(this.dSR, mouseEvent.getPoint(), false);
            }
            this.dSR.repaint();
        }
    }

    /* synthetic */ htl(lfw lfw2, eez eez2) {
        this(lfw2);
    }
}

