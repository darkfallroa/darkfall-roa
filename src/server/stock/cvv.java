// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cvv
extends jrd {
    private final lyh ees;
    private final dnc eet;
    private boolean Initialized;

    public cvv(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, dnc dnc2) {
        this(hnf2, string, sFPoint, sFSize, dnc2, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.IfNeeded);
    }

    public cvv(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, dnc dnc2, IViewport$ScrollbarUsage iViewport$ScrollbarUsage, IViewport$ScrollbarUsage iViewport$ScrollbarUsage2) {
        super(hnf2, string, sFPoint, sFSize, dnc2.ewK);
        this.eet = dnc2;
        this.ees = new lyh(hnf2, null, SFPoint.ZERO, sFSize, this.eet.ewL, iViewport$ScrollbarUsage, iViewport$ScrollbarUsage2);
        this.y(this.ees);
    }

    public final jek akR() {
        return this.ees;
    }

    public final void akS() {
        this.ees.akS();
        SFSize sFSize = this.ees.getSize();
        sFSize = sFSize.h(this.eet.ewK.Tl.bIy());
        this.e(sFSize);
    }

    @Override
    protected boolean akT() {
        return false;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.k(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void lU() {
        super.lU();
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

