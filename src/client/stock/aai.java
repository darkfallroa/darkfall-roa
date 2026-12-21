// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

class aai
implements WindowListener {
    static final /* synthetic */ boolean acp;
    final /* synthetic */ aad acq;

    aai(aad aad2) {
        this.acq = aad2;
    }

    @Override
    public void windowOpened(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
        nhv.aav(0, this.getClass().getSimpleName(), "windowClosing() : Closing");
        this.acq.abr.say();
    }

    @Override
    public void windowClosed(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowIconified(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
        if (this.acq.abs.getState() != 1) {
            return;
        }
        this.acq.abo.say();
    }

    @Override
    public void windowDeiconified(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
        if (this.acq.abs.getState() != 0) {
            return;
        }
        this.acq.abo.say();
    }

    @Override
    public void windowActivated(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void windowDeactivated(WindowEvent windowEvent) {
        if (!acp && !nfe.ahn(windowEvent)) {
            throw new AssertionError();
        }
    }

    static {
        acp = !aad.class.desiredAssertionStatus();
    }
}

