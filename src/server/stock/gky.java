// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gky
extends SFMessageBase {
    public static final int hqK = 1;
    public static final int hqL = 2;
    public static final int hqM = 3;
    public static final int hqN = 4;
    public static final int hqO = 6;
    public static final int hqP = 7;
    public static final int hqQ = 8;
    public static final int hqR = 9;
    public static final int hqS = 10;
    public static final int hqT = 13;
    public static final int hqU = 14;
    public static final int hqV = 15;
    public static final int hqW = 16;
    public static final int hqX = 17;
    public static final int hqY = 18;
    public static final int hqZ = 19;
    public static final int hra = 20;
    public static final int hrb = 21;
    public static final int hrc = 22;
    public static final int hrd = 23;
    public static final int hre = 32;
    public static final int hrf = 33;
    public static final int hrg = 34;
    public static final int hrh = 35;
    public static final int hri = 36;
    public static final int hrj = 37;
    public static final int hrk = 38;
    public static final int hrl = 39;
    public static final int hrm = 40;
    public static final int hrn = 41;
    public static final int hro = 42;
    public static final int hrp = 43;
    public static final int hrq = 44;
    public static final int hrr = 45;
    public static final int hrs = 46;
    public static final int hrt = 47;
    public static final int hru = 48;
    public static final int hrv = 49;
    public static final int hrw = 50;
    public static final int hrx = 51;
    public static final int hry = 115;
    public static final int hrz = 116;
    public static final int hrA = 117;
    protected kgf hrB = null;
    public boolean hrC = false;
    protected jtz hrD = null;
    protected String FileName = null;
    protected SFGUID bT = null;
    protected SFGUID hrE = null;
    protected SFVector3 Position = null;
    protected SFVector3 Rotation = null;
    protected double hrF;
    protected boolean hrG = false;
    protected List hrH = null;
    protected int hrI = 0;
    protected long hrJ = 0L;
    private boolean hrK = false;
    private int hrL = 0;
    private boolean hrM = false;
    private boolean hrN = true;
    private String dT = null;
    private boolean afx;
    public boolean hrO = true;

    gky() {
        super(4097);
    }

    gky(int n2) {
        super(n2);
    }

    public int bfo() {
        return this.hrI;
    }

    public void wu(int n2) {
        this.hrI = n2;
    }

    public String getFileName() {
        return this.FileName;
    }

    public void setFileName(String string) {
        this.FileName = string;
    }

    public jtz bfp() {
        return this.hrD;
    }

    public void X(jtz jtz2) {
        this.hrD = jtz2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFGUID bfq() {
        return this.hrE;
    }

    public void hS(SFGUID sFGUID) {
        this.hrE = sFGUID;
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

    public boolean bfr() {
        return this.hrG;
    }

    public void kp(boolean bl2) {
        this.hrG = bl2;
    }

    public long bfs() {
        return this.hrJ;
    }

    public void q(long l2) {
        this.hrJ = l2;
    }

    public double bft() {
        return this.hrF;
    }

    public void aD(double d2) {
        this.hrF = d2;
    }

    public List getFiles() {
        return this.hrH;
    }

    public void aI(List list) {
        this.hrH = list;
    }

    public boolean bfu() {
        return this.hrK;
    }

    public void kq(boolean bl2) {
        this.hrK = bl2;
    }

    public int bfv() {
        return this.hrL;
    }

    public void wv(int n2) {
        this.hrL = n2;
    }

    public final boolean bfw() {
        return this.hrM;
    }

    public final void kr(boolean bl2) {
        this.hrM = bl2;
    }

    public boolean bfx() {
        return this.hrN;
    }

    public void ks(boolean bl2) {
        this.hrN = bl2;
    }

    public String getObjectName() {
        return this.dT;
    }

    public void n(String string) {
        this.dT = string;
    }

    public boolean ss() {
        return this.afx;
    }

    public void aE(boolean bl2) {
        this.afx = bl2;
    }

    public kgf bfy() {
        return this.hrB;
    }

    public void a(kgf kgf2) {
        this.hrB = kgf2;
    }
}

