// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class esg
extends erv {
    public boolean afsn = false;
    public SFGUID afxs = null;

    esg() {
        super(12808);
    }

    public static esg aaa(ndj ndj2, SFGUID sFGUID, boolean bl) {
        esg esg2 = (esg)ndj2.atl(12808);
        esg2.afsn = bl;
        esg2.afxs = esg2.aej();
        esg2.bfa(sFGUID);
        return esg2;
    }
}

