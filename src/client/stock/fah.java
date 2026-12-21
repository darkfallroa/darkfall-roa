// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class fah
extends fbh
implements ekp {
    int nhn = -1;
    private SFGUID ldo = null;
    private SFGUID esz = null;
    private String fjk = null;
    private int agny = 0;
    private int lem = 0;
    private int len = 0;
    private int leo = 0;
    private int agnz = 0;
    private String[] agoa = null;
    private int lat = 0;
    private int lau = 0;
    private int agob = 0;
    private int afmq = SFRaceAlliance.UNKNOWN.ordinal();
    private boolean fxx = false;
    private int[] qxs = new int[0];
    private SFGUID[] cdqt = new SFGUID[0];
    public String agoc = "";
    public int agod = 0;
    public String agoe = "";

    fah() {
        super(13826);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    public int eff() {
        return this.lem;
    }

    public void ckp(int n) {
        this.lem = n;
    }

    public SFGUID ees() {
        return this.ldo;
    }

    public void aku(SFGUID sFGUID) {
        this.ldo = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public int kus() {
        return this.agny;
    }

    public void ckz(int n) {
        this.agny = n;
    }

    public int efg() {
        return this.len;
    }

    public void ava(int n) {
        this.len = n;
    }

    public int efh() {
        return this.leo;
    }

    public void avb(int n) {
        this.leo = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public String[] eel() {
        return this.agoa;
    }

    public void aax(String[] stringArray) {
        this.agoa = stringArray;
    }

    public int kut() {
        return this.agnz;
    }

    public void cla(int n) {
        this.agnz = n;
    }

    public int efj() {
        return this.lat;
    }

    public void clb(int n) {
        this.lat = n;
    }

    public int efk() {
        return this.lau;
    }

    public void clc(int n) {
        this.lau = n;
    }

    public int erf() {
        return this.agob;
    }

    public void awy(int n) {
        this.agob = n;
    }

    public int ktn() {
        return this.afmq;
    }

    public void ckj(int n) {
        this.afmq = n;
    }

    public boolean isLawful() {
        return this.fxx;
    }

    public void avu(boolean bl) {
        this.fxx = bl;
    }

    public int[] ehk() {
        return this.qxs;
    }

    public void abe(int[] nArray) {
        this.qxs = nArray;
    }

    public SFGUID[] usc() {
        return this.cdqt;
    }

    public void abf(SFGUID[] sFGUIDArray) {
        this.cdqt = sFGUIDArray == null ? new SFGUID[]{} : sFGUIDArray;
    }
}

