// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class des
extends jjz {
    private final cka epI;
    static final /* synthetic */ boolean s;

    public des(cka cka2) {
        super(cka2);
        this.epI = cka2;
    }

    protected SFColorRGBA a(aur aur2, String string, int n2, int n3, SFColorRGBA sFColorRGBA) {
        if (!s && !kax.bz(string, new Integer(n2 + n3))) {
            throw new AssertionError();
        }
        boolean bl2 = cka.b(this.epI).b(cka.a(this.epI), aur2);
        if (!bl2) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(cka.c(this.epI));
        }
        return sFColorRGBA;
    }

    static {
        s = !cka.class.desiredAssertionStatus();
    }
}

