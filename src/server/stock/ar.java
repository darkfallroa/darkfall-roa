// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class ar
extends jjz {
    private final asu bh;
    static final /* synthetic */ boolean s;

    public ar(asu asu2) {
        super(asu2);
        this.bh = asu2;
    }

    protected SFColorRGBA a(bie bie2, String string, int n2, int n3, SFColorRGBA sFColorRGBA) {
        if (!s && !kax.bz(string, new Integer(n2 + n3))) {
            throw new AssertionError();
        }
        return sFColorRGBA;
    }

    static {
        s = !asu.class.desiredAssertionStatus();
    }
}

