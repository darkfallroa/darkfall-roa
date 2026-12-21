// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mgw
extends mhc {
    public static final int bkkw = 1;
    public static final int bkkx = 4;
    public static final int bkky = 8;
    public static final int bkkz = 16;
    public static final int bkla = 32;
    public static final int bklb = 64;
    private int bklc = 0;
    private SFGUID aob = null;
    private int[] bkld = null;
    private SFVector3[] bkle = null;
    private nir[] bklf = null;
    private int[] bklg = null;
    private float[] bklh = null;
    private int bkli = 0;
    private int bklj = 0;

    mgw() {
        this.clt(2053);
    }

    public int rbs() {
        return this.bklc;
    }

    public void dpa(int n) {
        this.bklc = n;
    }

    public void aak(SFGUID sFGUID) {
        this.aob = sFGUID;
    }

    public SFGUID rbt() {
        return this.aob;
    }

    public void acu(int[] nArray) {
        this.bkld = nArray;
    }

    public int[] rbu() {
        return this.bkld;
    }

    public void aai(SFVector3[] sFVector3Array) {
        this.bkle = sFVector3Array;
    }

    public SFVector3[] rbv() {
        return this.bkle;
    }

    public void aaa(nir[] nirArray) {
        this.bklf = nirArray;
    }

    public nir[] rbw() {
        return this.bklf;
    }

    public void acv(int[] nArray) {
        this.bklg = nArray;
    }

    public int[] rbx() {
        return this.bklg;
    }

    public void aai(float[] fArray) {
        this.bklh = fArray;
    }

    public float[] rby() {
        return this.bklh;
    }

    public void dpb(int n) {
        this.bkli = n;
    }

    public int rbz() {
        return this.bkli;
    }

    public void dpc(int n) {
        this.bklj = n;
    }

    public int rca() {
        return this.bklj;
    }
}

