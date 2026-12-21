// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dxe
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ fav eJu;

    dxe(fav fav2) {
        this.eJu = fav2;
    }

    public void a(kqz kqz2) {
        lmh lmh2;
        if (kqz2 instanceof fef) {
            lmh2 = this.eJu.a((fef)kqz2);
        } else if (kqz2 instanceof hbx) {
            lmh2 = this.eJu.a((hbx)kqz2);
        } else {
            if (!s) {
                throw new AssertionError(kqz2);
            }
            lmh2 = null;
        }
        if (lmh2 != null) {
            fav.a(this.eJu, lmh2);
            fav.c(this.eJu);
        }
    }

    static {
        s = !fav.class.desiredAssertionStatus();
    }
}

