// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kkp
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ecp kyY;

    kkp(ecp ecp2) {
        this.kyY = ecp2;
    }

    @Override
    public final void w() {
        if (!s && !ecp.a(this.kyY)) {
            throw new AssertionError();
        }
        if (!ecp.b(this.kyY)) {
            ecp.a(this.kyY, ecp.c(this.kyY).Uy().getCaretPosition());
        }
    }

    static {
        s = !ecp.class.desiredAssertionStatus();
    }
}

