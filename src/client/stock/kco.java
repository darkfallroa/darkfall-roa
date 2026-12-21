// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFScrollMode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;

public abstract class kco {
    public static final hhq axox = hhq.akxy;
    private final lgs axoy;
    private final nfo axoz = new nfo();
    public final ndk axpa = new kcp(this);
    public final ndk axpb = new kcq(this);
    public final ndk axpc = new kcr(this);
    public final ndk axpd = new kcs(this);
    private final kcu axpe = new kcu(this, SFScrollMode.LINE, SFDirection1D.BACKWARD, false);
    private final kcu axpf = new kcu(this, SFScrollMode.LINE, SFDirection1D.BACKWARD, true);
    private final kcu axpg = new kcu(this, SFScrollMode.LINE, SFDirection1D.FORWARD, false);
    private final kcu axph = new kcu(this, SFScrollMode.LINE, SFDirection1D.FORWARD, true);
    private final kcu axpi = new kcu(this, SFScrollMode.PAGE, SFDirection1D.BACKWARD, false);
    private final kcu axpj = new kcu(this, SFScrollMode.PAGE, SFDirection1D.BACKWARD, true);
    private final kcu axpk = new kcu(this, SFScrollMode.PAGE, SFDirection1D.FORWARD, false);
    private final kcu axpl = new kcu(this, SFScrollMode.PAGE, SFDirection1D.FORWARD, true);
    private final kcu axpm = new kcu(this, SFScrollMode.END, SFDirection1D.BACKWARD, false);
    private final kcu axpn = new kcu(this, SFScrollMode.END, SFDirection1D.BACKWARD, true);
    private final kcu axpo = new kcu(this, SFScrollMode.END, SFDirection1D.FORWARD, false);
    private final kcu axpp = new kcu(this, SFScrollMode.END, SFDirection1D.FORWARD, true);
    private final ndn axpq = new kct(this);
    private boolean amkw;
    krd axpr;

    public kco(lgs lgs2) {
        this.axoy = lgs2;
        this.amkw = true;
        this.bat(true);
        if (this.pbx() != 0) {
            this.pbt();
        }
    }

    public final void pbp() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final void aaa(boolean bl, krd krd2) {
        if (bl) {
            assert (this.axpr == null);
            this.axpr = krd2;
        } else assert (krd2 == this.axpr);
        this.bfk(bl);
        if (bl) {
            if (this.axpr.ouu()) {
                this.axpr.psm();
            }
        } else {
            this.axpr = null;
        }
    }

    public final boolean bfg(boolean bl) {
        return this.bfj(bl);
    }

    public void abi(int n, boolean bl) {
        this.abj(n, bl);
    }

    public final ndi pbq() {
        return this.axoz;
    }

    public final boolean deh(int n) {
        assert (n >= 0 && n < this.pbx());
        return this.dej(n);
    }

    public final boolean bfh(boolean bl) {
        return this.bfi(bl);
    }

    public final int pbr() {
        return this.pbv();
    }

    public final int dei(int n) {
        return this.dek(n);
    }

    public final int pbs() {
        return this.pbw();
    }

    protected void lxh() {
        assert (this.amkw);
        this.bat(false);
        this.amkw = false;
    }

    protected abstract void pbt();

    protected abstract boolean dej(int var1);

    protected abstract boolean abj(int var1, boolean var2);

    protected abstract boolean bfi(boolean var1);

    protected abstract boolean bfj(boolean var1);

    protected void pbu() {
        this.pbz();
        this.axoz.say();
        if (this.axpr != null) {
            this.axpr.psm();
        }
    }

    protected abstract int pbv();

    protected abstract int dek(int var1);

    protected abstract int pbw();

    protected final int pbx() {
        return this.axoy.getSize();
    }

    void pby() {
        SFPoint sFPoint = this.axpr.ovk();
        SFPoint sFPoint2 = this.axpr.aby(sFPoint = sFPoint.newConfined(this.axpr.ovw()));
        if (sFPoint2 == null) {
            return;
        }
        this.abi(sFPoint2.Y, this.axpr.axfv.ozc());
    }

    void pbz() {
        int n;
        if (this.axpr != null && !this.axpr.axfv.pad() && (n = this.pbs()) != -1) {
            this.axpr.dgm(n);
        }
    }

    private void bfk(boolean bl) {
        this.axpr.oux().aaa(bl, this.axpa);
        this.axpr.ova().aaa(bl, this.axpb);
        this.axpr.ove().aaa(bl, this.axpc);
        this.axpr.ovb().aaa(bl, this.axpb);
        this.axpr.aaa(bl, this.axpe, 38, SFKeyModifier.SetOfNone);
        this.axpr.aaa(bl, this.axpf, 38, SFKeyModifier.SetOfShift);
        this.axpr.aaa(bl, this.axpg, 40, SFKeyModifier.SetOfNone);
        this.axpr.aaa(bl, this.axph, 40, SFKeyModifier.SetOfShift);
        this.axpr.aaa(bl, this.axpi, 33, SFKeyModifier.SetOfNone);
        this.axpr.aaa(bl, this.axpj, 33, SFKeyModifier.SetOfShift);
        this.axpr.aaa(bl, this.axpk, 34, SFKeyModifier.SetOfNone);
        this.axpr.aaa(bl, this.axpl, 34, SFKeyModifier.SetOfShift);
        this.axpr.aaa(bl, this.axpm, 33, SFKeyModifier.SetOfCtrl);
        this.axpr.aaa(bl, this.axpn, 33, SFKeyModifier.SetOfShiftCtrl);
        this.axpr.aaa(bl, this.axpo, 34, SFKeyModifier.SetOfCtrl);
        this.axpr.aaa(bl, this.axpp, 34, SFKeyModifier.SetOfShiftCtrl);
        this.axpr.aaa(bl, this.axpq, 65, SFKeyModifier.SetOfCtrl);
    }

    private void bat(boolean bl) {
        this.axoy.pwk().aaa(bl, this.axpd);
    }
}

