// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kod {
    public final SFColorRGBA azjo;
    public final SFColorRGBA azjp;
    public final njs azjq;
    static final /* synthetic */ boolean azjr;

    public kod(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, njs njs2) {
        if (!azjr && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!azjr && sFColorRGBA2 == null) {
            throw new AssertionError();
        }
        if (!azjr && njs2 == null) {
            throw new AssertionError();
        }
        this.azjo = sFColorRGBA;
        this.azjp = sFColorRGBA2;
        this.azjq = njs2;
    }

    static {
        azjr = !koc.class.desiredAssertionStatus();
    }
}

