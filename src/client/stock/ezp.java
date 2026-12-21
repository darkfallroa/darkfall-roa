// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ezp
extends fbh
implements ekp {
    private int nhn = -1;
    public static final int agmw = 0;
    public static final int agmx = 1;
    public static final int agmy = 2;
    public static final int agmz = 3;
    public static final int agna = 4;
    public static final int agnb = 5;
    public static final int cexb = 6;
    public static final int cexc = 7;
    public static final int cfrq = 8;
    public static final int cqrg = 9;
    public static final int cqrh = 10;
    private int agnc = -1;
    private int[] ldm = null;
    private SFGUID esz = null;

    ezp() {
        super(13832);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int kui() {
        return this.agnc;
    }

    public void ckt(int n) {
        this.agnc = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public int[] efa() {
        return this.ldm;
    }

    public void aar(int[] nArray) {
        this.ldm = nArray;
    }
}

