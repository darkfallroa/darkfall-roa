// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lcq
extends lev {
    private final hze bbjo;
    protected final iav bbjp;

    public lcq(hze hze2, SFPoint sFPoint, SFSize sFSize) {
        super(hze2.apfn.apde, null, sFPoint, sFSize, hze2.apfn.apde.axai.bbjq, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Never);
        this.bbjo = hze2;
        this.bbjp = new iav(this.bbjo.apfn.apde, null, SFPoint.ZERO, hze2.apfn.apde.axai.bbjr, 2048);
        this.pvk().ouf().aaa(this.bbjp);
    }

    public String mvl() {
        return this.bbjp.mut().mvl();
    }

    public void bec(String string) {
        this.bbjp.mut().bao(string);
    }

    public void cyj(int n) {
        this.bbjp.mut().cyj(n);
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.bbjp.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        if (super.cwx(n)) {
            return true;
        }
        return this.bbjp.ddy(n);
    }

    @Override
    public boolean cww(int n) {
        this.bbjo.cyd(n);
        return true;
    }
}

