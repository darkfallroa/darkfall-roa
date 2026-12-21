// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hdc
implements esj {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ed hUk;

    hdc(ed ed2) {
        this.hUk = ed2;
    }

    @Override
    public final void a(boolean bl2, cef cef2, fak fak2) {
        if (!s && cef2 == null) {
            throw new AssertionError();
        }
        if (!s && fak2 == null) {
            throw new AssertionError();
        }
        if (!s && ed.a(this.hUk).get(cef2) != (bl2 ? null : fak2)) {
            throw new AssertionError();
        }
        if (bl2) {
            ed.a(this.hUk).put(cef2, fak2);
        } else {
            ed.a(this.hUk).remove(cef2);
        }
    }

    @Override
    public final void a(boolean bl2, kdn kdn2, aum aum2) {
        if (!s && kdn2 == null) {
            throw new AssertionError();
        }
        if (!s && aum2 == null) {
            throw new AssertionError();
        }
        if (!s && ed.b(this.hUk).get(kdn2) != (bl2 ? null : aum2)) {
            throw new AssertionError();
        }
        if (bl2) {
            ed.b(this.hUk).put(kdn2, aum2);
        } else {
            ed.b(this.hUk).remove(kdn2);
        }
    }

    static {
        s = !ed.class.desiredAssertionStatus();
    }
}

