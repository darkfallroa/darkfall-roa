// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFGUID;

public final class rhg {
    public static final int cmti = 8;
    private final long cmtj;
    private rhh cmtk = null;
    private final LinkedList cmtl = new LinkedList();
    private int cmtm = 0;

    public rhg(long l) {
        this.cmtj = l;
    }

    public boolean adz(long l) {
        if (this.cmtk != null && l - this.cmtk.cmtt > this.cmtj) {
            this.cmtk = null;
        }
        return this.cmtk != null;
    }

    public rhh wrw() {
        return this.cmtk;
    }

    public rhh aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, int n3, long l) {
        if (this.adz(l)) {
            return null;
        }
        this.cmtm = this.cmtm <= 0 || this.cmtm == Integer.MAX_VALUE ? 1 : this.cmtm + 1;
        this.cmtk = new rhh(sFGUID, sFGUID2, n, n2, n3, this.cmtm, l);
        return this.cmtk;
    }

    public rhh ewo(int n) {
        if (this.cmtk == null || this.cmtk.cmts != n) {
            return null;
        }
        rhh rhh2 = this.cmtk;
        this.cmtk = null;
        return rhh2;
    }

    public void ewp(int n) {
        this.cmtl.addFirst(n);
        while (this.cmtl.size() > 8) {
            this.cmtl.removeLast();
        }
    }

    public boolean ewq(int n) {
        return this.cmtl.contains(n);
    }
}

