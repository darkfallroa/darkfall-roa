// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class kmr
extends MouseAdapter {
    final /* synthetic */ lfw dSR;

    private kmr(lfw lfw2) {
        this.dSR = lfw2;
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        lfw.a(this.dSR, true);
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (!lfw.a(this.dSR)) {
            lfw.a(this.dSR, "");
        }
        lfw.a(this.dSR, false);
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (!lfw.a(this.dSR)) {
            if (mouseEvent.getButton() == 1) {
                lfw.a(this.dSR, mouseEvent.getPoint(), true);
            } else if (mouseEvent.getButton() == 3) {
                lfw.a(this.dSR, mouseEvent.getPoint(), false);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            if (mouseEvent.getClickCount() == 1 && lfw.a(this.dSR)) {
                lfw.b(this.dSR, mouseEvent.getPoint());
            }
        } else if (mouseEvent.getButton() == 3 && lfw.b(this.dSR)) {
            if (lfw.a(this.dSR)) {
                lfw.b(this.dSR, false);
                lfw.b(this.dSR, null);
                lfw.c(this.dSR).clear();
            } else {
                lfw.a(this.dSR, null);
                lfw.b(this.dSR, true);
            }
        }
    }

    /* synthetic */ kmr(lfw lfw2, eez eez2) {
        this(lfw2);
    }
}

