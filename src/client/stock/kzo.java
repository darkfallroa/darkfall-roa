// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzo
extends kzf {
    private kzp[] baxg = new kzp[0];
    private int[] baxh;
    private int baxi;
    final kzr baxj;
    private final lgj baxk;
    SFGuiDarkfall anzq;
    private List baxl = new ArrayList();

    public kzo(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kzr kzr2, nky nky2, int[] nArray) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, kzr2, new lgk(nky2, 2), nArray);
    }

    private kzo(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kzr kzr2, lgj lgj2, int[] nArray) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kzr2.baxy, lgj2, nArray);
        this.anzq = sFGuiDarkfall;
        this.baxj = kzr2;
        this.baxk = lgj2;
    }

    public void abt(hsc hsc2) {
        this.baxl.add(hsc2);
    }

    public void nqs() {
        this.baxk.pwj();
    }

    @Override
    public void lxy() {
        super.lxy();
    }

    @Override
    public void mug() {
        super.mug();
    }

    @Override
    public void muh() {
        super.muh();
    }

    @Override
    public void lzu() {
        for (kzp kzp2 : this.baxg) {
            kzp2.lzu();
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        for (kzp kzp2 : this.baxg) {
            kzp2.aao(this.ovl());
        }
    }

    @Override
    protected void aab(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9 = n3 - n;
        hsc hsc2 = (hsc)this.dhx(n + n9);
        if (this.baxg.length < n9) {
            return;
        }
        if (this.baxg[n9] == null) {
            this.baxg[n9] = new kzp(this, n9);
        }
        this.baxh[0] = n7 - this.baxi;
        this.baxg[n9].aaa(hsc2, n + n9, n5, n6, this.baxh, n7, n8);
    }

    protected int aaa(int n, hsc hsc2) {
        return 64;
    }

    @Override
    protected void aag(int n, int n2, int n3, int n4) {
        int n5 = n3 - n + 1;
        int n6 = this.baxg.length;
        if (n5 != n6) {
            for (int i = n5; i < n6; ++i) {
                this.baxg[i].dispose();
                this.baxg[i] = null;
            }
            kzp[] kzpArray = new kzp[n5];
            System.arraycopy(this.baxg, 0, kzpArray, 0, Math.min(n6, n5));
            this.baxg = kzpArray;
        }
        int n7 = this.bavf.nqw();
        this.baxh = new int[n7];
        this.baxi = 0;
        for (int i = 1; i < this.baxh.length; ++i) {
            int n8;
            this.baxh[i] = n8 = this.aan(SFDimension.HORIZONTAL, i);
            this.baxi += n8;
        }
        super.aag(n, n2, n3, n4);
    }

    @Override
    protected /* synthetic */ int aaf(int n, Object object) {
        return this.aaa(n, (hsc)object);
    }
}

