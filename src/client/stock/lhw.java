// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lhw
implements ndf {
    static final /* synthetic */ boolean bcbn;
    final /* synthetic */ lhs bcbo;

    lhw(lhs lhs2) {
        this.bcbo = lhs2;
    }

    public final void aaa(fta fta2) {
        if (fta2.aido < 0 || fta2.aido > 3) {
            if (!bcbn) {
                throw new AssertionError();
            }
            this.bcbo.bcbc = 0.0;
        } else {
            this.bcbo.bcbc = (float)(1 + fta2.aido) * 0.25f;
            if (!(bcbn || this.bcbo.bcbc >= 0.25 && this.bcbo.bcbc <= 1.0)) {
                throw new AssertionError((Object)(fta2.aido + " -> " + this.bcbo.bcbc));
            }
        }
        if (fta2.aidp < 0 || fta2.aidp > 31) {
            if (!bcbn) {
                throw new AssertionError();
            }
            this.bcbo.bcbd = 0.0;
        } else {
            this.bcbo.bcbd = (31.0f - (float)fta2.aidp) / 31.0f * 0.37f + 0.03f;
            if (!(bcbn || this.bcbo.bcbd >= (double)0.03f && this.bcbo.bcbd <= (double)0.4f)) {
                throw new AssertionError((Object)(fta2.aidp + " -> " + this.bcbo.bcbd));
            }
        }
        this.bcbo.bcbf = (double)fta2.aidu / 1000.0;
        this.bcbo.bcbe = fta2.aidq;
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fta)object);
    }

    static {
        bcbn = !lhs.class.desiredAssertionStatus();
    }
}

