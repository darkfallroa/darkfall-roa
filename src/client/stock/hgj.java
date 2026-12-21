// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgj
extends hge {
    public static final int akqm = 1;
    public static final int akqn = 2;
    public static final int akqo = 3;
    public static final int akqp = 4;
    public static final int akqq = 5;
    private int akqr = 0;
    private int aafq = 0;
    private SFGUID dpj = null;

    hgj() {
        super(4102);
    }

    public int lsq() {
        return this.akqr;
    }

    public void cvo(int n) {
        this.akqr = n;
    }

    public SFGUID kev() {
        return this.dpj;
    }

    public void bjs(SFGUID sFGUID) {
        this.dpj = sFGUID;
    }

    public int kca() {
        return this.aafq;
    }

    public void cfu(int n) {
        this.aafq = n;
    }
}

