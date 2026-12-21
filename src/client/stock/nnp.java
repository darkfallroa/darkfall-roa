// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nnp
implements Cloneable {
    private int bvca = 1;
    private double bvcb;
    private double bvcf;
    private double bvcg;
    private boolean bvch = false;
    private boolean bvci = false;
    private double bvcj = 0.0;
    private double bvck = 0.0;

    public int spu() {
        return this.bvca;
    }

    public void dzq(int n) {
        this.bvca = n;
    }

    public double spt() {
        return this.bvcb;
    }

    public void ajj(double d) {
        this.bvcb = d;
    }

    public double sps() {
        return this.bvcf;
    }

    public void aji(double d) {
        this.bvcf = d;
    }

    public double spp() {
        return this.bvcg;
    }

    public void ajf(double d) {
        this.bvcg = d;
    }

    public String toString() {
        return "Dur [" + this.bvcb + "], Delay[" + this.bvcf + ", StartPoint[" + this.bvcg + "]";
    }

    public boolean spw() {
        return this.bvch;
    }

    public void bqa(boolean bl) {
        this.bvch = bl;
    }

    public boolean spv() {
        return this.bvci;
    }

    public void bpz(boolean bl) {
        this.bvci = bl;
    }

    public double spr() {
        return this.bvcj;
    }

    public void ajh(double d) {
        this.bvcj = d;
    }

    public double spq() {
        return this.bvck;
    }

    public void ajg(double d) {
        this.bvck = d;
    }

    protected final Object clone() {
        nnp nnp2 = (nnp)super.clone();
        return nnp2;
    }
}

