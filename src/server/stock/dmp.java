// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dmp
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ lx evZ;

    dmp(lx lx2) {
        this.evZ = lx2;
    }

    @Override
    public final boolean cO() {
        if (!s && !lx.a(this.evZ)) {
            throw new AssertionError();
        }
        if (!this.evZ.hX()) {
            this.evZ.hV();
        }
        return true;
    }

    static {
        s = !lx.class.desiredAssertionStatus();
    }
}

