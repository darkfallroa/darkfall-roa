// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.SFScrollMode;
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kcd
extends alc
implements jek {
    private final bvr cvk;
    private final esa kiM;
    private final jat kiN;
    private final jat kiO;
    private final hpj kiP;
    private final hcz kiQ = new dka(this);
    private final hcz kiR = new djz(this);
    private final hcz kiS = new djy(this);
    private boolean Initialized;

    public kcd(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, hpj hpj2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (hpj2 != null);
        this.kiP = hpj2;
        this.cvk = new bvr(new SFSize(3, 1), SFPoint.ZERO);
        this.cvk.a(SFDimension.HORIZONTAL, 1, this.kiP.iux.ang.W);
        this.cvk.a(SFDimension.HORIZONTAL, 2, this.kiP.iuy.ang.W);
        this.bjt();
        this.kiM = kcd.a(hnf2, hpj2.iuv, hpj2.iuw, this.cvk.P(0, 0));
        this.cvk.d(0, 0, this.kiM);
        this.c(this.kiM);
        this.i(this.kiM);
        this.kiN = new jat(hnf2, null, SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Keyboard, this.kiP.Tm, this.kiP.iux);
        this.cvk.d(0, 1, this.kiN);
        this.c(this.kiN);
        this.kiO = new jat(hnf2, null, SFPoint.ZERO, SFSize.llm, SFControlButton$Mode.Keyboard, this.kiP.Tm, this.kiP.iuy);
        this.cvk.d(0, 2, this.kiO);
        this.c(this.kiO);
    }

    @Override
    public final koi bPe() {
        return this.kiM;
    }

    @Override
    public final int m(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                boolean bl2;
                int n2 = this.kiM.j(SFDimension.HORIZONTAL);
                boolean bl3 = bl2 = n2 > this.kiM.getExtent(SFDimension.HORIZONTAL);
                if (!bl2) {
                    return 0;
                }
                return this.kiP.iux.ang.W + this.kiP.iuy.ang.H;
            }
            case VERTICAL: {
                return 0;
            }
        }
        assert (false) : sFDimension;
        return 0;
    }

    @Override
    public final adk n(SFDimension sFDimension) {
        return null;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
        this.bWH();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.bjt();
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        if (super.ar(n2)) {
            return true;
        }
        if (this.kiM.rm(n2)) {
            return true;
        }
        return true;
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.kiM.b(n2, bl2, set);
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        return this.kiM.rl(n2);
    }

    private void bWH() {
        int n2 = this.kiM.j(SFDimension.HORIZONTAL);
        boolean bl2 = n2 > this.kiM.getExtent(SFDimension.HORIZONTAL);
        this.cvk.a(SFDimension.HORIZONTAL, 1, bl2 ? this.kiP.iux.ang.W : 0);
        this.cvk.a(SFDimension.HORIZONTAL, 2, bl2 ? this.kiP.iuy.ang.W : 0);
        if (bl2) {
            int n3 = this.kiM.h(SFDimension.HORIZONTAL);
            int n4 = this.bPe().aHM().W;
            this.kiN.pv(n3 == 0);
            this.kiO.pv(n3 >= n2 - n4);
        }
        this.bjt();
    }

    private void bjt() {
        int n2 = 3;
        if (!this.cvk.a(this.getSize(), n2)) {
            // empty if block
        }
    }

    private static esa a(hnf hnf2, SFComponentViewslit$TypeOfBackgroundEnum sFComponentViewslit$TypeOfBackgroundEnum, bsp bsp2, SFSize sFSize) {
        String string = null;
        switch (sFComponentViewslit$TypeOfBackgroundEnum) {
            default: {
                return kcd.a(hnf2, SFComponentViewslit$TypeOfBackgroundEnum.None, null, sFSize);
            }
            case None: {
                return new esa(hnf2, string, SFPoint.ZERO, sFSize, false);
            }
            case Watermark: {
                return new kdm(hnf2, string, SFPoint.ZERO, sFSize, bsp2);
            }
            case NoMansLand: 
        }
        return new lpn(hnf2, string, SFPoint.ZERO, sFSize, bsp2);
    }

    private void k(boolean bl2) {
        this.kiM.aFQ().a(bl2, this.kiS);
        this.kiM.aHI().aFQ().a(bl2, this.kiQ);
        this.kiM.aHI().aFP().a(bl2, this.kiR);
        this.kiN.eB().a(bl2, this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD));
        this.kiO.eB().a(bl2, this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
    }

    static /* synthetic */ boolean a(kcd kcd2) {
        return kcd2.Initialized;
    }

    static /* synthetic */ void b(kcd kcd2) {
        kcd2.bWH();
    }
}

