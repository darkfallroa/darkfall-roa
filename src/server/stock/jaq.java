// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jaq
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ grc jtA;

    jaq(grc grc2) {
        this.jtA = grc2;
    }

    @Override
    public final void w() {
        if (!s && !grc.a(this.jtA)) {
            throw new AssertionError();
        }
        this.jtA.biH();
    }

    static {
        s = !grc.class.desiredAssertionStatus();
    }
}

