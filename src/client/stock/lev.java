// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.IViewport;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFScrollMode;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lev
extends lex {
    public static final int bbrm = 25;
    private final SFComponentViewport bbrn;
    private final lew bbro;
    private boolean Initialized;
    private kbr axhe;

    public lev(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lew lew2) {
        this(kbr2, string, sFPoint, sFSize, lew2, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.IfNeeded);
    }

    public lev(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lew lew2, IViewport$ScrollbarUsage iViewport$ScrollbarUsage, IViewport$ScrollbarUsage iViewport$ScrollbarUsage2) {
        super(kbr2, string, sFPoint, sFSize, lew2.bbrq);
        this.axhe = kbr2;
        this.bbro = lew2;
        this.bbrn = new SFComponentViewport(kbr2, null, SFPoint.ZERO, sFSize, this.bbro.bbrr, iViewport$ScrollbarUsage, iViewport$ScrollbarUsage2);
        this.abf(this.bbrn);
    }

    public final IViewport pvk() {
        return this.bbrn;
    }

    public final void pvl() {
        this.bbrn.prx();
        SFSize sFSize = this.bbrn.ovl();
        sFSize = sFSize.aau(this.bbro.bbrq.bbrx.piq());
        this.aak(sFSize);
    }

    @Override
    public boolean owm() {
        return false;
    }

    @Override
    public boolean cww(int n) {
        laz laz2 = (laz)this.pvk().ouf().otj();
        if (laz2 != null && this.own()) {
            SFDimension sFDimension = this.axhe.ozc() ? SFDimension.HORIZONTAL : SFDimension.VERTICAL;
            SFDirection1D sFDirection1D = n > 0 ? SFDirection1D.BACKWARD : SFDirection1D.FORWARD;
            this.pvk().ouf().aaa(sFDimension, SFScrollMode.LINE, sFDirection1D, 1);
            return true;
        }
        return super.cww(n);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bat(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pju() {
        super.pju();
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

