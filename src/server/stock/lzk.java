// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lzk {
    public static final lzk lEn = new lzk(0, 0, "");
    public final String Name;
    public final SFPoint anf;
    public final SFSize ang;
    public final boolean lEo;
    public final boolean lEp;

    public lzk(int n2, int n3, int n4, int n5, String string, boolean bl2, boolean bl3) {
        this(new SFPoint(n2, n3), new SFSize(n4, n5), string, bl2, bl3);
    }

    public lzk(SFSize sFSize, String string) {
        this(SFPoint.ZERO, sFSize, string, false, false);
    }

    public lzk(SFPoint sFPoint, SFSize sFSize, String string) {
        this(sFPoint, sFSize, string, false, false);
    }

    public lzk(SFPoint sFPoint, SFSize sFSize, String string, boolean bl2, boolean bl3) {
        assert (string != null);
        this.anf = sFPoint;
        this.ang = sFSize;
        this.Name = string;
        this.lEo = bl2;
        this.lEp = bl3;
    }

    public lzk(int n2, int n3, String string) {
        this(SFPoint.ZERO, new SFSize(n2, n3), string, false, false);
    }

    public lzk(int n2, int n3, String string, boolean bl2, boolean bl3) {
        this(0, 0, n2, n3, string, bl2, bl3);
    }

    public lzk(int n2, int n3, int n4, int n5, String string) {
        this(n2, n3, n4, n5, string, false, false);
    }

    public static lzk a(SFPersistence sFPersistence, lzk lzk2) {
        int n2 = sFPersistence.persist("X", lzk2.anf.X);
        int n3 = sFPersistence.persist("Y", lzk2.anf.Y);
        int n4 = sFPersistence.persist("W", lzk2.ang.W);
        int n5 = sFPersistence.persist("H", lzk2.ang.H);
        String string = sFPersistence.persist("Name", lzk2.Name);
        if (n2 == lzk2.anf.X && n3 == lzk2.anf.Y && n4 == lzk2.ang.W && n5 == lzk2.ang.H && string.equals(lzk2.Name)) {
            return lzk2;
        }
        return new lzk(n2, n3, n4, n5, string);
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof lzk) {
            return this.f((lzk)object);
        }
        return false;
    }

    public boolean f(lzk lzk2) {
        if (!this.anf.equals(lzk2.anf)) {
            return false;
        }
        if (!this.ang.j(lzk2.ang)) {
            return false;
        }
        return this.Name.equals(lzk2.Name);
    }

    public static boolean a(lzk lzk2, lzk lzk3) {
        if (lzk2 == null && lzk3 == null) {
            return true;
        }
        if (lzk2 == null) {
            return false;
        }
        if (lzk3 == null) {
            return false;
        }
        return lzk2.f(lzk3);
    }
}

