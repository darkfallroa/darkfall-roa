// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

class kiu
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ knd kuu;

    kiu(knd knd2) {
        this.kuu = knd2;
    }

    @Override
    public final void w() {
        if (!s && !knd.a(this.kuu)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList(knd.b(this.kuu));
        for (hcz hcz2 : arrayList) {
            hcz2.w();
        }
        if (!knd.c(this.kuu)) {
            knd.e(this.kuu).setDuration(knd.d(this.kuu).aEv());
            knd.a(this.kuu, true);
        }
    }

    static {
        s = !knd.class.desiredAssertionStatus();
    }
}

