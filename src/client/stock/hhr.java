// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hhr
extends kub {
    private static SFSize akxz = new SFSize(100, 32);
    private static int akya = 22;
    final SFControlButton akyb;
    final SFControlButton akyc;
    private boolean akyd = true;
    hht akye;
    private boolean Initialized;

    public static SFSize lwo() {
        return new SFSize(hhr.akxz.W + hhr.akxz.W + akya, hhr.akxz.H);
    }

    public hhr(hib hib2, SFPoint sFPoint, int n, boolean bl) {
        super(hib2, "", sFPoint, hhr.lwo(), new SFSize(3, 1), new SFPoint(1, 0));
        hhs hhs2 = new hhs(this, n << 8 | 5, bl);
        hhs hhs3 = new hhs(this, n << 8 | 4, bl);
        SFPoint sFPoint2 = new SFPoint(sFPoint.X + hhr.akxz.W + akya, sFPoint.Y);
        this.akyb = new lfp((kbr)hib2, "", sFPoint, akxz, SFControlButton$Mode.Click, hib2.alas, nfa.bqbg.fjh());
        this.akyb.pti().aaa(true, hhs2);
        this.akyc = new lfp((kbr)hib2, "", sFPoint2, akxz, SFControlButton$Mode.Click, hib2.alat, nfa.bqbf.fjh());
        this.akyc.pti().aaa(true, hhs3);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.aac(SFDimension.VERTICAL, 0, hhr.akxz.H);
        this.aac(SFDimension.HORIZONTAL, 0, hhr.akxz.W);
        this.aac(SFDimension.HORIZONTAL, 2, hhr.akxz.W);
        if (this.akyd) {
            this.aac(0, 0, this.akyb);
        }
        this.aac(0, 2, this.akyc);
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    private void bal(boolean bl) {
    }

    public void bam(boolean bl) {
        this.akyb.bga(!bl);
        this.akyc.bga(!bl);
    }

    hib lwp() {
        return (hib)this.axfv;
    }

    public boolean lwq() {
        return this.akyd;
    }

    public void ban(boolean bl) {
        this.akyd = bl;
    }

    public hht lwr() {
        return this.akye;
    }

    public void aaa(hht hht2) {
        this.akye = hht2;
    }
}

