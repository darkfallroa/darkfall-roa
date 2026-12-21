// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hff
extends hfg {
    public byte[] akmo = null;
    public int Sequence = 0;
    public byte jeu = 0;
    public static final byte akmp = 1;
    public static final byte akmq = 2;
    public static final byte cqzg = 4;
    public static final byte cqzh = 8;

    public hff() {
        super(33793);
    }

    public static hff aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, byte[] byArray, int n, byte by) {
        hff hff2 = (hff)ndj2.atl(33793);
        hff2.aok = sFGUID;
        hff2.ssa = sFGUID2;
        hff2.akmo = byArray;
        hff2.Sequence = n;
        hff2.jeu = by;
        return hff2;
    }
}

