// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class aaj
implements ComponentListener {
    static final /* synthetic */ boolean acr;
    final /* synthetic */ aad acs;

    aaj(aad aad2) {
        this.acs = aad2;
    }

    @Override
    public void componentResized(ComponentEvent componentEvent) {
        if (!acr && !nfe.ahn(componentEvent)) {
            throw new AssertionError();
        }
        if (this.acs.acg != null) {
            int n = componentEvent.getComponent().getWidth();
            int n2 = componentEvent.getComponent().getHeight();
            Insets insets = this.acs.abs.getInsets();
            int n3 = n - insets.left - insets.right;
            int n4 = n2 - insets.top - insets.bottom;
            if (n3 != this.acs.ddt || n4 != this.acs.dxm) {
                this.acs.ddt = n3;
                this.acs.dxm = n4;
                aad.abk.brp("RENDER RESIZE -> " + n3 + "x" + n4 + "  (frame " + n + "x" + n2 + ")");
                this.acs.acg.aab(n3, n4);
            }
        }
        this.acs.aar();
    }

    @Override
    public void componentMoved(ComponentEvent componentEvent) {
        if (!acr && !nfe.ahn(componentEvent)) {
            throw new AssertionError();
        }
        this.acs.aar();
        SFWorldbuilderGlobals.PositionRenderWindow = new Point(this.acs.abs.getLocation());
    }

    @Override
    public void componentShown(ComponentEvent componentEvent) {
        if (!acr && !nfe.ahn(componentEvent)) {
            throw new AssertionError();
        }
        if (!acr) {
            throw new AssertionError();
        }
        if (!acr && !this.acs.abs.isShowing()) {
            throw new AssertionError();
        }
        if (!acr && !this.acs.abs.isVisible()) {
            throw new AssertionError();
        }
    }

    @Override
    public void componentHidden(ComponentEvent componentEvent) {
        if (!acr && !nfe.ahn(componentEvent)) {
            throw new AssertionError();
        }
        if (!acr && this.acs.abs.isShowing()) {
            throw new AssertionError();
        }
        if (!acr && this.acs.abs.isVisible()) {
            throw new AssertionError();
        }
    }

    static {
        acr = !aad.class.desiredAssertionStatus();
    }
}

