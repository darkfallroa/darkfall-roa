// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class eig {
    public static final eig fnf = new eig(lzk.lEn.ang.W, lzk.lEn.ang.H, "", "");
    public final SFSize ang;
    private final lzk fng;
    private final lzk fnh;

    public eig(int n2, int n3, String string, String string2, boolean bl2, boolean bl3) {
        SFSize sFSize;
        assert (string != null);
        assert (string2 != null);
        SFPoint sFPoint = SFPoint.ZERO;
        this.ang = sFSize = new SFSize(n2, n3);
        this.fng = new lzk(sFPoint, sFSize, string, bl2, bl3);
        this.fnh = new lzk(sFPoint, sFSize, string2, bl2, bl3);
    }

    public eig(lzk lzk2) {
        this(lzk2.ang.W, lzk2.ang.H, lzk2.Name, lzk2.Name, lzk2.lEo, lzk2.lEp);
    }

    public eig(int n2, int n3, String string, String string2) {
        this(n2, n3, string, string2, false, false);
    }

    public lzk qw(int n2) {
        switch (n2) {
            case 0: {
                return this.fng;
            }
            case 1: {
                return this.fnh;
            }
        }
        assert (false);
        return this.fnh;
    }

    public String toString() {
        return null;
    }
}

