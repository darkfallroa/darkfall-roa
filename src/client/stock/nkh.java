// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class nkh {
    public static final nkh btxu = new nkh(0, 0, "");
    public final String btxv;
    public final SFPoint btxw;
    public final SFSize btxx;
    public final boolean btxy;
    public final boolean btxz;

    public nkh(int n, int n2, int n3, int n4, String string, boolean bl, boolean bl2) {
        this(new SFPoint(n, n2), new SFSize(n3, n4), string, bl, bl2);
    }

    public nkh(SFSize sFSize, String string, boolean bl) {
        this(SFPoint.ZERO, sFSize, string, bl, bl);
    }

    public nkh(SFSize sFSize, String string) {
        this(SFPoint.ZERO, sFSize, string, false, false);
    }

    public nkh(SFPoint sFPoint, SFSize sFSize, String string) {
        this(sFPoint, sFSize, string, false, false);
    }

    public nkh(SFPoint sFPoint, SFSize sFSize, String string, boolean bl, boolean bl2) {
        assert (string != null);
        this.btxw = sFPoint;
        this.btxx = sFSize;
        this.btxv = string;
        this.btxy = bl;
        this.btxz = bl2;
    }

    public nkh(int n, int n2, String string) {
        this(SFPoint.ZERO, new SFSize(n, n2), string, false, false);
    }

    public nkh(int n, int n2, String string, boolean bl, boolean bl2) {
        this(0, 0, n, n2, string, bl, bl2);
    }

    public nkh(int n, int n2, int n3, int n4, String string) {
        this(n, n2, n3, n4, string, false, false);
    }

    public static nkh aaa(SFPersistence sFPersistence, nkh nkh2) {
        int n = sFPersistence.persist("X", nkh2.btxw.X);
        int n2 = sFPersistence.persist("Y", nkh2.btxw.Y);
        int n3 = sFPersistence.persist("W", nkh2.btxx.W);
        int n4 = sFPersistence.persist("H", nkh2.btxx.H);
        String string = sFPersistence.persist("Name", nkh2.btxv);
        if (n == nkh2.btxw.X && n2 == nkh2.btxw.Y && n3 == nkh2.btxx.W && n4 == nkh2.btxx.H && string.equals(nkh2.btxv)) {
            return nkh2;
        }
        return new nkh(n, n2, n3, n4, string);
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof nkh) {
            return this.aam((nkh)object);
        }
        return false;
    }

    public boolean aam(nkh nkh2) {
        if (!this.btxw.equals(nkh2.btxw)) {
            return false;
        }
        if (!this.btxx.aaw(nkh2.btxx)) {
            return false;
        }
        return this.btxv.equals(nkh2.btxv);
    }

    public static boolean aaa(nkh nkh2, nkh nkh3) {
        if (nkh2 == null && nkh3 == null) {
            return true;
        }
        if (nkh2 == null) {
            return false;
        }
        if (nkh3 == null) {
            return false;
        }
        return nkh2.aam(nkh3);
    }
}

