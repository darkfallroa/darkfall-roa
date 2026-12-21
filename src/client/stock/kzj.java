// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kzj {
    public final kze bawd;
    public final nkh bawe;
    public final SFColorRGBA bawf;
    public final int bawg;
    public final kwy bawh;
    public final kwy bawi;
    static final /* synthetic */ boolean bawj;

    public kzj(kze kze2, nkh nkh2, SFColorRGBA sFColorRGBA, int n, kwy kwy2, kwy kwy3) {
        if (!bawj && kze2 == null) {
            throw new AssertionError();
        }
        if (!bawj && nkh2 == null) {
            throw new AssertionError();
        }
        if (!bawj && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!bawj && n < 0) {
            throw new AssertionError();
        }
        if (!bawj && kwy2 == null) {
            throw new AssertionError();
        }
        if (!bawj && kwy3 == null) {
            throw new AssertionError();
        }
        this.bawd = kze2;
        this.bawe = nkh2;
        this.bawf = sFColorRGBA;
        this.bawg = n;
        this.bawh = kwy2;
        this.bawi = kwy3;
    }

    static {
        bawj = !kzh.class.desiredAssertionStatus();
    }
}

