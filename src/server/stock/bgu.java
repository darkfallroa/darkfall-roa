// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class bgu
implements evu {
    public final bcs Ud;
    public final lzf cry;
    public final gq cnO;
    public final hbe Ou;
    public final hcz crz;

    public bgu(bcs bcs2, lzf lzf2, gq gq2, hbe hbe2, hcz hcz2) {
        this.Ud = bcs2;
        this.cry = lzf2;
        this.cnO = gq2;
        this.Ou = hbe2;
        this.crz = hcz2;
    }

    @Override
    public String zL() {
        return this.Ou.h();
    }

    @Override
    public eqi a(SFPoint sFPoint, SFSize sFSize) {
        atf atf2 = new atf(this.Ud, null, sFPoint, sFSize, this.cry, this.cnO, this.crz);
        return atf2;
    }
}

