// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class num
extends nui {
    public static final int bvtv = 0;
    public static final int bvtw = 1;
    public static final int bvtx = 2;
    public static final int bvty = 0;
    public static final int bvtz = 1;
    public static final int bvua = 2;
    public static final int bvub = 3;
    public static final int bvuc = 4;
    public static final int bvud = 5;
    public static final int bvue = 6;
    public static final int bvuf = 1;
    public static final int bvug = 2;
    public static final int bvuh = 4;
    public static final int bvui = 8;
    public static final int bvuj = 16;
    public static final int bvuk = 32;
    public static final int bvul = 64;
    private int bein;
    private int aixb;
    private SFGUID dhk;

    public static num aar(ndj ndj2) {
        num num2 = (num)ndj2.atl(4);
        return num2;
    }

    num() {
    }

    public int qku() {
        return this.bein;
    }

    public void dkz(int n) {
        this.bein = n;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }

    public int qkv() {
        return this.aixb;
    }

    public void dla(int n) {
        this.aixb = n;
    }
}

