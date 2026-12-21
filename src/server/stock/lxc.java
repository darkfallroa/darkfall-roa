// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lxc
extends alc {
    private final att lAh;
    private final att lAi;
    private final att lAj;
    private final att lAk;
    private final hcz lAl = new dwl(this);
    private final hcz lAm = new dwk(this);
    private final hcz lAn = new dwi(this);
    private final hcz lAo = new dwh(this);
    private boolean Initialized;
    private hdz lAp;
    private cew lAq;

    private static final att a(hnf hnf2, String string, SFPoint sFPoint, int n2, int n3, int n4, int n5, String string2) {
        lzk lzk2 = new lzk(n2, n3, n4, n5, string2 + ".dds");
        ebl ebl2 = ayv.dg("texture/dds/" + string2 + "_s.bmp");
        if (ebl2 != null && (n2 != 0 || n3 != 0)) {
            ebl2 = new kng(n2, n3, n4, n5, ebl2);
        }
        return new att(hnf2, string, sFPoint, null, lzk2, ebl2);
    }

    public lxc(bcs bcs2, String string, SFPoint sFPoint) {
        super(bcs2, string, sFPoint, SFSize.llm);
        int n2 = 0;
        this.lAh = lxc.a(bcs2, null, new SFPoint(7, n2), 0, 0, 32, 4, "gui/border/hotbar/dongle_hinge");
        this.c(this.lAh);
        this.lAi = lxc.a(bcs2, null, new SFPoint(0, n2 += this.lAh.getHeight()), 1, 0, 46, 47, "gui/border/hotbar/dongle_skill");
        this.c(this.lAi);
        this.lAj = lxc.a(bcs2, null, new SFPoint(0, n2 += this.lAi.getHeight()), 1, 2, 46, 48, "gui/hotbar/dongle_item_sheathed");
        this.c(this.lAj);
        this.lAk = new att(bcs2, null, this.lAj.aFX().newAdded(7, 0), new SFSize(35, 35), lzk.lEn, ayv.dg("texture/dds/dongle_item_sheathed_s.bmp"));
        this.c(this.lAk);
        this.aJ(this.lAj.getWidth(), n2 += this.lAj.getHeight());
        this.crJ();
        this.crH();
        this.crI();
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        this.lAh.b(sFColorRGBA);
        this.lAi.b(sFColorRGBA);
        this.lAj.b(sFColorRGBA);
        this.lAk.b(sFColorRGBA);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.lAp != null) {
            this.lAp.stop();
            this.lAp = null;
        }
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        eqi eqi2 = this.a(this.aFW(), eqi.class);
        if (eqi2 != null && eqi2 == this.lAq) {
            this.O(null);
            return;
        }
        super.cK();
    }

    @Override
    protected void G() {
        super.G();
        this.cM().bzP.aGP().aBZ();
    }

    @Override
    protected gdn eF() {
        return this.fvt.iqD;
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (!super.e(n2, n3)) {
            return false;
        }
        for (eqi eqi2 : this.yk()) {
            int n4;
            int n5;
            if (!eqi2.contains(n5 = eqi2.a(this, SFDimension.HORIZONTAL, n2), n4 = eqi2.a(this, SFDimension.VERTICAL, n3))) continue;
            return true;
        }
        return false;
    }

    private void crG() {
        gft gft2 = this.cN().aHN.bFC();
        if (gft2 != null) {
            SFPoint sFPoint = this.lAq.aGe().getCenterPoint();
            sFPoint = this.fvt.iqK.b(this, sFPoint);
            sFPoint = new SFPoint(sFPoint.X + 10, sFPoint.Y - 45);
            this.O(sFPoint);
            if (this.lAp != null) {
                this.lAp.stop();
                this.lAp = null;
            }
            this.lAp = new hdz(this.fvt.cvq, false);
            this.lAp.aM(this.cM().bAJ.sG().getValue());
            this.lAp.bpa().a(true, this.lAo);
            return;
        }
    }

    private void O(SFPoint sFPoint) {
        LinkedList<az> linkedList = new LinkedList<az>();
        lzk lzk2 = null;
        gft gft2 = this.cN().aHN.bFC();
        if (gft2 != null) {
            this.cM().a(gft2, gft2.hWb, linkedList);
            lzk2 = gft2.hWb.kS();
        } else {
            linkedList.add(new az(this.cM().kEC, eab.eVi.h()));
            linkedList.add(new az(this.cM().dEE, eab.eVj.h()));
        }
        this.fvt.a(sFPoint, lzk2, linkedList);
    }

    private void crH() {
        clk clk2 = this.cN().aHN.chR();
        if (clk2 == null) {
            this.lAk.b(lzk.lEn);
        } else {
            this.lAk.b(clk2.agc().kS());
            float f2 = 0.5625f;
            this.lAk.d(f2, f2);
        }
    }

    private void crI() {
        boolean bl2 = this.cN().aHN.chS();
        this.lAj.b(bl2 ? this.cM().byg.kbx : this.cM().byg.kbw);
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private amh cN() {
        return this.cM().cN();
    }

    private void crJ() {
        gft gft2 = this.cN().aHN.bFC();
        if (this.lAq != null && gft2 != this.lAq.fgo) {
            this.lAq.remove();
            this.lAq = null;
        }
        if (gft2 != null && this.lAq == null) {
            SFPoint sFPoint = this.lAi.aFX();
            this.lAq = new cew(this.cM(), (String)null, new SFPoint(sFPoint.X + 7, sFPoint.Y + 11), gft2.bdD(), gft2, false, false);
            this.c(this.lAq);
        }
    }

    private void k(boolean bl2) {
        this.cN().aHN.chw().a(bl2, this.lAn);
        this.cN().aHN.chO().a(bl2, this.lAl);
        this.cN().aHN.chQ().a(bl2, this.lAm);
    }

    static /* synthetic */ void a(lxc lxc2) {
        lxc2.crH();
    }

    static /* synthetic */ void b(lxc lxc2) {
        lxc2.crI();
    }

    static /* synthetic */ void c(lxc lxc2) {
        lxc2.crJ();
    }

    static /* synthetic */ void d(lxc lxc2) {
        lxc2.crG();
    }

    static /* synthetic */ boolean e(lxc lxc2) {
        return lxc2.Initialized;
    }

    static /* synthetic */ hcz f(lxc lxc2) {
        return lxc2.lAo;
    }

    static /* synthetic */ hdz g(lxc lxc2) {
        return lxc2.lAp;
    }

    static /* synthetic */ hdz a(lxc lxc2, hdz hdz2) {
        lxc2.lAp = hdz2;
        return lxc2.lAp;
    }
}

