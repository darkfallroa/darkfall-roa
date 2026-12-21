// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lpz
extends lpw {
    public static final int behu = 0;
    public static final int behv = 1;
    public static final int behw = 2;
    public static final int behx = 0;
    public static final int behy = 1;
    public static final int behz = 2;
    public static final int beia = 3;
    public static final int beib = 4;
    public static final int beic = 5;
    public static final int beid = 6;
    public static final int beie = 7;
    public static final int beif = 1;
    public static final int beig = 2;
    public static final int beih = 4;
    public static final int beii = 8;
    public static final int beij = 16;
    public static final int beik = 32;
    public static final int beil = 64;
    public static final int beim = 128;
    private SFGUID DeviceGUID;
    private SFGUID dhk;
    private int bein;
    private int aixb;

    public static lpz aan(ndj ndj2) {
        return (lpz)ndj2.atl(2);
    }

    lpz() {
    }

    public SFGUID qks() {
        return this.DeviceGUID;
    }

    public void blj(SFGUID sFGUID) {
        this.DeviceGUID = sFGUID;
    }

    public int qku() {
        return this.bein;
    }

    public void dkz(int n) {
        this.bein = n;
    }

    public int qkv() {
        return this.aixb;
    }

    public void dla(int n) {
        this.aixb = n;
    }

    public SFGUID qkw() {
        return this.dhk;
    }

    public void bll(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }
}

