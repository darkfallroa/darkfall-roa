// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rlk {
    public static final int cnso = 5;
    public static final int cnsp = 10;
    public static final double cnsq = 10.0;
    public static final double cnsr = 0.25;
    private final SFGUID[] cnss = new SFGUID[5];
    private final SFGUID[] cnst = new SFGUID[5];
    private final String[] cnsu = new String[5];
    private final SFVector3[] cnsv = new SFVector3[5];
    private final long[] cnsw = new long[5];
    private long cnsx = 0L;
    private int tnt = 0;
    private final Map cnsy = new HashMap();

    public int aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, SFVector3 sFVector3) {
        int n = this.bvw(sFGUID);
        if (n < 0) {
            n = this.wys();
        }
        if (n < 0) {
            n = this.wyt();
        }
        this.cnss[n] = sFGUID;
        this.cnst[n] = sFGUID2;
        this.cnsu[n] = string == null ? "" : string;
        this.cnsv[n] = new SFVector3(sFVector3);
        this.cnsw[n] = ++this.cnsx;
        ++this.tnt;
        return n;
    }

    public boolean bvu(SFGUID sFGUID) {
        int n = this.bvw(sFGUID);
        if (n < 0) {
            return false;
        }
        this.czu(n);
        ++this.tnt;
        return true;
    }

    public boolean bvv(SFGUID sFGUID) {
        this.cnsy.remove(sFGUID);
        return this.bvu(sFGUID);
    }

    public boolean aah(SFGUID sFGUID, double d) {
        double[] dArray = (double[])this.cnsy.get(sFGUID);
        if (dArray == null) {
            dArray = new double[10];
            Arrays.fill(dArray, Double.NEGATIVE_INFINITY);
            this.cnsy.put(sFGUID, dArray);
        }
        double d2 = Double.NEGATIVE_INFINITY;
        int n = 0;
        for (int i = 0; i < dArray.length; ++i) {
            if (dArray[i] > d2) {
                d2 = dArray[i];
            }
            if (!(dArray[i] < dArray[n])) continue;
            n = i;
        }
        if (d - d2 < 0.25) {
            return false;
        }
        if (d - dArray[n] < 10.0) {
            return false;
        }
        dArray[n] = d;
        return true;
    }

    public int wyr() {
        return this.tnt;
    }

    public boolean ezl(int n) {
        return this.cnss[n] != null;
    }

    public SFGUID ezm(int n) {
        return this.cnss[n];
    }

    public SFGUID ezn(int n) {
        return this.cnst[n];
    }

    public String egy(int n) {
        return this.cnsu[n];
    }

    public SFVector3 ezo(int n) {
        return this.cnsv[n];
    }

    public int bvw(SFGUID sFGUID) {
        if (sFGUID == null) {
            return -1;
        }
        for (int i = 0; i < 5; ++i) {
            if (!sFGUID.equals(this.cnss[i])) continue;
            return i;
        }
        return -1;
    }

    private int wys() {
        for (int i = 0; i < 5; ++i) {
            if (this.cnss[i] != null) continue;
            return i;
        }
        return -1;
    }

    private int wyt() {
        int n = 0;
        for (int i = 1; i < 5; ++i) {
            if (this.cnsw[i] >= this.cnsw[n]) continue;
            n = i;
        }
        return n;
    }

    private void czu(int n) {
        this.cnss[n] = null;
        this.cnst[n] = null;
        this.cnsu[n] = null;
        this.cnsv[n] = null;
        this.cnsw[n] = 0L;
    }
}

