// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dop
extends kkv {
    public static final int exS = 1;
    public static final int exT = 2;
    protected int exU = -1;
    protected int erQ = 0;
    protected int erR = 0;
    protected Integer exV = null;
    protected int exW = -1;

    public dop() {
        super(3329);
    }

    public void ov(int n2) {
        this.exU = n2;
    }

    public int arQ() {
        return this.exU;
    }

    public void a(Integer n2) {
        this.exV = n2;
        this.exW = this.exV;
    }

    public Integer arR() {
        return this.exV;
    }

    public void nT(int n2) {
        this.erQ = n2;
    }

    public int getScreenX() {
        return this.erQ;
    }

    public void nU(int n2) {
        this.erR = n2;
    }

    public int getScreenY() {
        return this.erR;
    }
}

