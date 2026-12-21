// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import spenefett.util.SFGUID;

public class ffu
implements Comparable {
    public static final Comparator gbk = new jjy();
    public static final int gbl = 2;
    public static final int gbm = 1;
    public static final int gbn = 65535;
    private int Type = 0;
    private SFGUID GUID = null;
    private int gbo = 0;
    private String gbp = null;
    private hbe gbq;
    private hbe gbr;
    private hbe gbs;
    private int gbt;
    private int[] gbu;
    private int[] gbv;
    private lzk hO;
    private List gbw;

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public hbe aOu() {
        return this.gbq;
    }

    public void g(hbe hbe2) {
        this.gbq = hbe2;
    }

    public hbe aOv() {
        return this.gbr;
    }

    public void h(hbe hbe2) {
        this.gbr = hbe2;
    }

    public int aOw() {
        return this.gbo;
    }

    public void sZ(int n2) {
        this.gbo = n2;
    }

    public hbe aOx() {
        return this.gbs;
    }

    public void i(hbe hbe2) {
        this.gbs = hbe2;
    }

    public lzk kS() {
        return this.hO;
    }

    public void b(lzk lzk2) {
        this.hO = lzk2;
    }

    public List aOy() {
        return this.gbw;
    }

    public void am(List list) {
        this.gbw = Collections.unmodifiableList(list);
    }

    public int aOz() {
        return this.gbt;
    }

    public void ta(int n2) {
        this.gbt = n2;
    }

    public int[] aOA() {
        return this.gbu;
    }

    public void y(int[] nArray) {
        this.gbu = nArray;
    }

    public int[] aOB() {
        return this.gbv;
    }

    public void z(int[] nArray) {
        this.gbv = nArray;
    }

    public int compareTo(Object object) {
        if (!(object instanceof ffu)) {
            dkh.c(5, this.getClass().getSimpleName(), "compareTo() : Other Object is not same class. Returning 0");
            return 0;
        }
        ffu ffu2 = (ffu)object;
        if (this.gbo == ffu2.gbo) {
            return 0;
        }
        if (this.gbo < ffu2.gbo) {
            return -1;
        }
        return 1;
    }

    public String aOC() {
        return this.gbp;
    }

    public void iQ(String string) {
        this.gbp = string;
    }

    static /* synthetic */ hbe d(ffu ffu2) {
        return ffu2.gbq;
    }
}

