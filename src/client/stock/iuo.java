// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;

public class iuo {
    public final nkh asdq;
    public final SFColorRGBA asdr;
    public final nkh asds;
    public final SFColorRGBA asdt;
    public final SFPoint asdu;
    public final SFPoint asdv;
    static final /* synthetic */ boolean asdw;

    public iuo(nkh nkh2, SFColorRGBA sFColorRGBA, nkh nkh3, SFColorRGBA sFColorRGBA2, SFPoint sFPoint, SFPoint sFPoint2) {
        if (!asdw && nkh2 == null) {
            throw new AssertionError();
        }
        if (!asdw && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.asdq = nkh2;
        this.asdr = sFColorRGBA;
        this.asds = nkh3;
        this.asdt = sFColorRGBA2;
        this.asdu = sFPoint;
        this.asdv = sFPoint2;
    }

    static {
        asdw = !iun.class.desiredAssertionStatus();
    }
}

