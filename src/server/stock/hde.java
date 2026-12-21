// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hde
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ed hUk;

    hde(ed ed2) {
        this.hUk = ed2;
    }

    public void b(iwk iwk2) {
        if (iwk2 instanceof ibw) {
            ed.a(this.hUk, (ibw)iwk2);
        } else if (iwk2 instanceof ejl) {
            ed.a(this.hUk, (ejl)iwk2);
        } else if (!s) {
            throw new AssertionError();
        }
    }

    static {
        s = !ed.class.desiredAssertionStatus();
    }
}

