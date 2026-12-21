// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class kzm
extends lgj {
    static final /* synthetic */ boolean bawu;

    public kzm() {
        super(new nky());
    }

    @Override
    public int nqw() {
        return 3;
    }

    public String aaa(kcn kcn2, int n) {
        switch (n) {
            case 0: {
                return kcn2.axot;
            }
            case 1: {
                return kcn2.axou.sqr();
            }
            case 2: {
                return kcn2.axov == null ? "null" : kcn2.axov.sqy();
            }
        }
        if (!bawu) {
            throw new AssertionError();
        }
        return "";
    }

    static {
        bawu = !kzk.class.desiredAssertionStatus();
    }
}

