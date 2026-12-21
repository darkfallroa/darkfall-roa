// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;

public abstract class kfp {
    public static final xr bK = xr.Xf;
    private final fxg kkJ;
    private final eys pw = new eys();
    public final hcz koX = new chc(this);
    public final hcz koY = new chj(this);
    public final hcz koZ = new chi(this);
    public final hcz kpa = new chh(this);
    private final lff kpb = new lff(this, SFScrollMode.LINE, SFDirection1D.BACKWARD, false);
    private final lff kpc = new lff(this, SFScrollMode.LINE, SFDirection1D.BACKWARD, true);
    private final lff kpd = new lff(this, SFScrollMode.LINE, SFDirection1D.FORWARD, false);
    private final lff kpe = new lff(this, SFScrollMode.LINE, SFDirection1D.FORWARD, true);
    private final lff kpf = new lff(this, SFScrollMode.PAGE, SFDirection1D.BACKWARD, false);
    private final lff kpg = new lff(this, SFScrollMode.PAGE, SFDirection1D.BACKWARD, true);
    private final lff kph = new lff(this, SFScrollMode.PAGE, SFDirection1D.FORWARD, false);
    private final lff kpi = new lff(this, SFScrollMode.PAGE, SFDirection1D.FORWARD, true);
    private final lff kpj = new lff(this, SFScrollMode.END, SFDirection1D.BACKWARD, false);
    private final lff kpk = new lff(this, SFScrollMode.END, SFDirection1D.BACKWARD, true);
    private final lff kpl = new lff(this, SFScrollMode.END, SFDirection1D.FORWARD, false);
    private final lff kpm = new lff(this, SFScrollMode.END, SFDirection1D.FORWARD, true);
    private final kii fxj = new chg(this);
    private boolean bO;
    private aue kpn;

    public kfp(fxg fxg2) {
        this.kkJ = fxg2;
        this.bO = true;
        this.k(true);
        if (this.XI() != 0) {
            this.Dm();
        }
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final void a(boolean bl2, aue aue2) {
        if (bl2) {
            assert (this.kpn == null);
            this.kpn = aue2;
        } else assert (aue2 == this.kpn);
        this.nD(bl2);
        if (bl2) {
            if (this.kpn.isInitialized()) {
                this.kpn.refresh();
            }
        } else {
            this.kpn = null;
        }
    }

    public final boolean nB(boolean bl2) {
        return this.bC(bl2);
    }

    public void N(int n2, boolean bl2) {
        this.e(n2, bl2);
    }

    public final gve bXk() {
        return this.pw;
    }

    public final boolean Hd(int n2) {
        assert (n2 >= 0 && n2 < this.XI());
        return this.fJ(n2);
    }

    public final boolean nC(boolean bl2) {
        return this.bB(bl2);
    }

    public final int bZo() {
        return this.Dn();
    }

    public final int He(int n2) {
        return this.fK(n2);
    }

    public final int bZp() {
        return this.Do();
    }

    protected void ah() {
        assert (this.bO);
        this.k(false);
        this.bO = false;
    }

    protected abstract void Dm();

    protected abstract boolean fJ(int var1);

    protected abstract boolean e(int var1, boolean var2);

    protected abstract boolean bB(boolean var1);

    protected abstract boolean bC(boolean var1);

    protected void zO() {
        this.bZr();
        this.pw.aKM();
        if (this.kpn != null) {
            this.kpn.refresh();
        }
    }

    protected abstract int Dn();

    protected abstract int fK(int var1);

    protected abstract int Do();

    protected final int XI() {
        return this.kkJ.getSize();
    }

    private void bZq() {
        SFPoint sFPoint = this.kpn.aFW();
        SFPoint sFPoint2 = this.kpn.p(sFPoint = sFPoint.newConfined(this.kpn.Se()));
        if (sFPoint2 == null) {
            return;
        }
        this.N(sFPoint2.Y, this.kpn.fvt.bsU());
    }

    private void bZr() {
        int n2;
        if (this.kpn != null && !this.kpn.fvt.btm() && (n2 = this.bZp()) != -1) {
            this.kpn.fY(n2);
        }
    }

    private void nD(boolean bl2) {
        this.kpn.aFO().a(bl2, this.koX);
        this.kpn.aFR().a(bl2, this.koY);
        this.kpn.aFT().a(bl2, this.koZ);
        this.kpn.a(bl2, this.kpb, 38, SFKeyModifier.SetOfNone);
        this.kpn.a(bl2, this.kpc, 38, SFKeyModifier.SetOfShift);
        this.kpn.a(bl2, this.kpd, 40, SFKeyModifier.SetOfNone);
        this.kpn.a(bl2, this.kpe, 40, SFKeyModifier.SetOfShift);
        this.kpn.a(bl2, this.kpf, 33, SFKeyModifier.SetOfNone);
        this.kpn.a(bl2, this.kpg, 33, SFKeyModifier.SetOfShift);
        this.kpn.a(bl2, this.kph, 34, SFKeyModifier.SetOfNone);
        this.kpn.a(bl2, this.kpi, 34, SFKeyModifier.SetOfShift);
        this.kpn.a(bl2, this.kpj, 33, SFKeyModifier.SetOfCtrl);
        this.kpn.a(bl2, this.kpk, 33, SFKeyModifier.SetOfShiftCtrl);
        this.kpn.a(bl2, this.kpl, 34, SFKeyModifier.SetOfCtrl);
        this.kpn.a(bl2, this.kpm, 34, SFKeyModifier.SetOfShiftCtrl);
        this.kpn.a(bl2, this.fxj, 65, SFKeyModifier.SetOfCtrl);
    }

    private void k(boolean bl2) {
        this.kkJ.mo().a(bl2, this.kpa);
    }

    static /* synthetic */ aue a(kfp kfp2) {
        return kfp2.kpn;
    }

    static /* synthetic */ void b(kfp kfp2) {
        kfp2.bZq();
    }

    static /* synthetic */ void c(kfp kfp2) {
        kfp2.bZr();
    }
}

