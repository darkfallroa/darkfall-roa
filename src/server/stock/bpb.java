// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bpb
extends cvv {
    protected final eqs KR;
    private final alj cKh;
    private boolean Initialized;

    public bpb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, alj alj2, int n2) {
        super(hnf2, string, sFPoint, sFSize, alj2.Tq, IViewport$ScrollbarUsage.Never, alj2.aGm.eqb instanceof hbq ? IViewport$ScrollbarUsage.IfNeeded : IViewport$ScrollbarUsage.Never);
        this.cKh = alj2;
        this.KR = new eqs(hnf2, null, SFPoint.ZERO, this.getClientRect().getSize(), this.cKh.aGm, n2);
        this.akR().bPe().a(this.KR);
    }

    public final fbm Uy() {
        return this.KR.fxt;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void lU() {
        super.lU();
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        if (super.ar(n2)) {
            return true;
        }
        return this.KR.rm(n2);
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.KR.b(n2, bl2, set);
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        return this.KR.rl(n2);
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        if (this.isFocusOwner()) {
            this.KR.aGt();
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

