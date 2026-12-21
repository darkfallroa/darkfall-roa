// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class eap
extends alc {
    public final kxi fcd;
    public final hcj fce;
    public final isv fcf;
    private final int fcg;
    private SFRectangle fch;
    private SFRectangle fci;
    private int fcj = -1;
    private String fck = null;
    private String[] fcl = null;
    private final kii fcm = new fjb(this);
    private final kii fcn = new fkl(this);
    private final kii fco = new fkj(this);
    private final kii fcp = new fko(this);
    private final kii fcq = new fkm(this);
    private final kii fcr = new fkf(this);
    private final kii fcs = new fke(this);
    private final kii fct = new fki(this);
    private final kii fcu = new fkh(this);

    public eap(kxi kxi2, SFPoint sFPoint, SFSize sFSize) {
        super(kxi2.ffv.aK, null, sFPoint, sFSize);
        this.fcl = kxi2.ffv.aK.cN().zF();
        this.fcd = kxi2;
        int n2 = ecv.ffh.H;
        this.fcg = n2 + this.fcd.ffv.aK.kEq.Tq.ewK.Tl.bIv() + this.fcd.ffv.aK.kEq.Tq.ewK.Tl.bIx();
        SFRectangle sFRectangle = this.azp();
        this.fce = new hcj(this.fcd, sFRectangle.getLocation(), sFRectangle.getSize());
        sFRectangle = this.azo();
        this.fcf = new isv(this.fcd, sFRectangle.getLocation(), sFRectangle.getSize());
        this.c(this.fce);
        this.c(this.fcf);
        this.gD(true);
    }

    private void gD(boolean bl2) {
        this.fcf.a(bl2, this.fcn, 27, SFKeyModifier.SetOfNone);
        this.fcf.a(bl2, this.fcm, 13, SFKeyModifier.SetOfNone);
        this.fcf.a(bl2, this.fcs, 40, SFKeyModifier.SetOfNone);
        this.fcf.a(bl2, this.fct, 38, SFKeyModifier.SetOfNone);
        this.fcf.a(bl2, this.fco, 9, SFKeyModifier.SetOfNone);
        this.fcf.a(bl2, this.fcp, 9, SFKeyModifier.SetOfShift);
        this.fcf.a(bl2, this.fcr, 9, SFKeyModifier.SetOfCtrl);
        this.fcf.a(bl2, this.fcq, 9, SFKeyModifier.SetOfShiftCtrl);
        this.fcf.a(bl2, this.fcu, 87, SFKeyModifier.SetOfCtrl);
        this.fcf.a(bl2, this.fcu, 115, SFKeyModifier.SetOfCtrl);
    }

    private SFRectangle azo() {
        if (this.fch == null) {
            this.fch = new SFRectangle();
            this.fch.X = 0;
            this.fch.H = this.fcg;
        }
        this.fch.W = this.getWidth();
        this.fch.Y = this.getHeight() - this.fcg;
        return this.fch;
    }

    private SFRectangle azp() {
        if (this.fci == null) {
            this.fci = new SFRectangle();
            this.fci.X = 0;
            this.fci.Y = 0;
        }
        this.fci.W = this.getWidth();
        this.fci.H = this.getHeight() - this.fcg;
        return this.fci;
    }

    public void azq() {
        this.fce.azq();
    }

    public void d(ecy ecy2) {
        this.fce.d(ecy2);
    }

    @Override
    protected void cL() {
        super.cL();
        this.fce.e(this.azp().getSize());
        this.fcf.j(this.azo());
    }

    @Override
    protected void G() {
        super.G();
        if (!this.fvt.btn() && !this.fcf.isFocusOwner()) {
            this.D(true);
        }
    }

    public void D(boolean bl2) {
        if (bl2) {
            this.fcf.aGt();
        } else {
            this.fce.aGt();
        }
    }

    @Override
    protected void H() {
        super.H();
        if (this.isFocusOwner()) {
            this.fcd.cii();
        }
    }

    @Override
    protected void A() {
        super.A();
        this.azq();
    }

    @Override
    protected void B() {
        this.gD(false);
        super.B();
    }

    private void azr() {
        this.fcd.Iu(this.fcd.cih()).aAN();
    }

    private boolean azs() {
        String string = this.fcf.Dq();
        if (!string.isEmpty()) {
            this.fcd.kPa.oi(string);
            this.fcd.kPa.bIE();
        }
        this.fcf.om("");
        this.fcd.rd(string);
        if (this.fcd.ffv.aK.IY()) {
            this.D(!this.fcd.ffv.hj.bzp());
        } else {
            this.D(!this.fcd.ffv.hj.bzo());
        }
        return true;
    }

    private boolean azt() {
        this.D(false);
        return true;
    }

    private void pK(int n2) {
        int n3;
        String string = this.fcf.Dq();
        if (string.isEmpty()) {
            string = "/";
        } else if (!string.startsWith("/")) {
            return;
        }
        string = string.substring(1);
        if (string.length() > 1 && string.charAt(string.length() - 1) == ' ') {
            string = string.substring(0, string.length() - 1);
        }
        if (this.fcj >= 0 && !string.equals(this.fcl[this.fcj])) {
            this.fcj = -1;
            this.fck = null;
        }
        if (this.fck == null) {
            this.fck = string;
            n3 = n2 < 0 ? this.fcl.length - 1 : 0;
            this.fcj = n3;
        } else {
            n3 = this.fcj;
            this.fcj += n2 < 0 ? -1 : 1;
        }
        if (this.fcj >= this.fcl.length) {
            this.fcj = 0;
        } else if (this.fcj < 0) {
            this.fcj = this.fcl.length - 1;
        }
        while (!this.fcl[this.fcj].startsWith(this.fck)) {
            this.fcj += n2 < 0 ? -1 : 1;
            if (this.fcj >= this.fcl.length) {
                this.fcj = 0;
            } else if (this.fcj < 0) {
                this.fcj = this.fcl.length - 1;
            }
            if (this.fcj != n3) continue;
            return;
        }
        this.fcf.om("/" + this.fcl[this.fcj] + " ");
        this.fcf.setCaretPosition(this.fcf.Dq().length());
    }

    private boolean azu() {
        this.pK(1);
        return true;
    }

    private boolean azv() {
        this.pK(-1);
        return true;
    }

    private boolean azw() {
        this.fce.boi();
        return true;
    }

    private boolean azx() {
        this.fce.boh();
        return true;
    }

    private boolean azy() {
        String string = this.fcf.Dq();
        this.fcd.kPa.oi(string);
        this.fcf.om(this.fcd.kPa.DH(1));
        this.fcf.setCaretPosition(this.fcf.Dq().length());
        return true;
    }

    private boolean azz() {
        String string = this.fcf.Dq();
        this.fcd.kPa.oi(string);
        this.fcf.om(this.fcd.kPa.DH(-1));
        this.fcf.setCaretPosition(this.fcf.Dq().length());
        return true;
    }

    static /* synthetic */ boolean a(eap eap2) {
        return eap2.azs();
    }

    static /* synthetic */ boolean b(eap eap2) {
        return eap2.azt();
    }

    static /* synthetic */ boolean c(eap eap2) {
        return eap2.azu();
    }

    static /* synthetic */ boolean d(eap eap2) {
        return eap2.azv();
    }

    static /* synthetic */ boolean e(eap eap2) {
        return eap2.azw();
    }

    static /* synthetic */ boolean f(eap eap2) {
        return eap2.azx();
    }

    static /* synthetic */ boolean g(eap eap2) {
        return eap2.azy();
    }

    static /* synthetic */ boolean h(eap eap2) {
        return eap2.azz();
    }

    static /* synthetic */ void i(eap eap2) {
        eap2.azr();
    }
}

