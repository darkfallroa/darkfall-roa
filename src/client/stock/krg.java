// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krg
extends krd {
    public final kri aztk;
    int cwxj = -1;
    SFColorRGBA cwxk = null;
    public final List aztl;
    public final kco aztm;
    public final lfz aztn;
    private boolean Initialized;

    public final void aac(int n, SFColorRGBA sFColorRGBA) {
        boolean bl = n != this.cwxj || sFColorRGBA != this.cwxk;
        this.cwxj = n;
        this.cwxk = sFColorRGBA;
        if (bl && this.ouu()) {
            this.psm();
        }
    }

    public krg(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kri kri2, krj[] krjArray, int[] nArray, lfz lfz2, kco kco2) {
        super(kbr2, string, sFPoint, sFSize, kri2.aztq, lfz2, krg.aaa(lfz2, nArray, kri2.aztr));
        assert (krjArray != null);
        assert (krjArray.length >= 1);
        assert (krjArray.length == nArray.length);
        for (int i = 0; i < krjArray.length; ++i) {
            assert (krjArray[i].aztz != null);
        }
        this.aztk = kri2;
        this.aztl = Arrays.asList(krjArray);
        this.aztm = kco2;
        this.aztn = lfz2;
    }

    public final int dgo(int n) {
        kbp kbp2 = ((krj)this.aztl.get((int)n)).aztz.bapz;
        int n2 = this.azot.aar(SFDimension.VERTICAL).getSize();
        int n3 = 0;
        for (int i = 0; i < n2; ++i) {
            String string = (String)this.azot.air(i, n);
            SFSize sFSize = this.axfv.aaa(kbp2, string);
            n3 = Math.max(n3, sFSize.W);
        }
        return n3 += this.axfv.aaa((kbp)kbp2, (String)"W").W;
    }

    public final boolean dgp(int n) {
        if (this.aztm == null) {
            return false;
        }
        return this.aztm.deh(n);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    protected SFComponentText aii(int n, int n2) {
        return new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, ((krj)this.aztl.get((int)n2)).aztz, "");
    }

    protected kvo dgq(int n) {
        return new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
    }

    protected krh pmb() {
        return new krh(this);
    }

    private static kbf[] aaa(lfz lfz2, int[] nArray, int n) {
        assert (nArray != null);
        assert (nArray.length >= 1);
        for (int i = 0; i < nArray.length; ++i) {
            assert (nArray[i] >= 0);
        }
        kbf[] kbfArray = new kbf[SFDimension.ListOfValue.size()];
        kbi kbi2 = new kbi(lfz2.aas(SFDimension.HORIZONTAL), nArray[0]);
        kbi2.acm(nArray);
        kbfArray[SFDimension.HORIZONTAL.ordinal()] = kbi2;
        kbfArray[SFDimension.VERTICAL.ordinal()] = new kbh(lfz2.aas(SFDimension.VERTICAL), n);
        return kbfArray;
    }

    private void bal(boolean bl) {
        this.aztm.aaa(bl, this);
    }

    @Override
    protected /* synthetic */ SFComponent dgn(int n) {
        return this.dgq(n);
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.pmb();
    }

    @Override
    protected /* synthetic */ SFComponent aic(int n, int n2) {
        return this.aii(n, n2);
    }
}

