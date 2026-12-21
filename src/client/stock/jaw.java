// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class jaw
extends kzu {
    private final jau atbu;
    static final /* synthetic */ boolean atbv;

    public jaw(jau jau2) {
        super(jau2);
        this.atbu = jau2;
    }

    protected SFColorRGBA aaa(hsa hsa2, String string, int n, int n2, SFColorRGBA sFColorRGBA) {
        if (!atbv && !nfe.ahn(string, new Integer(n + n2))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        atbv = !jau.class.desiredAssertionStatus();
    }
}

