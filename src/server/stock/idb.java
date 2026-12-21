// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class idb
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bji iKR;

    idb(bji bji2) {
        this.iKR = bji2;
    }

    public final void a(bvg bvg2) {
        if (bvg2.baN < 0 || bvg2.baN > 3) {
            if (!s) {
                throw new AssertionError();
            }
            bji.a(this.iKR, 0.0);
        } else {
            bji.a(this.iKR, (float)(1 + bvg2.baN) * 0.25f);
            if (!(s || bji.d(this.iKR) >= 0.25 && bji.d(this.iKR) <= 1.0)) {
                throw new AssertionError((Object)(bvg2.baN + " -> " + bji.d(this.iKR)));
            }
        }
        if (bvg2.baO < 0 || bvg2.baO > 31) {
            if (!s) {
                throw new AssertionError();
            }
            bji.b(this.iKR, 0.0);
        } else {
            bji.b(this.iKR, (31.0f - (float)bvg2.baO) / 31.0f * 0.37f + 0.03f);
            if (!(s || bji.e(this.iKR) >= (double)0.03f && bji.e(this.iKR) <= (double)0.4f)) {
                throw new AssertionError((Object)(bvg2.baO + " -> " + bji.e(this.iKR)));
            }
        }
        bji.c(this.iKR, (double)bvg2.cZz / 1000.0);
        bji.a(this.iKR, bvg2.baP);
    }

    static {
        s = !bji.class.desiredAssertionStatus();
    }
}

