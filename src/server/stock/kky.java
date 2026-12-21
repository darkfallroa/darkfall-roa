// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class kky
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ecp kyY;

    kky(ecp ecp2) {
        this.kyY = ecp2;
    }

    @Override
    public final boolean cO() {
        if (!s && !ecp.a(this.kyY)) {
            throw new AssertionError();
        }
        ecp.a(this.kyY, SFDirection1D.BACKWARD);
        return true;
    }

    static {
        s = !ecp.class.desiredAssertionStatus();
    }
}

