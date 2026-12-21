// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class blq {
    protected static final xr bK = xr.Xf;
    private final dsu JP;
    private final kki fq;
    private final kki cDq;
    private final SFRectangle cDr = new SFRectangle();
    private final SFRectangle cDs = new SFRectangle();
    private final SFRectangle SB = new SFRectangle(0, 0, 800, 600);
    private final eys cDt = new eys();
    private final eys cDu = new eys();
    private final eys Sx = new eys();
    private final eys Sz = new eys();
    private final eys cDv = new eys();
    private final hcz hz = new lms(this);
    private final hcz cDw = new lmv(this);
    private final aps cDx = new lmo(this);
    private final aps cDy = new lmq(this);
    private final aps cDz = new lne(this);
    private final aps cDA = new lnf(this);
    private final aps cDB = new lnb(this);
    private final aps cDC = new lnd(this);
    private final aps cDD = new lna(this);
    private final aps cDE = new gkm(this);
    private final aps cDF = new gkj(this);
    private final aps cDG = new gkg(this);
    private SFGUID cDH;
    private boolean cDI;
    private SFApplicationWindow$WindowState cDJ = SFApplicationWindow$WindowState.WINDOWED;
    private boolean bBf;
    private boolean cDK;
    private boolean cDL;
    private boolean cDM;
    private boolean cDN;
    private boolean cDO;
    private gdn cDP;
    private int cDQ;
    private boolean cDR = false;
    private int cDS;
    private boolean cDT;

    public blq(dsu dsu2, kki kki2, kki kki3) {
        this.JP = dsu2;
        this.fq = kki2;
        this.cDq = kki3;
        this.cDq.dIH.a(true, hjl.class, this.cDx);
        this.cDq.dIH.a(true, evr.class, this.cDy);
        this.cDq.dIH.b(true, evd.class, this.cDz);
        this.cDq.dIH.b(true, flm.class, this.cDz);
        this.cDq.dIH.a(true, koh.class, this.cDA);
        this.cDq.dIH.a(true, lko.class, this.cDB);
        this.cDq.dIH.a(true, sa.class, this.cDC);
        this.cDq.dIH.a(true, iid.class, this.cDD);
        this.cDq.dIH.a(true, fgb.class, this.cDE);
        this.cDq.dIH.a(true, jpm.class, this.cDF);
        this.cDq.dIH.a(true, loi.class, this.cDG);
        gsv gsv2 = aya.c(this.cDq.kyT);
        ((aya)gsv2).a(SFGUID.DUMMY_GUID);
        ((aya)gsv2).gx(0);
        ((aya)gsv2).gw(127);
        this.cDq.kyU.l(gsv2);
        gsv2 = gns.k(this.cDq.kyT);
        ((gns)gsv2).wM(255);
        this.cDq.kyU.l(gsv2);
        this.aD(true);
        this.Sl();
    }

    public final void dispose() {
        this.aD(false);
        assert (this.cDt.isEmpty());
        assert (this.cDu.isEmpty());
        assert (this.Sx.isEmpty());
        assert (this.Sz.isEmpty());
        assert (this.cDv.isEmpty());
    }

    public final SFApplicationWindow$WindowState Sc() {
        return this.cDJ;
    }

    public final boolean Sd() {
        return this.cDI;
    }

    public final SFRectangle Se() {
        return new SFRectangle(this.SB);
    }

    public final void setTitle(String string) {
        ldj ldj2 = ldj.q(this.cDq.kyT);
        ldj2.setTitle(string);
        this.cDq.kyU.l(ldj2);
    }

    public final void c(gdn gdn2) {
        if (gdn2 == this.cDP) {
            return;
        }
        this.cDP = gdn2;
        this.Sr();
    }

    public final gve Sf() {
        return this.cDv;
    }

    public final gve Sg() {
        return this.cDt;
    }

    public final gve Sh() {
        return this.cDu;
    }

    public final gve Si() {
        return this.Sx;
    }

    public final gve Sj() {
        return this.Sz;
    }

    public final void cN(boolean bl2) {
        if (bl2 == this.bBf) {
            return;
        }
        this.bBf = bl2;
        this.Sm();
    }

    public final void cO(boolean bl2) {
        if (bl2 == this.cDK) {
            return;
        }
        this.cDK = bl2;
        this.Sn();
    }

    public final boolean Og() {
        return this.cDK;
    }

    public final void cP(boolean bl2) {
        if (bl2 == this.cDL) {
            return;
        }
        this.cDL = bl2;
        this.So();
    }

    public final void df(boolean bl2) {
        if (bl2 == this.cDM) {
            return;
        }
        this.cDM = bl2;
        this.Sq();
    }

    private void Sk() {
        SFRectangle sFRectangle = new SFRectangle(this.cDr.X + this.cDs.X, this.cDr.Y + this.cDs.Y, this.cDs.W, this.cDs.H);
        if (sFRectangle.equals(this.SB)) {
            return;
        }
        this.SB.copyFrom(sFRectangle);
        this.Sx.aKM();
    }

    private void dg(boolean bl2) {
        if (this.cDN) {
            this.cDN = false;
        } else {
            this.cDT = bl2;
            if (!bl2) {
                this.Su();
            }
        }
    }

    private void ip(int n2) {
        assert (kax.Gm(n2));
    }

    private void dh(boolean bl2) {
        assert (kax.nt(bl2));
    }

    private void di(boolean bl2) {
        if (bl2 == this.cDI) {
            return;
        }
        this.cDI = bl2;
        hip.icR = bl2;
        this.cDu.aKM();
        this.fq.kyU.l(bwr.a(this.fq.kyT, this.cDI));
    }

    private void Sl() {
        this.Sq();
        this.fq.kyU.l(gqh.a(this.fq.kyT, this.bBf, this.cDL, this.cDK));
    }

    private void a(SFApplicationWindow$WindowState sFApplicationWindow$WindowState) {
        if (sFApplicationWindow$WindowState == this.cDJ) {
            return;
        }
        this.cDJ = sFApplicationWindow$WindowState;
        this.Sp();
    }

    private void Sm() {
        this.Sl();
        if (this.bBf) {
            crr crr2 = crr.f(this.cDq.kyT);
            crr2.mh(8);
            crr2.dXT = this.SB.W / 2;
            crr2.dXU = this.SB.H / 2;
            this.cDq.kyU.l(crr2);
        }
    }

    private void Sn() {
        this.Sl();
    }

    private void So() {
        this.Sl();
    }

    private final SFInputRouterForDarkfall$WindowState b(SFApplicationWindow$WindowState sFApplicationWindow$WindowState) {
        if (sFApplicationWindow$WindowState == null) {
            return SFInputRouterForDarkfall$WindowState.Windowed;
        }
        switch (sFApplicationWindow$WindowState) {
            case MINIMIZED: {
                return SFInputRouterForDarkfall$WindowState.Minimized;
            }
            case WINDOWED: {
                return SFInputRouterForDarkfall$WindowState.Windowed;
            }
            case FULLSCREEN: {
                return SFInputRouterForDarkfall$WindowState.Fullscreen;
            }
        }
        assert (false);
        return SFInputRouterForDarkfall$WindowState.Windowed;
    }

    private final SFApplicationWindow$WindowState iq(int n2) {
        switch (n2) {
            case 0: {
                return SFApplicationWindow$WindowState.MINIMIZED;
            }
            case 1: {
                return SFApplicationWindow$WindowState.WINDOWED;
            }
            case 2: {
                return SFApplicationWindow$WindowState.FULLSCREEN;
            }
        }
        assert (false);
        return SFApplicationWindow$WindowState.WINDOWED;
    }

    protected void Sp() {
        SFInputRouterForDarkfall$WindowState sFInputRouterForDarkfall$WindowState = this.b(this.cDJ);
        this.fq.kyU.l(dzj.a(this.fq.kyT, sFInputRouterForDarkfall$WindowState));
        this.Sq();
        this.cDt.aKM();
    }

    private void Sq() {
        boolean bl2;
        boolean bl3 = bl2 = this.cDM || !this.bBf || this.cDJ == SFApplicationWindow$WindowState.FULLSCREEN;
        if (bl2 == this.cDO) {
            return;
        }
        this.cDO = bl2;
        this.cDN = true;
        this.dk(this.cDO);
    }

    private void Sr() {
        if (this.cDP != null) {
            int n2;
            switch (this.cDP.hfH) {
                case APPSTARTING: {
                    n2 = 0;
                    break;
                }
                case ARROW: {
                    n2 = 1;
                    break;
                }
                case CROSS: {
                    n2 = 2;
                    break;
                }
                case HAND: {
                    n2 = 3;
                    break;
                }
                case HELP: {
                    n2 = 4;
                    break;
                }
                case IBEAM: {
                    n2 = 5;
                    break;
                }
                case NO: {
                    n2 = 6;
                    break;
                }
                case SIZEALL: {
                    n2 = 7;
                    break;
                }
                case SIZENESW: {
                    n2 = 8;
                    break;
                }
                case SIZENS: {
                    n2 = 9;
                    break;
                }
                case SIZENWSE: {
                    n2 = 10;
                    break;
                }
                case SIZEWE: {
                    n2 = 11;
                    break;
                }
                case UPARROW: {
                    n2 = 12;
                    break;
                }
                case WAIT: {
                    n2 = 13;
                    break;
                }
                default: {
                    assert (false);
                    n2 = 1;
                }
            }
            this.ir(n2);
        }
        this.Ss();
    }

    private void Ss() {
        boolean bl2 = !this.cDL && this.cDP != null;
        this.dj(bl2);
    }

    private void dj(boolean bl2) {
        if (bl2 == this.cDR) {
            return;
        }
        this.cDR = bl2;
        this.is(2);
    }

    private void ir(int n2) {
        if (n2 == this.cDQ) {
            return;
        }
        this.cDQ = n2;
        this.is(4);
    }

    private void dk(boolean bl2) {
        if (bl2 == this.cDT) {
            return;
        }
        this.cDT = bl2;
        this.is(1);
    }

    private void is(int n2) {
        if ((this.cDS & n2) != 0) {
            return;
        }
        this.cDS |= n2;
        this.St();
    }

    private void St() {
        this.JP.a(this.cDw);
    }

    private void Su() {
        this.cDv.aKM();
    }

    private void aD(boolean bl2) {
        this.JP.aun().a(bl2, this.hz);
    }

    static /* synthetic */ int a(blq blq2) {
        return blq2.cDS;
    }

    static /* synthetic */ kki b(blq blq2) {
        return blq2.cDq;
    }

    static /* synthetic */ boolean c(blq blq2) {
        return blq2.cDO;
    }

    static /* synthetic */ int d(blq blq2) {
        return blq2.cDQ;
    }

    static /* synthetic */ boolean e(blq blq2) {
        return blq2.cDR;
    }

    static /* synthetic */ int a(blq blq2, int n2) {
        blq2.cDS = n2;
        return blq2.cDS;
    }

    static /* synthetic */ void a(blq blq2, boolean bl2) {
        blq2.dg(bl2);
    }

    static /* synthetic */ void b(blq blq2, int n2) {
        blq2.ip(n2);
    }

    static /* synthetic */ void b(blq blq2, boolean bl2) {
        blq2.dh(bl2);
    }

    static /* synthetic */ void c(blq blq2, boolean bl2) {
        blq2.di(bl2);
    }

    static /* synthetic */ SFApplicationWindow$WindowState c(blq blq2, int n2) {
        return blq2.iq(n2);
    }

    static /* synthetic */ void a(blq blq2, SFApplicationWindow$WindowState windowState) {
        blq2.a(windowState);
    }

    static /* synthetic */ SFApplicationWindow$WindowState f(blq blq2) {
        return blq2.cDJ;
    }

    static /* synthetic */ SFRectangle g(blq blq2) {
        return blq2.cDs;
    }

    static /* synthetic */ SFRectangle h(blq blq2) {
        return blq2.cDr;
    }

    static /* synthetic */ void i(blq blq2) {
        blq2.Sk();
    }

    static /* synthetic */ SFGUID a(blq blq2, SFGUID sFGUID) {
        blq2.cDH = sFGUID;
        return blq2.cDH;
    }

    static /* synthetic */ SFGUID j(blq blq2) {
        return blq2.cDH;
    }

    static /* synthetic */ eys k(blq blq2) {
        return blq2.Sz;
    }
}

