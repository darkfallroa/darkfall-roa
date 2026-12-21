// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class ixb
extends gzh {
    static final /* synthetic */ boolean s;

    public ixb(ge ge2) {
        super(ge2);
    }

    @Override
    public int getFieldCount() {
        return 1;
    }

    public String a(bie bie2, int n2) {
        if (!s && n2 != 0) {
            throw new AssertionError();
        }
        return bie2.aDl().h();
    }

    static {
        s = !asu.class.desiredAssertionStatus();
    }
}

