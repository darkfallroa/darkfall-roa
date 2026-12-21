// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class lsw {
    public final kvn aj;
    public final lzk hsg;
    public final SFColorRGBA hsh;
    public final int hsi;
    static final /* synthetic */ boolean s;

    public lsw(kvn kvn2, lzk lzk2, SFColorRGBA sFColorRGBA, int n2) {
        if (!s && kvn2 == null) {
            throw new AssertionError();
        }
        if (!s && lzk2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!s && n2 < 0) {
            throw new AssertionError();
        }
        this.aj = kvn2;
        this.hsg = lzk2;
        this.hsh = sFColorRGBA;
        this.hsi = n2;
    }

    static {
        s = !am.class.desiredAssertionStatus();
    }
}

