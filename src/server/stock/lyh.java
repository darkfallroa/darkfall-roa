// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFScrollMode;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lyh
extends alc
implements jek {
    private final bvr cvk;
    private final esa kiM;
    private final adk[] lBH = new adk[SFDimension.ListOfValue.size()];
    private final att lBI;
    private final ffd lBJ;
    private final IViewport$ScrollbarUsage[] lBK = new IViewport$ScrollbarUsage[SFDimension.ListOfValue.size()];
    private final hcz lBL = new edw(this);
    private final hcz lBM = new edx(this);
    private final hcz kiQ = new eeb(this);
    private final hcz kiR = new eed(this);
    private final hcz kiS = new edy(this);
    private boolean Initialized;

    public lyh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, ffd ffd2) {
        this(hnf2, string, sFPoint, sFSize, ffd2, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.IfNeeded);
    }

    public lyh(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, ffd ffd2, IViewport$ScrollbarUsage iViewport$ScrollbarUsage, IViewport$ScrollbarUsage iViewport$ScrollbarUsage2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (ffd2 != null);
        this.lBJ = ffd2;
        this.cvk = new bvr(new SFSize(2, 2), SFPoint.ZERO);
        this.lBK[SFDimension.HORIZONTAL.ordinal()] = iViewport$ScrollbarUsage;
        this.lBK[SFDimension.VERTICAL.ordinal()] = iViewport$ScrollbarUsage2;
        int n2 = ((djo)this.lBJ.fZW.get((int)SFDimension.VERTICAL.ordinal())).esS.ang.getExtent(SFDimension.HORIZONTAL);
        int n3 = ((djo)this.lBJ.fZW.get((int)SFDimension.HORIZONTAL.ordinal())).esS.ang.getExtent(SFDimension.VERTICAL);
        this.cvk.a(SFDimension.HORIZONTAL, 1, n2);
        this.cvk.a(SFDimension.VERTICAL, 1, n3);
        this.bjt();
        this.kiM = lyh.a(hnf2, "Aperture Component", ffd2.fZU, ffd2.fZV, this.cvk.P(0, 0));
        this.cvk.d(0, 0, this.kiM);
        this.c(this.kiM);
        this.i(this.kiM);
        adk adk2 = new adk(hnf2, null, SFPoint.ZERO, SFSize.llm, (djo)this.lBJ.fZW.get(SFDimension.VERTICAL.ordinal()), SFDimension.VERTICAL, this.kiM.a(SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), this.kiM.a(SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), this.lBM, this.kiM.a(SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), this.kiM.a(SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
        this.cvk.d(0, 1, adk2);
        this.c(adk2);
        this.lBH[SFDimension.VERTICAL.ordinal()] = adk2;
        adk2 = new adk(hnf2, null, SFPoint.ZERO, SFSize.llm, (djo)this.lBJ.fZW.get(SFDimension.HORIZONTAL.ordinal()), SFDimension.HORIZONTAL, this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), this.lBL, this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), this.kiM.a(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
        this.cvk.d(1, 0, adk2);
        this.c(adk2);
        this.lBH[SFDimension.HORIZONTAL.ordinal()] = adk2;
        this.lBI = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, this.lBJ.fZX);
        this.cvk.d(1, 1, this.lBI);
        this.c(this.lBI);
    }

    public final IViewport$ScrollbarUsage o(SFDimension sFDimension) {
        return this.lBK[sFDimension.ordinal()];
    }

    public final void a(SFDimension sFDimension, IViewport$ScrollbarUsage iViewport$ScrollbarUsage) {
        if (this.lBK[sFDimension.ordinal()] == iViewport$ScrollbarUsage) {
            return;
        }
        this.lBK[sFDimension.ordinal()] = iViewport$ScrollbarUsage;
        if (this.Initialized) {
            this.csb();
        }
    }

    public final void akS() {
        this.kiM.akS();
        this.e(this.kiM.getSize());
    }

    @Override
    public final int m(SFDimension sFDimension) {
        return ((djo)this.lBJ.fZW.get((int)sFDimension.other().ordinal())).esS.ang.getExtent(sFDimension);
    }

    @Override
    public final adk n(SFDimension sFDimension) {
        return this.lBH[sFDimension.ordinal()];
    }

    @Override
    public final koi bPe() {
        return this.kiM;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
        this.csb();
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
        this.csb();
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

    private void p(SFDimension sFDimension) {
        int n2 = this.lBH[sFDimension.ordinal()].tT();
        this.kiM.g(sFDimension, n2);
    }

    private void bjt() {
        int n2 = 10;
        if (!this.cvk.a(this.getSize(), n2)) {
            // empty if block
        }
    }

    private void csb() {
        this.a(SFDimension.HORIZONTAL, false);
        this.a(SFDimension.VERTICAL, false);
        this.bjt();
        this.a(SFDimension.HORIZONTAL, true);
        this.a(SFDimension.VERTICAL, true);
        this.bjt();
    }

    private void a(SFDimension sFDimension, boolean bl2) {
        int n2;
        assert (this.Initialized);
        int n3 = this.kiM.j(sFDimension);
        boolean bl3 = false;
        switch (this.lBK[sFDimension.ordinal()]) {
            case Never: {
                break;
            }
            case IfNeeded: {
                n2 = (bl2 ? this.kiM : this).getExtent(sFDimension);
                if (n3 <= n2) break;
                bl3 = true;
                break;
            }
            case Always: {
                bl3 = true;
                break;
            }
            default: {
                assert (false) : this.lBK[sFDimension.ordinal()];
                break;
            }
        }
        n2 = bl3 ? this.m(sFDimension) : 0;
        this.cvk.a(sFDimension.other(), 1, n2);
        if (bl3) {
            this.lBH[sFDimension.ordinal()].r(n3, this.kiM.h(sFDimension));
        }
    }

    private static esa a(hnf hnf2, String string, SFComponentViewport$TypeOfBackgroundEnum sFComponentViewport$TypeOfBackgroundEnum, bsp bsp2, SFSize sFSize) {
        switch (sFComponentViewport$TypeOfBackgroundEnum) {
            default: {
                return lyh.a(hnf2, string, SFComponentViewport$TypeOfBackgroundEnum.None, null, sFSize);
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
    }

    static /* synthetic */ boolean a(lyh lyh2) {
        return lyh2.Initialized;
    }

    static /* synthetic */ void a(lyh lyh2, SFDimension sFDimension) {
        lyh2.p(sFDimension);
    }

    static /* synthetic */ void b(lyh lyh2) {
        lyh2.csb();
    }
}

