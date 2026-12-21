// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class eau
extends gzh {
    static final /* synthetic */ boolean s;

    public eau() {
        super(new ge());
    }

    @Override
    public int getFieldCount() {
        return 3;
    }

    public String a(cfn cfn2, int n2) {
        switch (n2) {
            case 0: {
                return cfn2.Name;
            }
            case 1: {
                return cfn2.dCn.getName();
            }
            case 2: {
                return cfn2.dCo == null ? "null" : cfn2.dCo.aqY();
            }
        }
        if (!s) {
            throw new AssertionError();
        }
        return "";
    }

    static {
        s = !lsk.class.desiredAssertionStatus();
    }
}

