// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

class fer
implements WindowListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ uo fZy;

    fer(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void windowOpened(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
        dkh.c(0, this.getClass().getSimpleName(), "windowClosing() : Closing");
        uo.b(this.fZy).aKM();
    }

    @Override
    public void windowClosed(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowIconified(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
        if (uo.a(this.fZy).getState() != 1) {
            return;
        }
        uo.c(this.fZy).aKM();
    }

    @Override
    public void windowDeiconified(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
        if (uo.a(this.fZy).getState() != 0) {
            return;
        }
        uo.c(this.fZy).aKM();
    }

    @Override
    public void windowActivated(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowDeactivated(WindowEvent windowEvent) {
        if (!s && !kax.bz(windowEvent)) {
            throw new AssertionError();
        }
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

