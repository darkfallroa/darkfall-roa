// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class hyx
extends hfa {
    private static final SFPoint VV = new SFPoint(16, 16);
    private static final SFSize VW = new SFSize(64, 28);
    private static final SFSize VX = new SFSize(10, 10);
    private final hcz VY;
    private final bvu VZ;
    private final bua iGm;
    private final bua iGn;
    private final bua iGo;
    private final List Wc = new ArrayList();
    private final kii Wd = new eia(this);
    private final hcz iGp = new eic(this);
    private final hcz iGq = new eid(this);
    private final hcz iGr = new eie(this);
    private final hcz Wg = new eif(this);
    private final hcz iGs = new eih(this);
    private boolean Initialized;

    public hyx(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hcz hcz2) {
        super((hnf)bcs2, string, sFPoint, sFSize, bcs2.end);
        this.VZ = new bvu(bcs2, null, VV, SFSize.llm, bcs2.kFa, this.Wc);
        this.c(this.VZ);
        this.iGm = new bua(bcs2, null, SFPoint.ZERO, VW, SFControlButton$Mode.Click, bcs2.kDZ, eab.eXY.h());
        this.iGm.eB().a(true, this.iGp);
        this.c(this.iGm);
        this.iGn = new bua(bcs2, null, SFPoint.ZERO, VW, SFControlButton$Mode.Click, bcs2.kDZ, eab.eXZ.h());
        this.iGn.eB().a(true, this.iGq);
        this.c(this.iGn);
        this.iGo = new bua(bcs2, null, SFPoint.ZERO, VW, SFControlButton$Mode.Click, bcs2.kDZ, eab.eYa.h());
        this.iGo.eB().a(true, this.iGr);
        this.c(this.iGo);
        this.VY = hcz2;
        this.oY();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        super.G();
        edp edp2 = this.VZ.XF().aqp();
        if (edp2 != null) {
            if (this.fvt.btn()) {
                this.a(SFCityBuildingOperationType.Build);
            } else {
                gso gso2 = (gso)edp2;
                this.cN().aHU.c(gso2.hCJ);
            }
        }
    }

    @Override
    protected void nh() {
        assert (this.Initialized);
        this.oY();
        super.nh();
    }

    @Override
    protected void cL() {
        super.cL();
        this.oZ();
    }

    private void oY() {
        List list = this.cM().cN().aHU.bUW();
        this.Wc.clear();
        for (gb gb2 : list) {
            this.Wc.add(new gso(this.cM(), gb2));
        }
        if (this.Initialized) {
            this.VZ.XF().refresh();
        }
        gso gso2 = (gso)this.VZ.XF().aqp();
        assert (gso2 == null || this.Wc.contains(gso2));
        this.iGn.pv(gso2 == null || !gso2.hCJ.kt.contains((Object)SFCityBuildingOperationType.Build));
        this.iGo.pv(gso2 == null || !gso2.hCJ.kt.contains((Object)SFCityBuildingOperationType.Upgrade));
        this.oZ();
    }

    private void oZ() {
        SFSize sFSize = this.getSize();
        int n2 = Math.max(0, sFSize.H - hyx.VV.X * 2 - hyx.VX.H - hyx.VW.H);
        int n3 = Math.max(0, sFSize.W - hyx.VV.Y * 2);
        this.VZ.aJ(n3, n2);
        int n4 = sFSize.W - hyx.VV.X - hyx.VW.W;
        int n5 = sFSize.H - hyx.VV.Y - hyx.VW.H;
        this.iGo.aI(n4, n5);
        this.iGn.aI(n4 -= hyx.VW.W + hyx.VX.W, n5);
        this.iGm.aI(hyx.VV.X, n5);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void a(SFCityBuildingOperationType sFCityBuildingOperationType) {
        edp edp2 = this.VZ.XF().aqp();
        if (edp2 == null) {
            return;
        }
        gso gso2 = (gso)edp2;
        gb gb2 = gso2.hCJ;
        this.cN().aHU.a(gb2, sFCityBuildingOperationType);
    }

    private void d(boolean bl2) {
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
        this.VZ.XF().aqo().a(bl2, this.Wg);
        this.cN().aHU.bUT().a(bl2, this.iGs);
    }

    static /* synthetic */ hcz a(hyx hyx2) {
        return hyx2.VY;
    }

    static /* synthetic */ void a(hyx hyx2, SFCityBuildingOperationType sFCityBuildingOperationType) {
        hyx2.a(sFCityBuildingOperationType);
    }
}

