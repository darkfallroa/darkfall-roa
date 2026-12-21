// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class bjl {
    public final aes cvK;
    public final SFColorRGBA cvL;
    public final lex cvM;
    public final lex cvN;
    public final lex cvO;
    public final lex cvP;
    static final /* synthetic */ boolean s;

    public bjl(aes aes2, SFColorRGBA sFColorRGBA, lex lex2, lex lex3, lex lex4, lex lex5) {
        if (!s && aes2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!s && lex2 == null) {
            throw new AssertionError();
        }
        if (!s && lex3 == null) {
            throw new AssertionError();
        }
        if (!s && lex4 == null) {
            throw new AssertionError();
        }
        if (!s && lex5 == null) {
            throw new AssertionError();
        }
        this.cvK = aes2;
        this.cvL = sFColorRGBA;
        this.cvM = lex2;
        this.cvN = lex3;
        this.cvO = lex4;
        this.cvP = lex5;
    }

    static {
        s = !gh.class.desiredAssertionStatus();
    }
}

