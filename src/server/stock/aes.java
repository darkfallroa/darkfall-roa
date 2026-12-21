// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class aes {
    public final SFColorRGBA anw;
    public final SFColorRGBA aq;
    public final lex anx;
    static final /* synthetic */ boolean s;

    public aes(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, lex lex2) {
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA2 == null) {
            throw new AssertionError();
        }
        if (!s && lex2 == null) {
            throw new AssertionError();
        }
        this.anw = sFColorRGBA;
        this.aq = sFColorRGBA2;
        this.anx = lex2;
    }

    static {
        s = !lvr.class.desiredAssertionStatus();
    }
}

