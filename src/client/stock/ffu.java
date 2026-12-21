// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ffu
extends fgl {
    private SFGUID lms = null;
    private int lup = -1;
    private SFGUID luq = null;
    private double lnr = 0.0;
    private SFGUID esz = null;
    private String fjk = null;
    private SFGUID loc = null;
    private String lod = null;
    private String loe = null;
    private int loa = 0;
    private String[] lur = null;
    private SFVector3[] lus = null;
    private int[] lut = null;
    private int ahfa = 0;
    private int loz = 0;
    private int ahfb = 0;
    private int lpa = 0;

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public String awc() {
        return this.fjk;
    }

    public void aay(SFGUID sFGUID, String string) {
        assert (sFGUID != null);
        assert (string != null);
        assert (!string.isEmpty());
        this.esz = sFGUID;
        this.fjk = string;
    }

    public int eii() {
        return this.lup;
    }

    public void avi(int n) {
        this.lup = n;
    }

    public SFGUID eoy() {
        return this.luq;
    }

    public void and(SFGUID sFGUID) {
        this.luq = sFGUID;
    }

    public SFGUID eim() {
        return this.loc;
    }

    public String ein() {
        return this.lod;
    }

    public String eio() {
        return this.loe;
    }

    public void aac(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        assert (!string.isEmpty());
        assert (!string2.isEmpty());
        this.loc = sFGUID;
        this.lod = string;
        this.loe = string2;
    }

    public double eij() {
        return this.lnr;
    }

    public void adb(double d) {
        this.lnr = d;
    }

    public int eil() {
        return this.loa;
    }

    public void avk(int n) {
        this.loa = n;
    }

    public String[] epc() {
        return this.lur;
    }

    public SFVector3[] epd() {
        return this.lus;
    }

    public int[] epe() {
        return this.lut;
    }

    public void aaa(String[] stringArray, SFVector3[] sFVector3Array, int[] nArray) {
        assert (stringArray != null);
        assert (sFVector3Array != null);
        assert (nArray != null);
        assert (stringArray.length == sFVector3Array.length);
        assert (sFVector3Array.length == nArray.length);
        this.lur = stringArray;
        this.lus = sFVector3Array;
        this.lut = nArray;
    }

    public int kxn() {
        return this.ahfa;
    }

    public void cmj(int n) {
        this.ahfa = n;
    }

    public int eoz() {
        return this.loz;
    }

    public void awk(int n) {
        this.loz = n;
    }

    public int epg() {
        return this.ahfb;
    }

    public void cmk(int n) {
        this.ahfb = n;
    }

    public int eja() {
        return this.lpa;
    }

    public void avr(int n) {
        this.lpa = n;
    }

    public ffu() {
        super(20001);
    }
}

