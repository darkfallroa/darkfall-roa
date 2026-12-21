// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class gdf
extends ifx {
    private static SFSize boY = new SFSize(4, 4);
    private static SFSize VW = new SFSize(64, 28);
    private final kga hfu;
    private final ids hfv;
    private final gh hfw;
    private final gh dBW;
    private final cvv oz;
    private final lba hfx;
    private boolean Initialized;
    private eqi hfy;
    private kca hfz;
    private kca hfA;
    private final kii bjK = new jfx(this);
    private final hcz hfB = new jfv(this);
    private final hcz hfC = new jgc(this);
    private final hcz hfD = new jgb(this);

    public gdf(kns kns2, String string, SFPoint sFPoint, SFSize sFSize, kga kga2, hcz hcz2) {
        super(kns2, string, sFPoint, sFSize, kga2.ggb, new et(new SFSize(200, 100), new SFSize(800, 600)), new coz(hcz2));
        this.hfu = kga2;
        SFSize sFSize2 = sFSize.i(kga2.ggb.iWk.Tl.bIy());
        this.hfv = new ids(this.fvt, null, SFPoint.ZERO, sFSize2, this.hfu.Rb);
        this.y(this.hfv);
        int n2 = gdf.boY.W;
        int n3 = gdf.boY.H;
        this.hfv.D(new SFPoint(n2 + 1, n3 + 1));
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), new SFSize(sFSize2.W - gdf.boY.W - n2, sFSize2.H - gdf.boY.H - gdf.VW.H - gdf.boY.H - n3), this.hfu.Tq);
        this.hfv.c(this.oz);
        n3 += this.oz.getHeight();
        this.hfx = new lba(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, gdf.a(this.hfu), new ge());
        this.oz.akR().bPe().a(this.hfx);
        n2 = sFSize2.W - gdf.boY.W;
        this.dBW = new bua(this.fvt, null, new SFPoint(n2 -= gdf.VW.W, n3 += gdf.boY.H), VW, SFControlButton$Mode.Click, this.hfu.dEw, "Close");
        this.dBW.eB().a(true, this.hfC);
        this.hfv.c(this.dBW);
        n2 -= gdf.boY.W;
        this.hfw = new bua(this.fvt, null, new SFPoint(n2 -= gdf.VW.W, n3), VW, SFControlButton$Mode.Click, this.hfu.dEw, "Refresh");
        this.hfw.eB().a(true, this.hfB);
        this.hfv.c(this.hfw);
        n2 -= gdf.boY.W;
    }

    public final void refresh() {
        this.hfx.Ai();
        hoh hoh2 = this.fvt.iqK;
        eqi eqi2 = hoh2.b(hoh2.aFW(), eqi.class);
        this.hfx.b(null, hoh2);
        if (eqi2 != null) {
            this.hfx.t(eqi2);
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.hfz != null) {
            this.hfz.remove();
            this.hfz = null;
        }
        if (this.hfA != null) {
            this.hfA.remove();
            this.hfA = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        this.bcb();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        eqi eqi2 = (eqi)this.hfx.Ah();
        if (eqi2 != null) {
            LinkedList<az> linkedList = new LinkedList<az>();
            String string = eqi2.toString();
            linkedList.add(new az(this.hfu.dEE, string));
            ArrayList arrayList = new ArrayList();
            eqi2.W(arrayList);
            for (ccx ccx2 : arrayList) {
                linkedList.add(new az(this.hfu.dED, ccx2.Name + ": " + ccx2.Value));
            }
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }

    private static final gqk a(kga kga2) {
        return new gqk(kga2.aj, kga2.ap, kga2.dEx, kga2.dEy, kga2.dEz, kga2.dEA);
    }

    private eqi bca() {
        if (this.isFocusOwner()) {
            return (eqi)this.hfx.getSelectedItem();
        }
        return null;
    }

    private void bcb() {
        eqi eqi2 = this.bca();
        if (eqi2 == this.hfy) {
            return;
        }
        if (this.hfz != null) {
            this.hfz.remove();
            this.hfz = null;
        }
        if (this.hfA != null) {
            this.hfA.remove();
            this.hfA = null;
        }
        this.hfy = eqi2;
        if (this.hfy != null) {
            SFRectangle sFRectangle = this.fvt.iqK.a(this.hfy, this.hfy.Se());
            this.hfz = this.a((String)null, sFRectangle, this.hfu.kqB, this.hfu.kqC);
            sFRectangle = this.fvt.iqK.a(this.hfy, this.hfy.aoS());
            this.hfA = this.a((String)null, sFRectangle, this.hfu.kqD, this.hfu.kqE);
            this.aGf();
        }
    }

    private dyi a(String string, SFRectangle sFRectangle, lnm lnm2, SFColorRGBA sFColorRGBA) {
        int n2 = sFRectangle.W;
        int n3 = sFRectangle.H;
        SFSize sFSize = lnm2.Tl.bIz();
        if (n2 < sFSize.W) {
            n2 = sFSize.W;
        }
        if (n3 < sFSize.H) {
            n3 = sFSize.H;
        }
        dyi dyi2 = new dyi(this.fvt, string, sFRectangle.getLocation(), new SFSize(n2, n3), lnm2, sFColorRGBA);
        this.aGs().c(dyi2);
        return dyi2;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
        this.hfx.aJK.bXk().a(bl2, this.hfD);
    }

    static /* synthetic */ void a(gdf gdf2) {
        gdf2.bcb();
    }
}

