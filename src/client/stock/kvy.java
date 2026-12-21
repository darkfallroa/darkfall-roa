// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvy
extends kra {
    private final SFGuiDarkfall balr;
    private final laz bals;
    private lbe[] balt = new lbe[0];
    private kwe[] balu = new kwe[0];
    private kwb balv;
    private int[] balw = new int[]{5, 5, 5, 5};
    private nfo balx = new nfo();
    nke baly = new nke();
    private IObserverTableHeaderButton balz = new kvz(this);

    public kvy(SFGuiDarkfall sFGuiDarkfall, laz laz2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.balr = sFGuiDarkfall;
        this.bals = laz2;
        if (kwy2 != null) {
            this.balv = new kwb(sFGuiDarkfall, "header", new SFSize(sFSize.W, 38), kwy2);
            this.aal(this.balv);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.beu(true);
    }

    @Override
    public void cne() {
        this.beu(false);
        super.cne();
    }

    @Override
    public void aal(int n, int n2, int n3, int n4) {
        this.balw = new int[]{n, n2, n3, n4};
    }

    public void aay(int n, String string) {
        this.balt[n].setText(string);
    }

    public void aaa(lbe[] lbeArray) {
        this.balt = lbeArray;
        for (int i = 0; i < this.balt.length; ++i) {
            this.balt[i].cxw(i);
        }
        if (this.balv != null) {
            this.balv.aab(lbeArray);
        }
        this.mag();
        this.balx.say();
    }

    public void acq(int[] nArray) {
        if (this.balv != null) {
            this.balv.acr(nArray);
        }
    }

    public void aaa(kwe[] kweArray) {
        this.balu = kweArray;
        boolean bl = false;
        for (kwe kwe2 : kweArray) {
            kwe2.acr(this.balw);
            this.aal(kwe2);
        }
        this.imx();
        this.mag();
        this.balx.say();
    }

    public void ppq() {
        for (kwe kwe2 : this.balu) {
            kwe2.ous();
        }
        this.balu = new kwe[0];
        this.imx();
        this.mag();
        this.balx.say();
    }

    public void aaa(kwe kwe2) {
        this.aal(kwe2);
        this.mag();
        this.balx.say();
    }

    public nfo ppr() {
        return this.balx;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    public nke pps() {
        return this.baly;
    }

    public void aaz(int n, String string) {
        if (this.balv == null) {
            return;
        }
        this.balv.aba(n, string);
    }

    public void dhm(int n) {
        int n2;
        this.ddw(n);
        if (this.balv != null) {
            this.balv.dhm(n);
        }
        for (kwe kwe2 : this.balu) {
            kwe2.dhm(n);
        }
        int n3 = n2 = this.balv == null ? 0 : this.balv.ovu();
        if (this.balu != null) {
            for (kwe kwe3 : this.balu) {
                n2 += kwe3.ovu();
            }
        }
        this.ddx(n2 + 10);
        this.mag();
        this.balx.say();
    }

    private void imx() {
        int n;
        int n2 = n = this.balv == null ? 0 : this.balv.ovu();
        if (this.balu != null) {
            for (kwe kwe2 : this.balu) {
                n += kwe2.ovu();
            }
        }
        this.ddx(n + 50);
    }

    private void beu(boolean bl) {
        if (this.balv != null) {
            this.balv.pps().aaa(bl, this.balz);
        }
    }
}

