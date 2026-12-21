// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eqr
extends v {
    public static final int ln = 1;
    public static final int lo = 2;
    public static final int fww = 1;
    public static final int fwx = 2;
    public static final int fwy = 4;
    private int fwz = -1;
    private int fwA = -1;
    private SFGUID[] fwB = null;
    private SFGUID dzd = null;

    eqr() {
        this.cd(515);
    }

    public int aGV() {
        return this.fwz;
    }

    public void rn(int n2) {
        this.fwz = n2;
    }

    public int aGW() {
        return this.fwA;
    }

    public void ro(int n2) {
        this.fwA = n2;
    }

    public SFGUID amg() {
        return this.dzd;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public SFGUID[] aGX() {
        return this.fwB;
    }

    public void i(SFGUID[] sFGUIDArray) {
        this.fwB = sFGUIDArray;
    }
}

