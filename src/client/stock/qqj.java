// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class qqj {
    public final int chcv;
    public final SFGUID chcw;
    public final String chcx;
    public final String chcy;
    public final String[] chcz;
    public final long chda;
    public final int chdb;
    public final String chdc;

    qqj(int n, SFGUID sFGUID, String string, String string2, String[] stringArray, long l, int n2, String string3) {
        this.chcv = n;
        this.chcw = sFGUID;
        this.chcx = string;
        this.chcy = string2;
        this.chcz = stringArray == null ? jpo.chci : stringArray;
        this.chda = l;
        this.chdb = n2 < 1 ? 1 : n2;
        this.chdc = string3;
    }
}

