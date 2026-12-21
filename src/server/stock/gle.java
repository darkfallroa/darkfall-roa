// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class gle {
    public final kvn aj;
    public final lzk hsg;
    public final SFColorRGBA hsh;
    public final int hsi;
    public final evp hsj;
    public final evp hsk;
    public final int dEF;
    public final int dEG;
    public final int dEH;
    public final int dEI;
    static final /* synthetic */ boolean s;

    public gle(kvn kvn2, lzk lzk2, SFColorRGBA sFColorRGBA, int n2, evp evp2, evp evp3, int n3, int n4, int n5, int n6) {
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
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        if (!s && evp3 == null) {
            throw new AssertionError();
        }
        this.aj = kvn2;
        this.hsg = lzk2;
        this.hsh = sFColorRGBA;
        this.hsi = n2;
        this.hsj = evp2;
        this.hsk = evp3;
        this.dEF = n3;
        this.dEG = n4;
        this.dEH = n5;
        this.dEI = n6;
    }

    static {
        s = !lsk.class.desiredAssertionStatus();
    }
}

