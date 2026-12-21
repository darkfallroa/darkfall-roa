// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFStateTransitor$STATE;

public abstract class bd {
    protected static final xr bK = xr.Xf;
    private final bnf bL;
    private final hre bM;
    private final eys bN = new eys();
    private boolean bO;
    private SFStateTransitor$STATE bP;
    private double bQ = 1.0;
    private final hcz bR = new ffr(this);
    private final hcz bS = new ffq(this);

    public bd(dsu dsu2, bnf bnf2) {
        this.bL = bnf2;
        this.bM = new hre(dsu2);
        this.bO = true;
        this.bP = SFStateTransitor$STATE.ALPHA;
        this.d(true);
    }

    public final void dispose() {
        assert (this.bO);
        if (this.bM.isStarted()) {
            this.bM.stop();
        }
        this.d(false);
        this.ah();
        assert (!this.bO);
    }

    public final boolean isConstructed() {
        return this.bO;
    }

    public final gve ad() {
        return this.bN;
    }

    public final SFStateTransitor$STATE ae() {
        assert (this.bO);
        return this.bP;
    }

    public final boolean isInTransition() {
        return this.bP.isInTransition();
    }

    public final boolean af() {
        return this.bP.withoutTransition() == SFStateTransitor$STATE.ALPHA;
    }

    public final boolean ag() {
        return this.bP.withoutTransition() == SFStateTransitor$STATE.BETA;
    }

    public final void a(boolean bl2, boolean bl3) {
        float f2;
        assert (this.bO);
        SFStateTransitor$STATE sFStateTransitor$STATE = bl2 ? SFStateTransitor$STATE.FROM_BETA_TO_ALPHA : SFStateTransitor$STATE.FROM_ALPHA_TO_BETA;
        this.a(sFStateTransitor$STATE);
        float f3 = f2 = bl2 ? 1.0f : 0.0f;
        if (bl3 && this.bL != null) {
            double d2 = Math.abs((double)f2 - this.bQ);
            assert (d2 >= 0.0 && d2 <= 1.0);
            this.bM.f(this.bQ, f2, this.bL.getValue() * d2);
        } else {
            this.bQ = f2;
            this.a(this.bQ);
            this.a(this.bP.withoutTransition());
        }
    }

    protected void ah() {
        assert (this.bO);
        this.bO = false;
    }

    public String toString() {
        return super.toString();
    }

    protected void a(double d2) {
        assert (kax.bD(d2));
    }

    protected void ai() {
        assert (this.bO);
        this.bN.aKM();
    }

    private void a(SFStateTransitor$STATE sFStateTransitor$STATE) {
        if (this.bP == sFStateTransitor$STATE) {
            return;
        }
        this.bP = sFStateTransitor$STATE;
        this.ai();
    }

    private void d(boolean bl2) {
        this.bM.adX().a(bl2, this.bR);
        this.bM.adY().a(bl2, this.bS);
    }

    static /* synthetic */ boolean a(bd bd2) {
        return bd2.bO;
    }

    static /* synthetic */ double a(bd bd2, double d2) {
        bd2.bQ = d2;
        return bd2.bQ;
    }

    static /* synthetic */ hre b(bd bd2) {
        return bd2.bM;
    }

    static /* synthetic */ double c(bd bd2) {
        return bd2.bQ;
    }

    static /* synthetic */ SFStateTransitor$STATE d(bd bd2) {
        return bd2.bP;
    }

    static /* synthetic */ void a(bd bd2, SFStateTransitor$STATE sFStateTransitor$STATE) {
        bd2.a(sFStateTransitor$STATE);
    }
}

