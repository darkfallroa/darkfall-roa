// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class jou
extends gzh {
    static final /* synthetic */ boolean s;

    public jou(ge ge2) {
        super(ge2);
    }

    @Override
    public int getFieldCount() {
        return 2;
    }

    public String e(eqi eqi2, int n2) {
        switch (n2) {
            case 0: {
                return eqi2.bup;
            }
            case 1: {
                return eqi2.i(eqi2.Se()).toString();
            }
        }
        if (!s) {
            throw new AssertionError();
        }
        return "";
    }

    static {
        s = !lba.class.desiredAssertionStatus();
    }
}

