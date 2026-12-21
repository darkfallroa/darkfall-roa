// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hge
extends SFMessageBase {
    public static final int aknv = 1;
    public static final int aknw = 2;
    public static final int aknx = 3;
    public static final int akny = 4;
    public static final int aknz = 6;
    public static final int akoa = 7;
    public static final int akob = 8;
    public static final int akoc = 9;
    public static final int akod = 10;
    public static final int akoe = 13;
    public static final int akof = 14;
    public static final int akog = 15;
    public static final int akoh = 16;
    public static final int akoi = 17;
    public static final int akoj = 18;
    public static final int akok = 19;
    public static final int akol = 20;
    public static final int akom = 21;
    public static final int akon = 22;
    public static final int akoo = 23;
    public static final int akop = 32;
    public static final int akoq = 33;
    public static final int akor = 34;
    public static final int akos = 35;
    public static final int akot = 36;
    public static final int akou = 37;
    public static final int akov = 38;
    public static final int akow = 39;
    public static final int akox = 40;
    public static final int akoy = 41;
    public static final int akoz = 42;
    public static final int akpa = 43;
    public static final int akpb = 44;
    public static final int akpc = 45;
    public static final int akpd = 46;
    public static final int akpe = 47;
    public static final int akpf = 48;
    public static final int akpg = 49;
    public static final int akph = 50;
    public static final int akpi = 51;
    public static final int akpj = 52;
    public static final int cqzi = 53;
    public static final int akpk = 115;
    public static final int akpl = 116;
    public static final int akpm = 117;
    public static final int cqzj = 118;
    protected hgf akpn = null;
    public boolean akpo = false;
    protected lqo akpp = null;
    protected String FileName = null;
    protected SFGUID eer = null;
    protected SFGUID akpq = null;
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected double afpd;
    protected boolean akpr = false;
    protected List azu = null;
    protected int akps = 0;
    protected long akpt = 0L;
    private boolean akpu = false;
    private int akpv = 0;
    private boolean aimt = false;
    private boolean akpw = true;
    private String ahx = null;
    private boolean akpx;
    public boolean akpy = true;

    hge() {
        super(4097);
    }

    hge(int n) {
        super(n);
    }

    public int lrz() {
        return this.akps;
    }

    public void cvj(int n) {
        this.akps = n;
    }

    public String getFileName() {
        return this.FileName;
    }

    public void setFileName(String string) {
        this.FileName = string;
    }

    public lqo lsa() {
        return this.akpp;
    }

    public void aac(lqo lqo2) {
        this.akpp = lqo2;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFGUID lsb() {
        return this.akpq;
    }

    public void bjq(SFGUID sFGUID) {
        this.akpq = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public boolean lsc() {
        return this.akpr;
    }

    public void azn(boolean bl) {
        this.akpr = bl;
    }

    public long lsd() {
        return this.akpt;
    }

    public void abm(long l) {
        this.akpt = l;
    }

    public double kxc() {
        return this.afpd;
    }

    public void agg(double d) {
        this.afpd = d;
    }

    public List lse() {
        return this.azu;
    }

    public void adg(List list) {
        this.azu = list;
    }

    public boolean lsf() {
        return this.akpu;
    }

    public void azo(boolean bl) {
        this.akpu = bl;
    }

    public int lsg() {
        return this.akpv;
    }

    public void cvk(int n) {
        this.akpv = n;
    }

    public final boolean lsh() {
        return this.aimt;
    }

    public final void azp(boolean bl) {
        this.aimt = bl;
    }

    public boolean lsi() {
        return this.akpw;
    }

    public void azq(boolean bl) {
        this.akpw = bl;
    }

    public String abn() {
        return this.ahx;
    }

    public void aaj(String string) {
        this.ahx = string;
    }

    public boolean lsj() {
        return this.akpx;
    }

    public void azr(boolean bl) {
        this.akpx = bl;
    }

    public hgf lsk() {
        return this.akpn;
    }

    public void aaa(hgf hgf2) {
        this.akpn = hgf2;
    }
}

