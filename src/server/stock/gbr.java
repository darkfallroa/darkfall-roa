// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gbr
extends jnu {
    private int hcT = 0;

    public gbr() {
        super(8003);
    }

    public int baw() {
        return this.hcT;
    }

    public void vf(int n2) {
        this.hcT = n2;
    }

    public boolean rH(int n2) {
        return (this.hcT & n2) != 0;
    }

    public void rI(int n2) {
        this.hcT |= n2;
    }

    public void rJ(int n2) {
        this.hcT &= ~n2;
    }
}

