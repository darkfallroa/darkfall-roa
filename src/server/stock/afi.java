// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class afi
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ di apa;

    afi(di di2) {
        this.apa = di2;
    }

    public void a(ech ech2) {
        if (!s && !di.a(this.apa)) {
            throw new AssertionError();
        }
        di.a(this.apa, ech2.fei);
        di.b(this.apa).aKM();
    }

    static {
        s = !di.class.desiredAssertionStatus();
    }
}

