// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class exl
extends ewy {
    public static final int agio = 1;
    public static final int agip = 2;
    public static final int agiq = 3;
    public static final int agir = 4;
    private int agis = -1;
    private int agit = -1;
    private int rjq = -1;
    private SFGUID lms = null;

    exl() {
        super(18714);
    }

    public int ktt() {
        return this.agis;
    }

    public void ckl(int n) {
        this.agis = n;
    }

    public int ktu() {
        return this.agit;
    }

    public void ckm(int n) {
        this.agit = n;
    }

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }
}

