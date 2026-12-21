// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class law
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ how kTq;

    law(how how2) {
        this.kTq = how2;
    }

    public void e(ny ny2) {
        cld cld2 = (cld)how.a(this.kTq).get(ny2.gJ());
        SFGUID sFGUID = ny2.GC();
        ieo ieo2 = (ieo)how.b(this.kTq).get(sFGUID);
        if (cld2 == null && !s && !kax.bz(cld2)) {
            throw new AssertionError();
        }
        if (ieo2 == null) {
            return;
        }
        ieo2.b(ny2, cld2);
    }

    static {
        s = !how.class.desiredAssertionStatus();
    }
}

