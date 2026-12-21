// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class cnh
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ hka dNJ;

    cnh(hka hka2) {
        this.dNJ = hka2;
    }

    @Override
    public final boolean cO() {
        if (!s && !hka.c(this.dNJ)) {
            throw new AssertionError();
        }
        this.dNJ.d(SFDirection1D.FORWARD);
        return true;
    }

    static {
        s = !hka.class.desiredAssertionStatus();
    }
}

