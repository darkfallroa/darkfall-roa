// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjd
extends kay {
    private final SFGuiDarkfall ayqv;
    private laz ayqw;
    private lev ayqx;
    private Map ayqy;
    private final SFSize ayqz = new SFSize(32, 32);
    private final int ayra = 36;
    nfr ayrb = new nfr();
    private int ayrc = -1;

    public kjd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, laz laz2, lev lev2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.ayqv = sFGuiDarkfall;
        this.ayqw = laz2;
        this.ayqx = lev2;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    public void aco(int[] nArray) {
        this.pgs();
        boolean bl = false;
        this.ayqy = new HashMap();
        int n = 5;
        int n2 = 5;
        SFSize sFSize = new SFSize(this.ovt() - n * 2, 36);
        int n3 = nArray.length;
        int n4 = this.aav(n3, n2, sFSize.H);
        this.ddx(n4);
        this.ayqw.ddx(this.ovu());
        sFSize = this.ayqx.pvk().aad(SFDimension.VERTICAL) ? sFSize.ajy(-25, 0) : sFSize.ajy(-8, 0);
        int[] nArray2 = nArray;
        int n5 = nArray2.length;
        for (int i = 0; i < n5; ++i) {
            Integer n6 = nArray2[i];
            int n7 = this.ayqy.size();
            SFPoint sFPoint = new SFPoint(n, this.aav(n7, n2, sFSize.H));
            kjg kjg2 = new kjg((kbr)this.ayqv, sFPoint, sFSize, n6);
            this.aal(kjg2);
            ndk ndk2 = this.dfm(n6);
            kjg2.pti().aaa(true, ndk2);
            this.ayqy.put(kjg2, ndk2);
        }
    }

    private int aav(int n, int n2, int n3) {
        return n2 + (n2 + n3) * n;
    }

    private ndk dfm(int n) {
        return new kje(this, n);
    }

    private void pgs() {
        if (this.ayqy == null) {
            return;
        }
        for (kjg kjg2 : this.ayqy.keySet()) {
            ndk ndk2 = (ndk)this.ayqy.get(kjg2);
            kjg2.pti().aaa(false, ndk2);
            kjg2.ous();
        }
        this.ayqy.clear();
    }

    public void dfn(int n) {
        if (this.ayqy == null) {
            return;
        }
        this.ayrc = n;
        for (kjg kjg2 : this.ayqy.keySet()) {
            kjg2.dfo(n);
        }
    }

    public int pgt() {
        return this.ayrc;
    }

    public nfr pgu() {
        return this.ayrb;
    }

    public void pgv() {
        this.pgs();
    }

    @Override
    public void mug() {
        this.ayqw.owt();
        super.mug();
    }
}

