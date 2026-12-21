// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dhr
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bne erC;

    dhr(bne bne2) {
        this.erC = bne2;
    }

    public void b(dim dim2) {
        if (!s && bne.a(this.erC) != null) {
            throw new AssertionError();
        }
        if (!s && dim2.eso == -1) {
            throw new AssertionError();
        }
        bie bie2 = bie.hP(dim2.eso);
        bne.a(this.erC, dim2.cC(), bie2);
    }

    static {
        s = !bne.class.desiredAssertionStatus();
    }
}

