// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bzi
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ijz dqB;

    bzi(ijz ijz2) {
        this.dqB = ijz2;
    }

    @Override
    public final void w() {
        if (!s && !ijz.a(this.dqB)) {
            throw new AssertionError();
        }
        gft gft2 = ijz.b(this.dqB);
        if (gft2 == null) {
            return;
        }
        if (!ijz.b(this.dqB, gft2)) {
            this.dqB.fvt.a(this.dqB.cM().kCZ.arn);
            return;
        }
        ijz.a(this.dqB, gft2);
    }

    static {
        s = !ijz.class.desiredAssertionStatus();
    }
}

