// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eua
extends euc {
    public String agbj;
    public String mfb;

    public static eua aaa(ndj ndj2, SFGUID sFGUID, String string, String string2, String string3) {
        eua eua2 = (eua)ndj2.atl(2308);
        eua2.ssa = sFGUID;
        eua2.agbj = string;
        eua2.mfb = string2;
        eua2.jtj = string3;
        return eua2;
    }

    eua() {
        super(2308);
    }
}

