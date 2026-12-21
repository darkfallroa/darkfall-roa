// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class qyi
extends kay {
    protected static final int ckbk = 10;
    protected static final int ckbl = 2;
    protected static final SFColorRGBA ckbm = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    public static final int ctmj = 5;
    public static final int ctmk = 5;
    public static final int ctml = 5;
    public static final int ctmm = 5;
    protected static final SFColorRGBA ckbn = sjj.cwbt;
    protected final SFGuiDarkfall ckbo;
    private final kvo ckbp;
    private final SFComponentBorder ctmn;
    protected final List ckbr = new ArrayList();
    private static final List ctmo = new ArrayList();
    private final ndk ctmp = new rzo(this);
    public static final float ctmq = 0.8f;
    public static final float ctmr = 2.0f;
    private static final int ctms = 12;
    private static final nkh ctmt = new nkh(16, 16, "gui/button/resize_grip.dds", true, true);
    private static final SFColorRGBA ctmu = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.9f);
    private kvo ctmv;
    private boolean ctmw = false;
    private float Scale = 1.0f;
    qxr ctmx;

    public static void aaa(kvo kvo2, int n, int n2) {
        kvo2.aaj(5, 5, Math.max(1, n - 5 - 5), Math.max(1, n2 - 5 - 5));
    }

    public static boolean fod(int n) {
        for (qyi qyi2 : ctmo) {
            if (qyi2.ovj() == null || qyi2.ovr() || !qyi2.ovz()) continue;
            return qyi2.ddz(n);
        }
        return false;
    }

    public void cnd() {
        super.cnd();
        if (!ctmo.contains((Object)this)) {
            ctmo.add(this);
        }
        this.ckbo.mgb().aaa(true, (ndm)this.ctmp);
        qxr.crqb.aaa(true, (ndm)this.ctmp);
    }

    public void cne() {
        this.ckbo.mgb().aaa(false, (ndm)this.ctmp);
        qxr.crqb.aaa(false, (ndm)this.ctmp);
        ctmo.remove((Object)this);
        super.cne();
    }

    protected qyi(SFGuiDarkfall sFGuiDarkfall, String string, int n) {
        super((kbr)((Object)sFGuiDarkfall), string, SFPoint.ZERO, new SFSize(n, 60));
        this.ckbo = sFGuiDarkfall;
        this.ckbp = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(n, 60), sFGuiDarkfall.awtk.awmg);
        this.ckbp.abw(ckbm);
        this.aal(this.ckbp);
        this.ctmn = new SFComponentBorder((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(n, 60), sFGuiDarkfall.axcr);
        this.aal((SFComponent)this.ctmn);
    }

    protected abstract int vxu();

    public abstract int vxv();

    public void vxw() {
    }

    public final int vxx() {
        for (SFComponent sFComponent : this.ckbr) {
            sFComponent.ous();
        }
        this.ckbr.clear();
        int n = this.vxu() + 10;
        this.aak(new SFSize(this.vxv(), n));
        qyi.aaa(this.ckbp, this.vxv(), n);
        this.ctmn.aak(new SFSize(this.vxv(), n));
        if (this.ctmn.ovj() == null) {
            this.aal((SFComponent)this.ctmn);
        }
        this.fog(n);
        return n;
    }

    protected boolean ydl() {
        return false;
    }

    protected int ydm() {
        return this.vxv();
    }

    protected float foe(int n) {
        return (float)n / (float)this.ydm();
    }

    protected void bgw(float f) {
    }

    protected void ydn() {
    }

    protected final float ydo() {
        return this.Scale;
    }

    protected final int fof(int n) {
        return Math.round((float)n * this.Scale);
    }

    protected final kbp aai(kbp kbp2) {
        int n = Math.max(5, Math.round((float)kbp2.axkb * this.Scale));
        return n == kbp2.axkb ? kbp2 : new kbp(kbp2.axka, n, kbp2.axkc, kbp2.axkd);
    }

    public void lyq() {
        if (this.ydp()) {
            return;
        }
        super.lyq();
    }

    private boolean bgx(float f) {
        f = Math.max(0.8f, Math.min(2.0f, f));
        if ((f = (float)Math.round(f * 20.0f) / 20.0f) == this.Scale) {
            return false;
        }
        this.Scale = f;
        this.bgw(f);
        return true;
    }

    private void fog(int n) {
        if (!this.ydl()) {
            return;
        }
        if (this.ctmv == null) {
            this.ctmv = new kvo((kbr)((Object)this.ckbo), null, SFPoint.ZERO, new SFSize(12, 12), ctmt);
        }
        if (this.ctmv.ovj() == null) {
            this.aal(this.ctmv);
        }
        int n2 = 2;
        this.ctmv.aaj(this.vxv() - 12 - 5, n - 12 - 5, 12, 12);
        this.ctmv.ovx();
    }

    protected final boolean ydp() {
        if (this.ctmv == null || this.ctmv.ovj() == null || !this.ctmv.ovz()) {
            return false;
        }
        this.ctmw = true;
        this.oxc();
        return true;
    }

    public void lxy() {
        if (this.ctmw) {
            int n = SFDarkfallConfig.sab() - this.ovn();
            int n2 = Math.min(this.ckbo.pah().X - this.ovn(), n);
            if (this.bgx(this.foe(n2))) {
                this.vxx();
                if (this.ctmx != null) {
                    this.aaa(this.ctmx);
                }
            }
            return;
        }
        super.lxy();
    }

    public void lxz() {
        if (this.ctmw) {
            this.ctmw = false;
            this.oxd();
            if (this.ctmx != null) {
                this.ctmx.bgl(this.Scale);
            }
            this.ydn();
            return;
        }
        super.lxz();
    }

    public void mgl() {
        if (this.ctmw) {
            this.ctmw = false;
            if (this.ctmx != null) {
                this.ctmx.bgl(this.Scale);
            }
            this.ydn();
        }
        super.mgl();
    }

    public SFCursor mpq() {
        if (this.ctmw || this.ctmv != null && this.ctmv.ovj() != null && this.ctmv.ovz()) {
            return this.ckbo.axkt;
        }
        return super.mpq();
    }

    public final void aaa(qxr qxr2) {
        boolean bl;
        this.ctmx = qxr2;
        if (this.ydl() && !this.ctmw && this.bgx(qxr2.xwa()) && this.ovj() != null) {
            this.vxx();
        }
        if (this.ctmv != null) {
            this.ctmv.abw(qxr2.adi(ctmu));
        }
        this.ckbp.bew(!(bl = qxr2.aap(this.ckbo)));
        this.ckbp.abw(qxr2.adi(ckbm));
        this.ctmn.bew(!bl);
        this.ctmn.adf(qxr2.adi(SFColorRGBA.BRIGHT_WHITE));
    }
}

