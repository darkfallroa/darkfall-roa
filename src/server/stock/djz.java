// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class djz
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ kcd esZ;

    djz(kcd kcd2) {
        this.esZ = kcd2;
    }

    @Override
    public final void w() {
        if (!s && !kcd.a(this.esZ)) {
            throw new AssertionError();
        }
        kcd.b(this.esZ);
    }

    static {
        s = !kcd.class.desiredAssertionStatus();
    }
}

