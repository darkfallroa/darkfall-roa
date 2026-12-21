// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dly {
    private dlr xni = null;
    private dnx xgr = null;
    private SFVector3 xnj = null;
    private nir xnk = null;
    private boolean xnl = false;
    private int hjo = 0;
    private dma xnm = null;
    private List xnn = null;

    public final dlr iye() {
        return this.xni;
    }

    public final void aaa(dlr dlr2) {
        this.xni = dlr2;
    }

    public final dnx iyf() {
        return this.xgr;
    }

    public final void aab(dnx dnx2) {
        this.xgr = dnx2;
    }

    public final SFVector3 iyg() {
        return this.xnj;
    }

    public final void afj(SFVector3 sFVector3) {
        this.xnj = sFVector3;
    }

    public final nir iyh() {
        return this.xnk;
    }

    public final void abg(nir nir2) {
        this.xnk = nir2;
    }

    public final boolean iyi() {
        return this.xnl;
    }

    public final void arp(boolean bl) {
        this.xnl = bl;
    }

    public final int iyj() {
        return this.hjo;
    }

    public final void cbh(int n) {
        this.hjo = n;
    }

    public final dma iyk() {
        return this.xnm;
    }

    public final void aaa(dma dma2) {
        this.xnm = dma2;
    }

    public final void aab(dlz dlz2) {
        if (this.xnn == null) {
            this.xnn = ner.dwb(1);
        }
        this.xnn.add(dlz2);
    }

    public final dlz[] iyl() {
        if (this.xnn == null) {
            return null;
        }
        return this.xnn.toArray(new dlz[this.xnn.size()]);
    }

    public abstract void aae(dog var1);

    public abstract boolean iym();

    public abstract dog bbs(SFGUID var1);

    public abstract void bbt(SFGUID var1);

    public abstract void bbu(SFGUID var1);
}

