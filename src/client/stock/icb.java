// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class icb {
    public final lbb apnh;
    public final kwy apni;
    public final nkh apnj;
    public final nkh apnk;
    public final int apnl;
    public final int apnm;
    public final nkh apnn;
    public final SFColorRGBA apno;
    static final /* synthetic */ boolean apnp;

    public icb(lbb lbb2, kwy kwy2, nkh nkh2, nkh nkh3, int n, int n2, nkh nkh4, SFColorRGBA sFColorRGBA) {
        if (!apnp && lbb2 == null) {
            throw new AssertionError();
        }
        if (!apnp && kwy2 == null) {
            throw new AssertionError();
        }
        if (!apnp && nkh2 == null) {
            throw new AssertionError();
        }
        if (!apnp && nkh3 == null) {
            throw new AssertionError();
        }
        if (!apnp && n <= 0) {
            throw new AssertionError();
        }
        if (!apnp && n2 < 0) {
            throw new AssertionError();
        }
        if (!apnp && nkh4 == null) {
            throw new AssertionError();
        }
        if (!apnp && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.apnh = lbb2;
        this.apni = kwy2;
        this.apnj = nkh2;
        this.apnk = nkh3;
        this.apnl = n;
        this.apnm = n2;
        this.apnn = nkh4;
        this.apno = sFColorRGBA;
    }

    static {
        apnp = !iav.class.desiredAssertionStatus();
    }
}

