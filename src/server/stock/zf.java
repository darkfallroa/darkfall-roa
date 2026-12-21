// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class zf
implements kii {
    static final /* synthetic */ boolean s;
    final /* synthetic */ py Zm;

    zf(py py2) {
        this.Zm = py2;
    }

    @Override
    public final boolean cO() {
        if (!s && !py.b(this.Zm)) {
            throw new AssertionError();
        }
        py.a(this.Zm, py.a(this.Zm) * -1.0);
        return true;
    }

    static {
        s = !py.class.desiredAssertionStatus();
    }
}

