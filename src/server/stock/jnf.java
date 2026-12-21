// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jnf
extends eqn {
    private static SFInventoryConstants$InventoryType jKZ;
    private static final ljj bbT;
    private static final ljj bbU;
    private final hcz jLa = new re(this);
    private final hcz jLb = new rf(this);
    private final hcz jLc = new rg(this);
    private kca jLd;
    private aks jLe;

    public jnf(bcs bcs2) {
        super(bcs2, null, "TRASHBIN", 16, null);
        this.aD(true);
    }

    public boolean a(fzj fzj2, boolean bl2) {
        clk clk2 = fzj2.aZr();
        eio eio2 = (eio)this.Ud.bAE.acA();
        eis eis2 = eio2.aBg();
        if (!clk2.agc().a(eis2, null, false)) {
            if (eis2.fnQ.fnS != jKZ) {
                jKZ = eis2.fnQ.fnS;
            }
            return false;
        }
        jKZ = null;
        if (!bl2) {
            if (this.Ud.bAJ.sC().getValue()) {
                fzj2.b(this.Ud.bAE.acA());
                hbe hbe2 = eab.eWQ.a(clk2.aDl());
                ehs ehs2 = new ehs(fzj2, this.Ud.bAE.acA(), this.Ud.bAE.acB());
                this.jLd = this.Ud.a(hbe2.h(), null, new ljj[]{bbT, bbU}, eab.eRt.h(), !this.Ud.bAJ.sC().getValue(), ehs2, bbT, bbU, this.jLb);
            } else {
                this.Ud.cN().a(fzj2.aZr());
                fzj2.remove();
            }
        }
        return true;
    }

    public final void b(clk clk2, int n2, int n3) {
        if (this.Ud.bAJ.sC().getValue()) {
            hbe hbe2 = eab.eWR.a(clk2.aDl(), new ezl(n3));
            cay cay2 = new cay(clk2, n2, n3);
            this.jLd = this.Ud.a(hbe2.h(), null, new ljj[]{bbT, bbU}, eab.eRt.h(), !this.Ud.bAJ.sC().getValue(), cay2, bbT, bbU, this.jLc);
        } else {
            this.Ud.cN().a(clk2, n2, n3);
        }
    }

    @Override
    protected egc jT() {
        return null;
    }

    @Override
    protected void ah() {
        if (this.jLd != null) {
            this.bSA();
        }
        this.aD(false);
        super.ah();
    }

    private void bSA() {
        this.Ud.v(this.jLd);
        assert (this.jLd == null);
    }

    private void bSB() {
        this.jLe.remove();
        this.jLe = null;
    }

    private void bSC() {
        SFSize sFSize = this.Ud.byg.kcb.ang;
        SFSize sFSize2 = this.Ud.iqK.getSize();
        SFPoint sFPoint = new SFPoint(sFSize2.W - sFSize.W, sFSize2.H - sFSize.H);
        this.jLe = new aks(this.Ud, (String)null, sFPoint, sFSize);
        this.Ud.bAF.c(this.jLe);
    }

    private boolean bSD() {
        return this.jLe != null;
    }

    private void aD(boolean bl2) {
        this.Ud.bAE.acG().a(bl2, this.jLa);
    }

    static /* synthetic */ bcs a(jnf jnf2) {
        return jnf2.Ud;
    }

    static /* synthetic */ boolean b(jnf jnf2) {
        return jnf2.bSD();
    }

    static /* synthetic */ bcs c(jnf jnf2) {
        return jnf2.Ud;
    }

    static /* synthetic */ void d(jnf jnf2) {
        jnf2.bSC();
    }

    static /* synthetic */ void e(jnf jnf2) {
        jnf2.bSB();
    }

    static /* synthetic */ kca f(jnf jnf2) {
        return jnf2.jLd;
    }

    static /* synthetic */ bcs g(jnf jnf2) {
        return jnf2.Ud;
    }

    static /* synthetic */ kca a(jnf jnf2, kca kca2) {
        jnf2.jLd = kca2;
        return jnf2.jLd;
    }

    static /* synthetic */ ljj bSE() {
        return bbT;
    }

    static /* synthetic */ bcs h(jnf jnf2) {
        return jnf2.Ud;
    }

    static /* synthetic */ bcs i(jnf jnf2) {
        return jnf2.Ud;
    }

    static /* synthetic */ bcs j(jnf jnf2) {
        return jnf2.Ud;
    }

    static {
        bbT = new ljj(eab.eRi);
        bbU = new ljj(eab.eRj, true);
    }
}

