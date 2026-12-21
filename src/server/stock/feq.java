// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

class feq
implements ComponentListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ uo fZy;

    feq(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void componentResized(ComponentEvent componentEvent) {
        if (!s && !kax.bz(componentEvent)) {
            throw new AssertionError();
        }
        if (uo.d(this.fZy) != null) {
            int n2 = componentEvent.getComponent().getWidth();
            int n3 = componentEvent.getComponent().getHeight();
            Insets insets = uo.a(this.fZy).getInsets();
            uo.d(this.fZy).resize(n2 - insets.left - insets.right + 2, n3 - insets.top - insets.bottom + 2);
        }
        uo.e(this.fZy);
    }

    @Override
    public void componentMoved(ComponentEvent componentEvent) {
        if (!s && !kax.bz(componentEvent)) {
            throw new AssertionError();
        }
        uo.e(this.fZy);
        act.PositionRenderWindow = new Point(uo.a(this.fZy).getLocation());
    }

    @Override
    public void componentShown(ComponentEvent componentEvent) {
        if (!s && !kax.bz(componentEvent)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        if (!s && !uo.a(this.fZy).isShowing()) {
            throw new AssertionError();
        }
        if (!s && !uo.a(this.fZy).isVisible()) {
            throw new AssertionError();
        }
    }

    @Override
    public void componentHidden(ComponentEvent componentEvent) {
        if (!s && !kax.bz(componentEvent)) {
            throw new AssertionError();
        }
        if (!s && uo.a(this.fZy).isShowing()) {
            throw new AssertionError();
        }
        if (!s && uo.a(this.fZy).isVisible()) {
            throw new AssertionError();
        }
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

