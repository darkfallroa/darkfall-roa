// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class qdv {
    public final boolean akbp;
    public final SFGUID acko;
    public final int cdzx;
    public final boolean cdzy;
    public final String cdzz;
    public final String ceaa;
    public final int[] aiby;
    public final SFGUID[] ceab;
    public final String[] ceac;
    public final boolean[] aibd;
    public final int aiad;

    public qdv(boolean bl, SFGUID sFGUID, int n, boolean bl2, String string, String string2, int[] nArray, SFGUID[] sFGUIDArray, String[] stringArray, boolean[] blArray, int n2) {
        this.akbp = bl;
        this.acko = sFGUID;
        this.cdzx = n;
        this.cdzy = bl2;
        this.cdzz = string;
        this.ceaa = string2;
        this.aiby = nArray;
        this.ceab = sFGUIDArray;
        this.ceac = stringArray;
        this.aibd = blArray;
        this.aiad = n2;
    }

    public static qdv utu() {
        return new qdv(false, null, -1, false, null, null, null, null, null, null, 0);
    }
}

