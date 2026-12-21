// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fcs
extends fbh {
    public static int agsa = 0;
    public static int agsb = 1;
    private int abac = -1;
    private SFGUID[] abae = new SFGUID[0];
    private String[] abaf = new String[0];
    private int[] abah = new int[0];
    private String[] abag = new String[0];
    private int[] abai = new int[0];
    private String[] abaj = new String[0];
    private int[] agsc = new int[0];
    private int[] azgw = new int[0];
    private int abal = 0;
    private int[] abam = new int[0];
    public static final int cfrr = -1;
    public static final int cfrs = 0;
    public static final int cfxa = 1;
    private int[] aban = new int[0];
    private int abao;

    fcs() {
        super(13950);
    }

    public SFGUID[] kwc() {
        return this.abae;
    }

    public void aau(SFGUID[] sFGUIDArray) {
        this.abae = sFGUIDArray;
    }

    public String[] kwd() {
        return this.abaf;
    }

    public void abd(String[] stringArray) {
        this.abaf = stringArray;
    }

    public int[] kwe() {
        return this.abah;
    }

    public void abs(int[] nArray) {
        this.abah = nArray;
    }

    public String[] kwf() {
        return this.abag;
    }

    public void abe(String[] stringArray) {
        this.abag = stringArray;
    }

    public int[] kwg() {
        return this.abai;
    }

    public void abt(int[] nArray) {
        this.abai = nArray;
    }

    public int getRequestType() {
        return this.abac;
    }

    public void clt(int n) {
        this.abac = n;
    }

    public String[] kwh() {
        return this.abaj;
    }

    public void abf(String[] stringArray) {
        this.abaj = stringArray;
    }

    public int[] uxd() {
        return this.azgw;
    }

    public void adn(int[] nArray) {
        this.azgw = nArray;
    }

    public int[] kwi() {
        return this.agsc;
    }

    public void abu(int[] nArray) {
        this.agsc = nArray;
    }

    public int[] kwj() {
        return this.abam;
    }

    public void abv(int[] nArray) {
        this.abam = nArray;
    }

    public int[] kwk() {
        return this.aban;
    }

    public void abw(int[] nArray) {
        this.aban = nArray;
    }

    public int kwl() {
        return this.abao;
    }

    public void clu(int n) {
        this.abao = n;
    }

    public int kwm() {
        return this.abal;
    }

    public void clv(int n) {
        this.abal = n;
    }
}

