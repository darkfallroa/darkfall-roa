// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fzd
extends fzb {
    public int aiph = 0;

    fzd() {
        super(16386);
    }

    public static fzd aaf(ndj ndj2, SFGUID sFGUID, int n) {
        fzd fzd2 = (fzd)ndj2.atl(16386);
        fzd2.bfa(sFGUID);
        fzd2.aiph = n;
        return fzd2;
    }
}

