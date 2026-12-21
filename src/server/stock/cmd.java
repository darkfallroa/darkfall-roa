// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cmd
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bcs dJa;

    cmd(bcs bcs2) {
        this.dJa = bcs2;
    }

    @Override
    public final void w() {
        if (!s && !bcs.d(this.dJa)) {
            throw new AssertionError();
        }
        bcs.h(this.dJa);
    }

    static {
        s = !bcs.class.desiredAssertionStatus();
    }
}

