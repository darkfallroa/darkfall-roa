// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kzs
extends kyz {
    final kzv bayf;
    private final kzt[] bayg;
    private boolean Initialized;

    public kzs(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzv kzv2, boolean bl, kzt[] kztArray, lgr lgr2) {
        super(kbr2, string, sFPoint, sFSize, kzv2.bayn, bl, lgr2, kzv2.bayq, kzs.aaa(kztArray));
        this.bayf = kzv2;
        this.bayg = new kzt[kztArray.length];
        System.arraycopy(kztArray, 0, this.bayg, 0, kztArray.length);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    protected kzy dhz(int n) {
        return new kzy(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.bavd.bavs, this);
    }

    protected SFComponentText aii(int n, int n2) {
        return new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.bayg[n2].bayj, "");
    }

    protected kzu nqu() {
        return new kzu(this);
    }

    private static int[] aaa(kzt[] kztArray) {
        int[] nArray = new int[kztArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray[i] = kztArray[i].bayi;
        }
        return nArray;
    }

    @Override
    protected /* synthetic */ SFComponent dgn(int n) {
        return this.dhz(n);
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.nqu();
    }

    @Override
    protected /* synthetic */ SFComponent aic(int n, int n2) {
        return this.aii(n, n2);
    }
}

