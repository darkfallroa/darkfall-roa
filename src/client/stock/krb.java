// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krb
extends kqw {
    private boolean Initialized;
    private SFPoint axng;
    int azsr;
    int azsp;
    int azss;
    int azst;
    Insets azsu;

    public int plu() {
        return this.azsr;
    }

    public void dgh(int n) {
        this.azsr = n;
    }

    public int plt() {
        return this.azsp;
    }

    public void dgg(int n) {
        this.azsp = n;
    }

    public int plv() {
        return this.azss;
    }

    public void dgi(int n) {
        this.azss = n;
    }

    public int plw() {
        return this.azst;
    }

    public void dgj(int n) {
        this.azst = n;
    }

    public krb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this(kbr2, string, sFPoint, sFSize, 1, 0, 0, 0, new Insets(0, 0, 0, 0));
    }

    protected krb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, int n, int n2, int n3, int n4, Insets insets) {
        super(kbr2, string, sFPoint, sFSize);
        this.azss = n;
        this.azst = n2;
        this.azsr = n3;
        this.azsp = n4;
        this.azsu = insets;
    }

    @Override
    protected void aaa(boolean bl, SFComponent sFComponent, int n) {
        super.aaa(bl, sFComponent, n);
        this.plq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void plq() {
        int n = this.azsr;
        int n2 = this.azsp;
        int n3 = this.oxp().size();
        int n4 = this.azss;
        int n5 = this.azst;
        if (n3 == 0) {
            return;
        }
        if (n4 > 0) {
            n5 = (n3 + n4 - 1) / n4;
        } else {
            n4 = (n3 + n5 - 1) / n5;
        }
        int n6 = this.ovt() - (this.azsu.left + this.azsu.right);
        int n7 = this.ovu() - (this.azsu.top + this.azsu.bottom);
        n6 = (n6 - (n5 - 1) * 5) / n5;
        n7 = (n7 - (n4 - 1) * 5) / n4;
        int n8 = 0;
        int n9 = this.azsu.left;
        while (n8 < n5) {
            int n10 = 0;
            int n11 = this.azsu.top;
            while (n10 < n4) {
                int n12 = n10 * n5 + n8;
                if (n12 < n3) {
                    ((SFComponent)this.oxp().get(n12)).aaj(n9, n11, n6, n7);
                }
                ++n10;
                n11 += n7 + n2;
            }
            ++n8;
            n9 += n6 + n;
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

