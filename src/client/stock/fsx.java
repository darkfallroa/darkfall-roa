// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fsx
extends fsn {
    public lne aidk;

    public fsx() {
        super(2829);
    }

    public static fsx aaa(ndj ndj2, SFGUID sFGUID, lne lne2) {
        assert (sFGUID != null);
        assert (lne2 != null);
        fsx fsx2 = (fsx)ndj2.atl(2829);
        fsx2.ssa = sFGUID;
        fsx2.aidk = lne2;
        return fsx2;
    }
}

