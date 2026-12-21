// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class xc
extends hfa {
    private static final SFPoint VV = new SFPoint(16, 16);
    private static final SFSize VW = new SFSize(64, 28);
    private static final SFSize VX = new SFSize(10, 10);
    private final hcz VY;
    private final bvu VZ;
    private final bua Wa;
    private final bua Wb;
    private final List Wc = new ArrayList();
    private final kii Wd = new iqb(this);
    private final hcz We = new iqc(this);
    private final hcz Wf = new iqd(this);
    private final hcz Wg = new iqe(this);
    private final hcz Wh = new iqg(this);
    private boolean Initialized;

    public xc(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hcz hcz2) {
        super((hnf)bcs2, string, sFPoint, sFSize, bcs2.end);
        this.VZ = new bvu(bcs2, null, VV, SFSize.llm, bcs2.kFa, this.Wc);
        this.c(this.VZ);
        this.Wa = new bua(bcs2, null, SFPoint.ZERO, VW, SFControlButton$Mode.Click, bcs2.kDZ, eab.eXW.h());
        this.Wa.eB().a(true, this.We);
        this.c(this.Wa);
        this.Wb = new bua(bcs2, null, SFPoint.ZERO, VW, SFControlButton$Mode.Click, bcs2.kDZ, eab.eXV.h());
        this.Wb.eB().a(true, this.Wf);
        this.c(this.Wb);
        this.VY = hcz2;
        this.oY();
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
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        super.G();
        edp edp2 = this.VZ.XF().aqp();
        if (edp2 != null) {
            axd axd2 = (axd)edp2;
            if (this.fvt.btn()) {
                this.cN().aHU.a(axd2.kr);
            } else {
                this.cN().aHU.b(axd2.kr);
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
        List list = this.cM().cN().aHU.bUV();
        this.Wc.clear();
        for (grk grk2 : list) {
            this.Wc.add(new axd(this.cM(), grk2));
        }
        if (this.Initialized) {
            this.VZ.XF().refresh();
        }
        this.Wa.pv(this.VZ.XF().aqp() == null);
        this.oZ();
    }

    private void oZ() {
        SFSize sFSize = this.getSize();
        int n2 = Math.max(0, sFSize.H - xc.VV.X * 2 - xc.VX.H - xc.VW.H);
        int n3 = Math.max(0, sFSize.W - xc.VV.Y * 2);
        this.VZ.aJ(n3, n2);
        int n4 = sFSize.W - xc.VV.X - xc.VW.W;
        int n5 = sFSize.H - xc.VV.Y - xc.VW.H;
        this.Wb.aI(n4, n5);
        this.Wa.aI(n4 -= xc.VW.W + xc.VX.W, n5);
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
        this.VZ.XF().aqo().a(bl2, this.Wg);
        this.cN().aHU.bUS().a(bl2, this.Wh);
    }

    static /* synthetic */ hcz a(xc xc2) {
        return xc2.VY;
    }

    static /* synthetic */ bvu b(xc xc2) {
        return xc2.VZ;
    }
}

