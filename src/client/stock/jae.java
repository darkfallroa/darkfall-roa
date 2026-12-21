// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class jae
extends kzu {
    private final jac asza;
    static final /* synthetic */ boolean aszb;

    public jae(jac jac2) {
        super(jac2);
        this.asza = jac2;
    }

    protected SFColorRGBA aaa(hsc hsc2, String string, int n, int n2, SFColorRGBA sFColorRGBA) {
        if (!aszb && !nfe.ahn(string, new Integer(n + n2))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        aszb = !jac.class.desiredAssertionStatus();
    }
}

