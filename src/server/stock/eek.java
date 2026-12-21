// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class eek
extends gyr {
    private final hcz fgz = new hto(this);
    private final lzf bbW;
    private final gq cnO;
    private List fgA;
    private final hvb QU;
    static final /* synthetic */ boolean s;

    public eek(lzf lzf2, gq gq2) {
        this(lzf2, gq2, new hvb());
    }

    private eek(lzf lzf2, gq gq2, hvb hvb2) {
        super(2, hvb2);
        this.bbW = lzf2;
        this.cnO = gq2;
        this.QU = hvb2;
        this.k(true);
        this.refresh();
    }

    public final void dispose() {
        this.k(false);
    }

    public bet pX(int n2) {
        if (!(s || n2 >= 0 && n2 < this.fgA.size())) {
            throw new AssertionError(n2);
        }
        return (bet)this.fgA.get(n2);
    }

    public boolean a(int n2, bet bet2) {
        if (!s && !kax.bz(bet2, new Integer(n2))) {
            throw new AssertionError();
        }
        return false;
    }

    public String a(bet bet2, int n2) {
        if (!(s || n2 >= 0 && n2 < 2)) {
            throw new AssertionError();
        }
        switch (n2) {
            case 0: {
                hbe hbe2 = bet2.KQ();
                return hbe2.h();
            }
            case 1: {
                lmh lmh2 = this.bbW.e(bet2);
                hbe hbe3 = lmh2 == null ? eab.eNV : lmh2.KQ();
                return hbe3.h();
            }
        }
        if (!s) {
            throw new AssertionError(n2);
        }
        return null;
    }

    private void refresh() {
        this.fgA = new ArrayList(this.bbW.a(this.cnO));
        Collections.sort(this.fgA);
        this.QU.AX(this.fgA.size());
        this.pw.aKM();
    }

    private void k(boolean bl2) {
        this.bbW.gO().a(bl2, this.fgz);
    }

    static /* synthetic */ void a(eek eek2) {
        eek2.refresh();
    }

    static {
        s = !atf.class.desiredAssertionStatus();
    }
}

