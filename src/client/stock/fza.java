// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fza
extends fzb {
    public int aiph = 0;

    fza() {
        super(16385);
    }

    public static fza aae(ndj ndj2, SFGUID sFGUID, int n) {
        fza fza2 = (fza)ndj2.atl(16385);
        fza2.bfa(sFGUID);
        fza2.aiph = n;
        return fza2;
    }
}

