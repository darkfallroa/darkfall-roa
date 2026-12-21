// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dcq
extends dca {
    public int tnd;
    public int tne;
    public int tnf;
    public int tng;
    public dcr tnh = new dcr();

    @Override
    public Object clone() {
        dcq dcq2 = (dcq)super.clone();
        dcq2.tnh = (dcr)this.tnh.clone();
        return dcq2;
    }

    public void bpb(int n) {
        this.tnd = n;
        this.tnh.bpf(n);
    }

    public void bpc(int n) {
        this.tne = n;
        this.tnh.bpg(n);
    }

    public void bpd(int n) {
        this.tnf = n;
        this.tnh.bph(n);
    }

    public void bpe(int n) {
        this.tng = n;
        this.tnh.bpi(n);
    }
}

