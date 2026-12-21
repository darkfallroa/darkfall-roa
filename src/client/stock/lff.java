// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lff
extends SFControlButton {
    private final kcc bbss;
    private boolean Initialized;
    private final lfg bbst;
    private nkh[][] cxcv;

    public lff(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfg lfg2) {
        this(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfg2, null);
    }

    public lff(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lfg lfg2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lfg2.bbsv, kdu2);
        Object object;
        Object object2;
        this.bbss = new kcc(lfg2.pvn(), lfg2.bbsy);
        this.bbst = lfg2;
        SFDimension[] sFDimensionArray = SFDimension.values();
        int n = sFDimensionArray.length;
        for (int i = 0; i < n; ++i) {
            object2 = sFDimensionArray[i];
            object = ((lfh)this.bbst.bbsw.get((int)object2.ordinal())).bbta;
            for (int j = 0; j < ((int[])object).length; ++j) {
                this.bbss.aaa((SFDimension)((Object)object2), j, object[j]);
            }
        }
        for (int i = 0; i < ((lfh)this.bbst.bbsw.get((int)SFDimension.VERTICAL.ordinal())).bbta.length; ++i) {
            for (n = 0; n < ((lfh)this.bbst.bbsw.get((int)SFDimension.HORIZONTAL.ordinal())).bbta.length; ++n) {
                SFSize sFSize2 = this.bbss.ahq(i, n);
                object2 = ((nki)this.bbst.bbsx.ajm(i, n)).dyk(0);
                object = new kvo(this.axfv, null, this.bbss.ahr(i, n), sFSize2, (nkh)object2);
                if (this.bbst.cxcw != null) {
                    ((kuo)object).abw(this.bbst.cxcw[i][n]);
                }
                this.aal((SFComponent)object);
                this.bbss.aaa(i, n, (SFComponent)object);
            }
        }
    }

    public final nki aiq(int n, int n2) {
        assert (this.Initialized);
        return (nki)this.bbst.bbsx.ajm(n2, n);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.pry();
        this.bal(true);
        this.pka();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (!this.pjr()) {
            return this.axfv.axkp;
        }
        return super.mpq();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.pry();
    }

    public final void aaa(nkh[][] nkhArray) {
        this.cxcv = nkhArray;
        if (this.ouu()) {
            this.pka();
        }
    }

    @Override
    protected void pka() {
        super.pka();
        int n = this.ptn() ? 1 : 0;
        for (int i = 0; i < this.bbst.bbsx.getRowCount(); ++i) {
            for (int j = 0; j < this.bbst.bbsx.pbg(); ++j) {
                kvo kvo2 = (kvo)this.bbss.ahp(i, j);
                nkh nkh2 = this.cxcv != null ? this.cxcv[i][j] : ((nki)this.bbst.bbsx.ajm(i, j)).dyk(n);
                kvo2.aag(nkh2);
            }
        }
    }

    private void pry() {
        int n = 3;
        if (!this.bbss.aaa(this.ovl(), n)) {
            // empty if block
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

