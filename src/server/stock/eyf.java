// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eyf
extends zc {
    public static final int pD = 1;
    public static final int pE = 2;
    public static final int pF = 4;
    public static final int amz = 8;
    public static final int fHQ = 16;
    public static final int fHR = 32;
    public static final int fHS = 64;
    public static final int fHT = 128;
    public static final int fHU = 256;
    public static final int fHV = 512;
    public static final int fHW = 1024;
    public static final int amB = 2048;
    public static final int fHX = 4096;
    public static final int fHY = 8192;
    public static final int fHZ = 16384;
    private int fIa;
    private boolean V;
    private boolean Active;
    private SFVector3 Orientation = null;
    private boolean fIb;
    private boolean fIc;
    private boolean fId;
    private boolean fIe;
    private boolean fIf;
    private boolean fIg;
    private boolean fIh;
    private boolean fIi;
    private float amF;
    private float fIj;
    private float fIk;
    private boolean fIl;
    private SFVector3 qk = null;

    eyf() {
        this.cd(3336);
    }

    void aW(SFVector3 sFVector3) {
        this.qk = sFVector3;
    }

    SFVector3 aKt() {
        return this.qk;
    }

    void sc(int n2) {
        this.fIa = n2;
    }

    int aKu() {
        return this.fIa;
    }

    void b(boolean bl2) {
        this.V = bl2;
    }

    boolean afW() {
        return this.V;
    }

    void setActive(boolean bl2) {
        this.Active = bl2;
    }

    boolean qz() {
        return this.Active;
    }

    void setOrientation(SFVector3 sFVector3) {
        this.Orientation = sFVector3;
    }

    SFVector3 getOrientation() {
        return this.Orientation;
    }

    void hN(boolean bl2) {
        this.fIb = bl2;
    }

    boolean aKv() {
        return this.fIb;
    }

    void hO(boolean bl2) {
        this.fIc = bl2;
    }

    boolean aKw() {
        return this.fIc;
    }

    void hP(boolean bl2) {
        this.fId = bl2;
    }

    boolean aKx() {
        return this.fId;
    }

    void hQ(boolean bl2) {
        this.fIe = bl2;
    }

    boolean aKy() {
        return this.fIe;
    }

    void hR(boolean bl2) {
        this.fIf = bl2;
    }

    boolean aKz() {
        return this.fIf;
    }

    void hS(boolean bl2) {
        this.fIg = bl2;
    }

    boolean aKA() {
        return this.fIg;
    }

    void hT(boolean bl2) {
        this.fIi = bl2;
    }

    boolean aKB() {
        return this.fIi;
    }

    void fO(float f2) {
        this.amF = f2;
    }

    float aKC() {
        return this.amF;
    }

    void fP(float f2) {
        this.fIj = f2;
    }

    float aKD() {
        return this.fIj;
    }

    void fQ(float f2) {
        this.fIk = f2;
    }

    float aKE() {
        return this.fIk;
    }

    void hU(boolean bl2) {
        this.fIl = bl2;
    }

    boolean aKF() {
        return this.fIl;
    }
}

