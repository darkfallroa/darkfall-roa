// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class heg
extends an {
    private final att eeQ;
    private final jat hVE;
    private final hkk hVF;
    private final jat hVG;
    private final jat hVH;
    private final List hVI;
    private final hcz hVJ;
    private final hcz hgA = new tw(this);
    private final hcz hVK = new tq(this);
    private final hcz hVL = new tr(this);
    private final hcz hVM = new tt(this);
    private boolean Initialized;
    private int hVN;
    private boolean hVO = true;

    public heg(bcs bcs2, String string, hcz hcz2) {
        this(bcs2, string, hcz2, bcs2.byg.kiq.ang);
    }

    private heg(bcs bcs2, String string, hcz hcz2, SFSize sFSize) {
        super(bcs2, string, bcs2.iqK.Se().getPointToCenter(sFSize), sFSize);
        this.hVI = Arrays.asList(bcs2.byg.kip, bcs2.byg.kiq, bcs2.byg.kir, bcs2.byg.kis, bcs2.byg.kit, bcs2.byg.kiu, bcs2.byg.kiv);
        this.hVJ = hcz2;
        this.eeQ = new att((hnf)bcs2, (String)null, SFPoint.ZERO, null, bcs2.byg.kiq);
        this.c(this.eeQ);
        this.hVE = new jat(this.fvt, null, bcs2.byg.kih, null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kig);
        this.hVE.eB().a(true, this.hgA);
        this.c(this.hVE);
        this.hVG = new jat(this.fvt, null, bcs2.byg.kij, null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kii);
        this.hVG.eB().a(true, this.hVL);
        this.c(this.hVG);
        this.hVH = new jat(this.fvt, null, bcs2.byg.kim, null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kik);
        this.hVH.eB().a(true, this.hVM);
        this.c(this.hVH);
        this.hVF = new hkk(this.fvt, (String)null, bcs2.byg.kio, bcs2.byg.kin.ang, bcs2.gkd, "");
        this.hVF.eB().a(true, this.hVK);
        this.c(this.hVF);
        this.hVN = 0;
        this.refresh();
    }

    public final boolean bpl() {
        return this.hVO;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private void next() {
        if (this.hVN == this.hVI.size() - 1) {
            this.bpn();
        } else {
            ++this.hVN;
        }
        this.refresh();
    }

    private void bpm() {
        if (this.hVN > 0) {
            --this.hVN;
        }
        this.refresh();
    }

    private void refresh() {
        this.eeQ.b((lzk)this.hVI.get(this.hVN));
        this.hVG.pv(this.hVN == 0);
        this.hVH.a(this.hVN == this.hVI.size() - 1 ? this.cM().byg.kil : this.cM().byg.kik);
        this.hVF.ht(this.hVN != 0);
        this.hVF.p(!this.hVO);
    }

    private void bpn() {
        this.hVJ.w();
    }

    private void bpo() {
        this.hVO = !this.hVO;
        this.refresh();
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ boolean a(heg heg2) {
        return heg2.Initialized;
    }

    static /* synthetic */ void b(heg heg2) {
        heg2.bpn();
    }

    static /* synthetic */ void c(heg heg2) {
        heg2.bpo();
    }

    static /* synthetic */ void d(heg heg2) {
        heg2.bpm();
    }

    static /* synthetic */ void e(heg heg2) {
        heg2.next();
    }
}

