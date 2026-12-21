// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jas
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ grc jtA;

    jas(grc grc2) {
        this.jtA = grc2;
    }

    @Override
    public final void w() {
        if (!s && !grc.a(this.jtA)) {
            throw new AssertionError();
        }
        if (grc.b(this.jtA)) {
            grc.a(this.jtA, (eqi)this.jtA.iqK, 0.0f);
            grc.a(this.jtA, false);
            grc.a(this.jtA, (eqi)this.jtA.iqK, 1);
        }
    }

    static {
        s = !grc.class.desiredAssertionStatus();
    }
}

