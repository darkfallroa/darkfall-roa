// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bhu
extends dbm
implements hbm {
    private int bu = -1;
    private SFGUID Ma = null;
    private SFGUID aog = null;
    private String ctn = null;
    private SFGUID cto = null;
    private String ctp = null;
    private String ctq = null;
    private int ctr = -1;
    private double cts = -1.0;
    private long aoo = -1L;
    private SFVector3[] aol = null;
    private String[] aom = null;
    private int[] aon = null;
    private boolean aod;
    private int aoe;

    bhu() {
        super(19971);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID MF() {
        return this.Ma;
    }

    public void cR(SFGUID sFGUID) {
        this.Ma = sFGUID;
    }

    public SFGUID MG() {
        return this.aog;
    }

    public void cS(SFGUID sFGUID) {
        this.aog = sFGUID;
    }

    public String MH() {
        return this.ctn;
    }

    public void dL(String string) {
        this.ctn = string;
    }

    public SFGUID MI() {
        return this.cto;
    }

    public void cT(SFGUID sFGUID) {
        this.cto = sFGUID;
    }

    public double MJ() {
        return this.cts;
    }

    public void J(double d2) {
        this.cts = d2;
    }

    public String MK() {
        return this.ctp;
    }

    public void dM(String string) {
        this.ctp = string;
    }

    public String ML() {
        return this.ctq;
    }

    public void dN(String string) {
        this.ctq = string;
    }

    public int MM() {
        return this.ctr;
    }

    public void hJ(int n2) {
        this.ctr = n2;
    }

    public long MN() {
        return this.aoo;
    }

    public void g(long l2) {
        this.aoo = l2;
    }

    public SFVector3[] MO() {
        return this.aol;
    }

    public void b(SFVector3[] sFVector3Array) {
        this.aol = sFVector3Array;
    }

    public String[] MP() {
        return this.aom;
    }

    public void j(String[] stringArray) {
        this.aom = stringArray;
    }

    public final int[] MQ() {
        return this.aon;
    }

    public final void k(int[] nArray) {
        this.aon = nArray;
    }

    public final boolean MR() {
        return this.aod;
    }

    public final void cz(boolean bl2) {
        this.aod = bl2;
    }

    public final int MS() {
        return this.aoe;
    }

    public final void hK(int n2) {
        this.aoe = n2;
    }
}

