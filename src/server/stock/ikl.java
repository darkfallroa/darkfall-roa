// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFDragDropServer$STATE;
import spenefett.util.SFPoint;

public class ikl
implements cen {
    private static final xr bK = xr.Xf;
    private final hnf fvt;
    private final eys iUG = new eys();
    private final hcz iUH = new kxl(this);
    private final hcz iUI = new kxk(this);
    private final hcz fvB = new kxj(this);
    private final hcz bcf = new kxh(this);
    private eqi iUJ;
    private fzu iUK;
    private int iUL;
    private int iUM;
    private SFDragDropServer$STATE iUN;
    private SFPoint iUO;
    private alc iUP;
    private SFPoint iUQ;
    private alc iUR;
    private SFPoint iUS;
    private hoh iUT;

    public ikl(hnf hnf2) {
        this.fvt = hnf2;
        this.iUN = SFDragDropServer$STATE.IDLE;
        this.d(true);
    }

    public final void dispose() {
        if (this.iUN != SFDragDropServer$STATE.IDLE) {
            this.acx();
        }
        this.d(false);
    }

    public final void bFE() {
        if (this.iUN != SFDragDropServer$STATE.IDLE) {
            this.acx();
        }
    }

    @Override
    public final void b(eqi eqi2, int n2) {
        assert (this.fvt.btm());
        assert (eqi2 != null);
        assert (eqi2.aFV() != null);
        assert (this.iUN == SFDragDropServer$STATE.IDLE);
        this.iUJ = eqi2;
        this.iUR = this.iUJ.aFV();
        this.iUK = this.iUJ instanceof fzu ? (fzu)((Object)this.iUJ) : null;
        this.iUL = n2;
        this.iUM = this.iUL * this.iUL;
        this.mg(true);
        this.iUN = SFDragDropServer$STATE.CHECKING;
        this.iUG.aKM();
        this.iUT = this.iUJ.aGs();
        this.iUJ.aGy();
    }

    @Override
    public final void acx() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        this.e(null);
        this.end();
    }

    @Override
    public final eqi acy() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        return this.iUJ;
    }

    @Override
    public final boolean acz() {
        assert (this.iUN == SFDragDropServer$STATE.ACTIVE);
        return this.iUP != null;
    }

    @Override
    public final alc acA() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        return this.iUR;
    }

    @Override
    public final SFPoint acB() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        return this.iUS;
    }

    public final eqi bFF() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        return this.iUP;
    }

    @Override
    public final SFPoint acC() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        return this.iUQ;
    }

    @Override
    public final boolean acD() {
        return this.iUN == SFDragDropServer$STATE.IDLE;
    }

    @Override
    public final boolean acE() {
        return this.iUN == SFDragDropServer$STATE.CHECKING;
    }

    @Override
    public final boolean acF() {
        return this.iUN == SFDragDropServer$STATE.ACTIVE;
    }

    @Override
    public final gve acG() {
        return this.iUG;
    }

    private boolean d(alc alc2) {
        return alc2 instanceof ajy && ((ajy)((Object)alc2)).a(this.iUJ);
    }

    private void e(alc alc2) {
        if (alc2 == this.iUP) {
            this.bFG();
            return;
        }
        if (this.iUP != null && this.iUP instanceof ajy) {
            ((ajy)((Object)this.iUP)).qI();
        }
        this.iUP = alc2;
        if (this.iUP != null && this.iUP instanceof ajy) {
            this.bFG();
            ((ajy)((Object)this.iUP)).qH();
        }
    }

    private void bFG() {
        if (this.iUP != null) {
            SFPoint sFPoint = this.iUJ.aFX();
            this.iUQ = this.iUP.v(sFPoint);
        }
    }

    private void mg(boolean bl2) {
        this.iUJ.aFO().a(bl2, this.iUH);
        this.iUR.aFO().a(bl2, this.iUH);
        this.fvt.JP.aun().a(bl2, this.iUI);
    }

    private void end() {
        assert (this.iUN != SFDragDropServer$STATE.IDLE);
        this.mg(false);
        boolean bl2 = true;
        switch (this.iUN) {
            case CHECKING: {
                if (!this.iUJ.isInitialized() || !this.iUJ.aGA()) break;
                this.iUJ.aGz();
                break;
            }
            case ACTIVE: {
                if (this.iUT.isInitialized() && this.iUT.aGA()) {
                    this.iUT.aGz();
                }
                bl2 = this.bFH();
                break;
            }
            default: {
                assert (false) : this.iUN;
                break;
            }
        }
        this.iUN = SFDragDropServer$STATE.IDLE;
        this.iUG.aKM();
        if (!bl2 && this.iUJ.isInitialized()) {
            if (this.iUR.isInitialized()) {
                this.iUJ.b(this.iUR);
                this.iUJ.x(this.iUS);
                if (this.iUK != null) {
                    this.iUK.dg();
                }
            } else {
                this.iUJ.remove();
            }
            if (this.iUK != null && ((eqi)((Object)this.iUK)).isInitialized()) {
                this.iUK.dh();
            }
        }
        this.iUJ = null;
        this.e(null);
        this.iUR = null;
    }

    private boolean bFH() {
        if (this.iUP == null || !this.iUP.isInitialized()) {
            return false;
        }
        if (!((ajy)((Object)this.iUP)).a(this.iUJ)) {
            return false;
        }
        if (this.iUK != null) {
            return this.iUK.a(this.iUP, false);
        }
        return true;
    }

    private void bFI() {
        assert (this.fvt.btm());
        assert (this.iUN == SFDragDropServer$STATE.CHECKING);
        SFPoint sFPoint = this.fvt.bto();
        int n2 = sFPoint.X * sFPoint.X + sFPoint.Y * sFPoint.Y;
        if (n2 >= this.iUM) {
            this.iUO = this.iUJ.aFW().newSubtracted(sFPoint);
            this.iUS = this.iUJ.aFX();
            this.iUN = SFDragDropServer$STATE.ACTIVE;
            this.iUG.aKM();
            this.iUJ.b(this.iUT);
            this.iUT.aGy();
            if (this.iUK != null) {
                this.iUK.df();
            }
            this.bFJ();
        }
    }

    private void bFJ() {
        if (!this.fvt.btm() || this.iUN != SFDragDropServer$STATE.ACTIVE || this.fvt.bth() != this.iUT) {
            return;
        }
        SFPoint sFPoint = this.fvt.aFW().newSubtracted(this.iUO);
        this.iUJ.x(sFPoint);
        alc alc2 = null;
        alc alc3 = this.iUR;
        if (!(alc3 instanceof hoh)) {
            alc3 = alc3.aGs();
        }
        if (this.d(alc3)) {
            alc2 = alc3;
        } else {
            for (alc3 = (alc)alc3.a(alc3.aFW(), an.class); alc3 != null; alc3 = (alc)alc3.a(alc3.aFW(), alc.class)) {
                if (!this.d(alc3)) continue;
                alc2 = alc3;
            }
        }
        if (alc2 != null && this.iUK != null && !this.iUK.a(alc2, true)) {
            alc2 = null;
        }
        this.e(alc2);
        if (this.iUK != null) {
            this.iUK.dg();
        }
    }

    private void bFK() {
        switch (this.iUN) {
            case CHECKING: {
                this.bFI();
                break;
            }
            case ACTIVE: {
                this.bFJ();
                break;
            }
        }
    }

    private void d(boolean bl2) {
        this.fvt.bsT().a(bl2, this.fvB);
        this.fvt.aFR().a(bl2, this.bcf);
    }

    static /* synthetic */ SFDragDropServer$STATE a(ikl ikl2) {
        return ikl2.iUN;
    }

    static /* synthetic */ alc b(ikl ikl2) {
        return ikl2.iUP;
    }

    static /* synthetic */ void c(ikl ikl2) {
        ikl2.bFK();
    }

    static /* synthetic */ hnf d(ikl ikl2) {
        return ikl2.fvt;
    }

    static /* synthetic */ void e(ikl ikl2) {
        ikl2.end();
    }
}

