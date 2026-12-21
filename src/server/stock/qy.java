// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class qy
implements Comparable {
    public SFGUID LF;
    public int kq;
    public String Name;
    public hbe LG;
    public aan[] LH;
    static final /* synthetic */ boolean s;

    public qy(SFGUID sFGUID, int n2, String string, hbe hbe2, aan[] aanArray) {
        if (!s && sFGUID == null) {
            throw new AssertionError();
        }
        if (!s && string == null) {
            throw new AssertionError();
        }
        if (!s && hbe2 == null) {
            throw new AssertionError();
        }
        if (!s && aanArray == null) {
            throw new AssertionError();
        }
        if (!s && !jmd.b(aanArray)) {
            throw new AssertionError();
        }
        this.LF = sFGUID;
        this.kq = n2;
        this.Name = string;
        this.LG = hbe2;
        this.LH = aanArray;
    }

    public int a(qy qy2) {
        return this.Name.compareTo(qy2.Name);
    }

    public String toString() {
        return null;
    }

    static {
        s = !jmd.class.desiredAssertionStatus();
    }
}

