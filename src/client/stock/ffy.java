// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ffy
extends fgl
implements ekp {
    private int nhn = -1;
    private int ahff = 0;
    private SFGUID lpz = null;
    private SFGUID ahfg = null;
    private String ahfh = null;
    private int lup = -1;
    private SFGUID yrx = null;
    private String lqg = null;
    private String lqh = null;
    private double ahfi = 0.0;
    private SFGUID[] ahfj = null;
    private String[] ahfk = null;
    private SFVector3[] ahfl = null;
    private int[] ahfm = null;

    public ffy() {
        super(19997);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kxz() {
        return this.ahff;
    }

    public void cmn(int n) {
        this.ahff = n;
    }

    public SFGUID kxp() {
        return this.lpz;
    }

    public void bgz(SFGUID sFGUID) {
        this.lpz = sFGUID;
    }

    public SFGUID kya() {
        return this.ahfg;
    }

    public String kyb() {
        return this.ahfh;
    }

    public void aaz(SFGUID sFGUID, String string) {
        assert (sFGUID != null);
        assert (string != null);
        assert (!string.isEmpty());
        this.ahfg = sFGUID;
        this.ahfh = string;
    }

    public int eox() {
        return this.lup;
    }

    public void cmo(int n) {
        this.lup = n;
    }

    public SFGUID kyc() {
        return this.yrx;
    }

    public String kyd() {
        return this.lqg;
    }

    public String kye() {
        return this.lqh;
    }

    public void aai(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        assert (!string.isEmpty());
        assert (!string2.isEmpty());
        this.yrx = sFGUID;
        this.lqg = string;
        this.lqh = string2;
    }

    public double kyf() {
        return this.ahfi;
    }

    public void agj(double d) {
        this.ahfi = d;
    }

    public SFGUID[] kyg() {
        return this.ahfj;
    }

    public String[] kyh() {
        return this.ahfk;
    }

    public SFVector3[] kyi() {
        return this.ahfl;
    }

    public int[] kyj() {
        return this.ahfm;
    }

    public void aaa(SFGUID[] sFGUIDArray, String[] stringArray, SFVector3[] sFVector3Array, int[] nArray) {
        assert (sFGUIDArray != null);
        assert (stringArray != null);
        assert (sFVector3Array != null);
        assert (nArray != null);
        assert (sFGUIDArray.length == stringArray.length);
        assert (stringArray.length == sFVector3Array.length);
        assert (sFVector3Array.length == nArray.length);
        this.ahfj = sFGUIDArray;
        this.ahfk = stringArray;
        this.ahfl = sFVector3Array;
        this.ahfm = nArray;
    }

    public boolean kyk() {
        return this.ahfj.length > 0;
    }
}

