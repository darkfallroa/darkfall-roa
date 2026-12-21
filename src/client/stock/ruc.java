// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

final class ruc {
    static final double crlh = 6.0;
    private double crli = -1.0;
    private boolean crlj;
    private boolean crlk;
    private int crll;
    private int crlm;
    private int cmmx;
    private int crln;
    private int crlo;
    private float jhb;
    private String crlp;
    private int[][] crlq;

    ruc() {
    }

    static boolean aaa(int n, int n2, float f, float f2, int n3, int n4, int n5, int n6, boolean bl) {
        return n != n2 || f < f2 || n3 > n4 || n5 > n6 || bl;
    }

    static boolean aaa(int[][] nArray, int[][] nArray2) {
        if (nArray == null || nArray2 == null) {
            return false;
        }
        for (int i = 0; i < nArray2.length; ++i) {
            for (int j = 0; j < nArray.length; ++j) {
                if (nArray2[i].length <= 1 || nArray[j].length <= 1 || nArray2[i][0] != nArray[j][0] || nArray2[i][1] >= nArray[j][1]) continue;
                return true;
            }
        }
        return false;
    }

    static boolean aam(double d, double d2, double d3) {
        return d2 < 0.0 || d < d2 || d - d2 >= d3;
    }

    void aoi(double d) {
        this.crli = d;
    }

    boolean aoj(double d) {
        return this.crlj || ruc.aam(d, this.crli, 6.0);
    }

    void aac(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        if (this.crlj) {
            return;
        }
        try {
            this.aad(sFGuiManagerDarkfall, d);
        }
        catch (RuntimeException runtimeException) {
            this.crlj = true;
            nhv.aav(5, "SFGuideLull", "read() failed - the lull gate stays open this session and cards pop at once: " + String.valueOf(runtimeException));
        }
    }

    void clear() {
        this.crli = -1.0;
        this.crlj = false;
        this.crlk = false;
        this.crlp = null;
        this.crlq = null;
    }

    private void aad(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        int[][] nArray;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            return;
        }
        npa npa2 = sFGuiManagerDarkfall.aofz.auoo;
        int n = sFGuiManagerDarkfall.aofz.aumo;
        int n2 = ruc.aaa(npa2, SFManagerForCharacter.ciot.auuh);
        int n3 = qsz.elf(n2) && n2 <= SFManagerForCharacter.cipj.length ? ruc.aaa(npa2, SFManagerForCharacter.cipj[n2 - 1].auuh) : 0;
        int n4 = doy.xjb();
        float f = ruc.aab(npa2, SFManagerForCharacter.aukl.auuh);
        int n5 = ruc.aaa(npa2, SFManagerForCharacter.cipc.auuh);
        now now2 = npa2.btz(SFManagerForCharacter.cvjb.auuh);
        String string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        int[][] nArray2 = nArray = this.crlk && string == this.crlp ? this.crlq : rnv.cmd(string);
        if (this.crlk && n == this.crll && n2 == this.crlm && ruc.aaa(n4, this.cmmx, f, this.jhb, n3, this.crln, n5, this.crlo, nArray != this.crlq && ruc.aaa(this.crlq, nArray))) {
            this.aoi(d);
        }
        this.crlk = true;
        this.crll = n;
        this.crlm = n2;
        this.cmmx = n4;
        this.crln = n3;
        this.crlo = n5;
        this.jhb = f;
        this.crlp = string;
        this.crlq = nArray;
    }

    private static int aaa(nox nox2, String string) {
        now now2 = nox2.btz(string);
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    private static float aab(nox nox2, String string) {
        now now2 = nox2.btz(string);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }
}

