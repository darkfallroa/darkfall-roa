// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class icf {
    public final bsp Vh;
    public final evp eqb;
    public final lzk gjA;
    public final lzk cId;
    public final int gjB;
    public final int gjC;
    public final lzk gjD;
    public final SFColorRGBA gjE;
    static final /* synthetic */ boolean s;

    public icf(bsp bsp2, evp evp2, lzk lzk2, lzk lzk3, int n2, int n3, lzk lzk4, SFColorRGBA sFColorRGBA) {
        if (!s && bsp2 == null) {
            throw new AssertionError();
        }
        if (!s && evp2 == null) {
            throw new AssertionError();
        }
        if (!s && lzk2 == null) {
            throw new AssertionError();
        }
        if (!s && lzk3 == null) {
            throw new AssertionError();
        }
        if (!s && n2 <= 0) {
            throw new AssertionError();
        }
        if (!s && n3 < 0) {
            throw new AssertionError();
        }
        if (!s && lzk4 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.Vh = bsp2;
        this.eqb = evp2;
        this.gjA = lzk2;
        this.cId = lzk3;
        this.gjB = n2;
        this.gjC = n3;
        this.gjD = lzk4;
        this.gjE = sFColorRGBA;
    }

    static {
        s = !ins.class.desiredAssertionStatus();
    }
}

