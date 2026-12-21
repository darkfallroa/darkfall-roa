// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class nki {
    public static final nki btyb = new nki(nkh.btxu.btxx.W, nkh.btxu.btxx.H, "", "");
    public final SFSize btyc;
    private final nkh btyd;
    private final nkh btye;

    public nki(int n, int n2, String string, String string2, boolean bl, boolean bl2) {
        SFSize sFSize;
        assert (string != null);
        assert (string2 != null);
        SFPoint sFPoint = SFPoint.ZERO;
        this.btyc = sFSize = new SFSize(n, n2);
        this.btyd = new nkh(sFPoint, sFSize, string, bl, bl2);
        this.btye = new nkh(sFPoint, sFSize, string2, bl, bl2);
    }

    public nki(nkh nkh2) {
        this(nkh2.btxx.W, nkh2.btxx.H, nkh2.btxv, nkh2.btxv, nkh2.btxy, nkh2.btxz);
    }

    public nki(int n, int n2, String string, String string2) {
        this(n, n2, string, string2, false, false);
    }

    public nkh dyk(int n) {
        switch (n) {
            case 0: {
                return this.btyd;
            }
            case 1: {
                return this.btye;
            }
        }
        assert (false);
        return this.btye;
    }

    public String toString() {
        return null;
    }
}

