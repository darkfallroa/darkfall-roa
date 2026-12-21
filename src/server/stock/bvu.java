// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bvu
extends cvv {
    private final huw daf;
    private final dgv dag;
    private boolean Initialized;

    public bvu(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, dgv dgv2, List list) {
        super(hnf2, string, sFPoint, sFSize, dgv2.Tq, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.dag = dgv2;
        this.daf = new huw(hnf2, null, SFPoint.ZERO, sFSize, this.dag.eqO, list);
        this.akR().bPe().a(this.daf);
    }

    public final djq XF() {
        return this.daf.XF();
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
        return this.daf.rm(n2);
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.daf.b(n2, bl2, set);
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        return this.daf.rl(n2);
    }

    @Override
    protected void cL() {
        this.daf.e(new SFSize(this.getWidth(), this.daf.getHeight()));
        super.cL();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

