// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kyn {
    public final lbb batn;
    public final kwy bato;
    public final nkh batp;
    public final nkh batq;
    public final int batr;
    public final int bats;
    public final nkh batt;
    public final SFColorRGBA batu;
    static final /* synthetic */ boolean batv;

    public kyn(lbb lbb2, kwy kwy2, nkh nkh2, nkh nkh3, int n, int n2, nkh nkh4, SFColorRGBA sFColorRGBA) {
        if (!batv && lbb2 == null) {
            throw new AssertionError();
        }
        if (!batv && kwy2 == null) {
            throw new AssertionError();
        }
        if (!batv && nkh2 == null) {
            throw new AssertionError();
        }
        if (!batv && nkh3 == null) {
            throw new AssertionError();
        }
        if (!batv && n <= 0) {
            throw new AssertionError();
        }
        if (!batv && n2 < 0) {
            throw new AssertionError();
        }
        if (!batv && nkh4 == null) {
            throw new AssertionError();
        }
        if (!batv && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.batn = lbb2;
        this.bato = kwy2;
        this.batp = nkh2;
        this.batq = nkh3;
        this.batr = n;
        this.bats = n2;
        this.batt = nkh4;
        this.batu = sFColorRGBA;
    }

    static {
        batv = !kxb.class.desiredAssertionStatus();
    }
}

