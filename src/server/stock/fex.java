// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

class fex
implements MouseListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ uo fZy;

    fex(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (!s && !kax.bz(mouseEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        uo.a(this.fZy, mouseEvent, true);
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        uo.a(this.fZy, mouseEvent, false);
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (!s && !kax.bz(mouseEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (!s && !kax.bz(mouseEvent)) {
            throw new AssertionError();
        }
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

