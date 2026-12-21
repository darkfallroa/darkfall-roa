// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.util.SFVector3;

public class bon {
    public static final int lrx = 0;
    public static final int lry = 1;
    private int ID = -1;
    private int Type = -1;
    private int lrz = -1;
    private boolean lsa = false;
    private double lsb = 0.0;
    private double lsc = 0.0;
    private int lsd = 0;
    private String gql = null;
    private SFVector3 gqn = null;
    private float lse = 0.0f;
    private float lsf = 0.0f;
    private int kxq = -1;
    private int lol = 0;
    private int lsg = 0;
    private String lsh = null;
    private String[] lsi = null;
    private float[] lsj = null;
    private String[] lsk = null;
    private SFVector3[] lsl = null;
    private int[] lsm = null;
    private boolean lsn = false;
    private int[] lso = null;
    private SFVector3[] lsp = null;
    private String[] lsq = null;
    private int[] lsr = null;
    private boolean lss = false;
    private int lst = -1;
    private int lsu = -1;
    private int lsv = -1;
    private String[] lsw = null;
    private double lsx = 0.0;
    private int lsy = 0;

    public int eld() {
        return this.ID;
    }

    void avy(int n) {
        this.ID = n;
    }

    public int getType() {
        return this.Type;
    }

    void setType(int n) {
        this.Type = n;
    }

    public int ele() {
        return this.lrz;
    }

    void avz(int n) {
        this.lrz = n;
    }

    public boolean elf() {
        return this.lsa;
    }

    void ais(boolean bl) {
        this.lsa = bl;
    }

    public double elg() {
        return this.lsb;
    }

    void add(double d) {
        this.lsb = d;
    }

    public double elh() {
        return this.lsc;
    }

    void ade(double d) {
        this.lsc = d;
    }

    public int eli() {
        return this.lsd;
    }

    void awa(int n) {
        this.lsd = n;
    }

    public String dxa() {
        return this.gql;
    }

    void aev(String string) {
        this.gql = string;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public float elj() {
        return this.lse;
    }

    void afy(float f) {
        this.lse = f;
    }

    public float elk() {
        return this.lsf;
    }

    void afz(float f) {
        this.lsf = f;
    }

    public SFCityType dxi() {
        return SFCityType.getValueByOrdinal(this.kxq);
    }

    void aaa(SFCityType sFCityType) {
        this.kxq = sFCityType.ordinal();
    }

    public int eit() {
        return this.lol;
    }

    void avn(int n) {
        this.lol = n;
    }

    public int ell() {
        return this.lsg;
    }

    void awb(int n) {
        this.lsg = n;
    }

    public String elm() {
        return this.lsh;
    }

    void ajs(String string) {
        this.lsh = string;
    }

    public String[] eln() {
        return this.lsi;
    }

    void aag(String[] stringArray) {
        this.lsi = stringArray;
    }

    public float[] elo() {
        return this.lsj;
    }

    void aaa(float[] fArray) {
        this.lsj = fArray;
    }

    public String[] elp() {
        return this.lsk;
    }

    void aah(String[] stringArray) {
        this.lsk = stringArray;
    }

    public SFVector3[] elq() {
        return this.lsl;
    }

    void aab(SFVector3[] sFVector3Array) {
        this.lsl = sFVector3Array;
    }

    public int[] elr() {
        return this.lsm;
    }

    void aat(int[] nArray) {
        this.lsm = nArray;
    }

    public boolean els() {
        return this.lsn;
    }

    void ait(boolean bl) {
        this.lsn = bl;
    }

    public int[] elt() {
        return this.lso;
    }

    void aau(int[] nArray) {
        this.lso = nArray;
    }

    public SFVector3[] elu() {
        return this.lsp;
    }

    void aac(SFVector3[] sFVector3Array) {
        this.lsp = sFVector3Array;
    }

    public String[] elv() {
        return this.lsq;
    }

    void aai(String[] stringArray) {
        this.lsq = stringArray;
    }

    public int awc(int n) {
        return this.lsr == null ? -1 : (n >= 0 && n < this.lsr.length ? this.lsr[n] : -1);
    }

    void aav(int[] nArray) {
        this.lsr = nArray;
    }

    public boolean eiv() {
        return this.lss;
    }

    void air(boolean bl) {
        this.lss = bl;
    }

    public int elw() {
        return this.lst;
    }

    void awd(int n) {
        this.lst = n;
    }

    public int elx() {
        return this.lsv;
    }

    void awe(int n) {
        this.lsv = n;
    }

    public int ely() {
        return this.lsu;
    }

    void awf(int n) {
        this.lsu = n;
    }

    public String[] elz() {
        return this.lsw;
    }

    void aaj(String[] stringArray) {
        this.lsw = stringArray;
    }

    public double ema() {
        return this.lsx;
    }

    void adf(double d) {
        this.lsx = d;
    }

    public int emb() {
        return this.lsy;
    }

    void awg(int n) {
        this.lsy = n;
    }

    public String toString() {
        String string = "Type = " + (this.Type == 0 ? "ATTACKER_CHALLENGE" : "DEFENDER_CHALLENGE");
        String string2 = "Current Phase = " + String.valueOf((Object)SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseFromOrdinal(this.lrz)) + ", Length = " + this.lsb + ", Start-Time = " + this.lsc;
        if (this.Type == 0) {
            string2 = string2 + ", Siege-Stone Placement In-Progress = " + this.lsa;
        }
        String string3 = "Challenged City = " + this.gql + ", Location = " + String.valueOf(this.gqn) + ", Walls Standing = " + this.lol + ", Walls Target = " + this.lsg;
        Object object = this.lsi.length > 0 ? this.lsi[0] : "";
        for (int i = 1; i < this.lsi.length; ++i) {
            object = (String)object + ", " + this.lsi[i];
        }
        String string4 = "Attackers = " + this.lsi.length + " { " + (String)object + " }, Attacker Cities = " + this.lsk.length;
        String string5 = "Siege-Stones Placed = " + this.lsp.length;
        String string6 = "Attacker Cities Vulnerable = " + this.lsn + ", Attacker Siege-Stones Vulnerable = " + this.lss;
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2 + " : " + string3 + " : " + string4 + " : " + string5 + " : " + string6;
    }
}

