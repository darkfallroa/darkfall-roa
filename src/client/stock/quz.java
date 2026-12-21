// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;

public class quz {
    private long cjdj;
    private SFBeneathTheRootsArenaSize cjbz;
    private int cjdk;
    private int acng;
    private int cjdl;
    private int cjdm;
    private int cjdn;
    private boolean cdpl;

    public quz(long l, SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize, int n) {
        this.cjdj = l;
        this.cjbz = sFBeneathTheRootsArenaSize;
        this.cjdk = n;
        this.cjdn = n;
    }

    public long vqe() {
        return this.cjdj;
    }

    public SFBeneathTheRootsArenaSize vns() {
        return this.cjbz;
    }

    public int vqf() {
        return this.cjdk;
    }

    public int vqg() {
        return this.acng;
    }

    public int vqh() {
        return this.cjdl;
    }

    public int vqi() {
        return this.cjdm;
    }

    public int vqj() {
        return this.cjdn;
    }

    public boolean vqk() {
        return this.cdpl;
    }

    public void bue(boolean bl) {
        this.cdpl = bl;
    }

    public void aaa(int n, boolean bl, int n2) {
        double d = 1.0 / (1.0 + Math.pow(10.0, (double)(n - this.cjdk) / 400.0));
        double d2 = bl ? 1.0 : 0.0;
        int n3 = (int)Math.round((double)n2 * (d2 - d));
        this.cjdk = Math.max(0, this.cjdk + n3);
        if (this.cjdk > this.cjdn) {
            this.cjdn = this.cjdk;
        }
        if (bl) {
            ++this.acng;
            this.cjdm = Math.max(1, this.cjdm + 1);
        } else {
            ++this.cjdl;
            this.cjdm = Math.min(-1, this.cjdm - 1);
        }
        this.cdpl = true;
    }

    public void eog(int n) {
        this.cjdk += n;
        if (this.cjdk > this.cjdn) {
            this.cjdn = this.cjdk;
        }
        this.cdpl = true;
    }

    public String toString() {
        return "Infamy[char=" + this.cjdj + " size=" + this.cjbz.getDisplayName() + " rating=" + this.cjdk + " W/L=" + this.acng + "/" + this.cjdl + " streak=" + this.cjdm + "]";
    }
}

