// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cez
extends ids {
    private static SFSize boY = new SFSize(4, 4);
    private static SFSize VW = new SFSize(64, 28);
    private final chm dBV;
    private final gh dBW;
    private final cvv oz;
    private final lsk dBX;
    private boolean Initialized;

    public cez(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, chm chm2, hcz hcz2, dvn dvn2) {
        super(hnf2, string, sFPoint, sFSize, chm2.Rb);
        this.dBV = chm2;
        int n2 = cez.boY.W;
        int n3 = cez.boY.H;
        this.D(new SFPoint(n2 + 1, n3 + 1));
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), new SFSize(sFSize.W - cez.boY.W - n2, sFSize.H - cez.boY.H - cez.VW.H - cez.boY.H - n3), this.dBV.Tq);
        this.c(this.oz);
        this.i(this.oz);
        n3 += this.oz.getHeight();
        this.dBX = new lsk(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, cez.a(this.dBV), false, dvn2);
        this.oz.akR().bPe().a(this.dBX);
        n2 = sFSize.W - cez.boY.W;
        this.dBW = new bua(this.fvt, null, new SFPoint(n2 -= cez.VW.W, n3 += cez.boY.H), VW, SFControlButton$Mode.Click, this.dBV.dEw, "Close");
        this.dBW.eB().a(true, hcz2);
        this.c(this.dBW);
        n2 -= cez.boY.W;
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

    @Override
    protected void cK() {
        assert (this.Initialized);
        cfn cfn2 = (cfn)this.dBX.Ah();
        if (cfn2 != null) {
            LinkedList<az> linkedList = new LinkedList<az>();
            String string = cfn2.dCo == null ? "null" : cfn2.dCo.aqY();
            linkedList.add(new az(this.dBV.dEE, string));
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }

    @Override
    protected void nh() {
        this.dBX.refresh();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        int n2 = this.oz.akR().bPe().aHM().W;
        int n3 = this.dBX.bIC();
        n2 = Math.max(n2, n3);
        this.dBX.e(new SFSize(n2, this.dBX.getHeight()));
    }

    private static final gle a(chm chm2) {
        return new gle(chm2.aj, chm2.ap, chm2.dEx, chm2.dEy, chm2.dEz, chm2.dEA, chm2.dEF, chm2.dEG, chm2.dEH, chm2.dEI);
    }

    private void d(boolean bl2) {
        kax.nt(bl2);
    }
}

