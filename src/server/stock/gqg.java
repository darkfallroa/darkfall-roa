// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class gqg
extends jjz {
    private final lmm hAM;
    static final /* synthetic */ boolean s;

    public gqg(lmm lmm2) {
        super(lmm2);
        this.hAM = lmm2;
    }

    protected SFColorRGBA a(clk clk2, String string, int n2, int n3, SFColorRGBA sFColorRGBA) {
        if (!s && !kax.bz(string, new Integer(n2 + n3))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        s = !lmm.class.desiredAssertionStatus();
    }
}

