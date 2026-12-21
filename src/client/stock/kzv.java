// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kzv {
    public final kze bayn;
    public final nkh bayo;
    public final SFColorRGBA bayp;
    public final int bayq;
    static final /* synthetic */ boolean bayr;

    public kzv(kze kze2, nkh nkh2, SFColorRGBA sFColorRGBA, int n) {
        if (!bayr && kze2 == null) {
            throw new AssertionError();
        }
        if (!bayr && nkh2 == null) {
            throw new AssertionError();
        }
        if (!bayr && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!bayr && n < 0) {
            throw new AssertionError();
        }
        this.bayn = kze2;
        this.bayo = nkh2;
        this.bayp = sFColorRGBA;
        this.bayq = n;
    }

    static {
        bayr = !kzs.class.desiredAssertionStatus();
    }
}

