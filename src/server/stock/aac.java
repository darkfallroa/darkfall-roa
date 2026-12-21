// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class aac
implements hcz {
    private final hwq abO;
    static final /* synthetic */ boolean s;
    final /* synthetic */ guw abP;

    public aac(guw guw2, hwq hwq2) {
        this.abP = guw2;
        this.abO = hwq2;
    }

    @Override
    public final void w() {
        if (!s && !guw.b(this.abP)) {
            throw new AssertionError();
        }
        clk clk2 = guw.c(this.abP);
        if (clk2 == null) {
            guw.a(this.abP, eab.eWW.h());
            return;
        }
        guw.a(this.abP, this.abO);
        guw.a(this.abP, clk2);
    }

    static {
        s = !guw.class.desiredAssertionStatus();
    }
}

