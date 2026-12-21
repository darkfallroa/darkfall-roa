// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mmq
extends mnf {
    public static final int bmhh = 1;
    public static final int bmhi = 2;
    public static final int bmhj = 1;
    public static final int bmhk = 2;
    public static final int bmhl = 4;
    public static final int bmhm = 8;
    public static final int bmhn = 16;
    public static final int bmho = 32;
    public static final int bmhp = 64;
    public static final int bmhq = 128;
    public static final int bmhr = 256;
    public static final int bmhs = 512;
    private int bmht = -1;
    private int bmhu = -1;
    private SFGUID nkl = null;
    private int[] bmhv = null;
    private int[] bmhw = null;
    private SFGUID[] fux = null;

    mmq() {
        this.clt(516);
    }

    public int rjr() {
        return this.bmht;
    }

    public void dsv(int n) {
        this.bmht = n;
    }

    public int rjs() {
        return this.bmhu;
    }

    public void dsw(int n) {
        this.bmhu = n;
    }

    public SFGUID rjg() {
        return this.nkl;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public int[] rjt() {
        return this.bmhv;
    }

    public void acy(int[] nArray) {
        this.bmhv = nArray;
    }

    public int[] rju() {
        return this.bmhw;
    }

    public void acz(int[] nArray) {
        this.bmhw = nArray;
    }

    public SFGUID[] btb() {
        return this.fux;
    }

    public void aac(SFGUID[] sFGUIDArray) {
        this.fux = sFGUIDArray;
    }
}

