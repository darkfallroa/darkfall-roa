// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class esq
extends erv {
    public static final int afyo = 1;
    public static final int afyp = 2;
    public static final int afyq = 3;
    public int afyr = 0;
    public int SkillType = 0;

    esq() {
        super(12810);
    }

    public static esq aaa(ndj ndj2, SFGUID sFGUID, int n, int n2) {
        esq esq2 = (esq)ndj2.atl(12810);
        esq2.bfa(sFGUID);
        esq2.afyr = n;
        esq2.SkillType = n2;
        return esq2;
    }
}

