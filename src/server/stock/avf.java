// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class avf {
    private final eys bki = new eys();
    public final hbe bkj;
    private SFGUID abu;
    private hbe bkk;
    private hbe bkl;
    private lzk aFm;
    private SFColorRGBA bkm;
    private int kS;
    private float Ld;
    private float bkn;

    public avf(hbe hbe2) {
        this.bkj = hbe2;
    }

    public final gve gO() {
        return this.bki;
    }

    public final SFGUID Fd() {
        return this.abu;
    }

    public final hbe Fe() {
        return this.bkk == null ? lns.loC : this.bkk;
    }

    public final hbe Ff() {
        return this.bkl == null ? lns.loC : this.bkl;
    }

    public final lzk Fg() {
        return this.aFm == null ? lzk.lEn : this.aFm;
    }

    public final SFColorRGBA Fh() {
        return this.bkm == null ? SFColorRGBA.COLORSHIFT_NEUTRAL : this.bkm;
    }

    public final int getAlignment() {
        return this.kS;
    }

    public final float Fi() {
        return this.Ld;
    }

    public final float Fj() {
        return this.bkn;
    }

    public final void a(SFGUID sFGUID, hbe hbe2, hbe hbe3, hbe hbe4, lzk lzk2, SFColorRGBA sFColorRGBA, int n2, float f2, float f3) {
        assert (this.bkj.k(hbe2));
        boolean bl2 = false;
        if (!eoq.f(this.abu, sFGUID)) {
            this.abu = sFGUID;
            bl2 = true;
        }
        if (!eoq.f(hbe3, this.bkk)) {
            this.bkk = hbe3;
            bl2 = true;
        }
        if (!eoq.f(hbe4, this.bkl)) {
            this.bkl = hbe4;
            bl2 = true;
        }
        if (!lzk.a(lzk2, this.aFm)) {
            this.aFm = lzk2;
            bl2 = true;
        }
        if (!SFColorRGBA.equals(this.bkm, sFColorRGBA)) {
            this.bkm = sFColorRGBA;
            bl2 = true;
        }
        if (this.kS != n2) {
            this.kS = n2;
            bl2 = true;
        }
        if (this.Ld != f2) {
            this.Ld = f2;
            bl2 = true;
        }
        if (this.bkn != f3) {
            this.bkn = f3;
            bl2 = true;
        }
        if (bl2) {
            this.bki.aKM();
        }
    }

    public boolean a(avf avf2) {
        return this.abu.equals(avf2.abu);
    }

    public boolean equals(Object object) {
        if (object instanceof avf) {
            return this.a((avf)object);
        }
        assert (false) : object;
        return false;
    }

    public int hashCode() {
        return this.abu.hashCode();
    }
}

