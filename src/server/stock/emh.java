// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class emh
extends zc {
    public static final int pD = 1;
    public static final int pE = 2;
    public static final int pF = 4;
    public static final int app = 8;
    public static final int apq = 16;
    public static final int apr = 32;
    public static final int frK = 64;
    public static final int apD = 0;
    public static final int frL = 1;
    private int frM;
    private boolean V = false;
    private boolean Active;
    private boolean apF;
    private eog apG = null;
    private jei Rotation = null;
    private int vS;
    private int apI;
    private boolean apJ;
    public int frN;
    public double frO;
    public SFVector3 frP;
    public jei frQ;
    public double frR;
    public SFVector3 frS;
    public jei frT;

    public emh() {
        this.cd(3348);
    }

    public void setType(int n2) {
        this.frM = n2;
    }

    public int getType() {
        return this.frM;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public boolean afW() {
        return this.V;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public boolean qz() {
        return this.Active;
    }

    public void ho(boolean bl2) {
        this.apF = bl2;
    }

    public boolean aEx() {
        return this.apF;
    }

    public void a(eog eog2) {
        this.apG = eog2;
    }

    public eog IS() {
        return this.apG;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void hd(int n2) {
        this.vS = n2;
    }

    public int IT() {
        return this.vS;
    }

    public void qI(int n2) {
        this.apI = n2;
    }

    public int aEy() {
        return this.apI;
    }

    public void hp(boolean bl2) {
        this.apJ = bl2;
    }

    public boolean aEz() {
        return this.apJ;
    }

    public int aEA() {
        return this.frN;
    }

    public void qJ(int n2) {
        this.frN = n2;
    }

    public double aEB() {
        return this.frO;
    }

    public void ap(double d2) {
        this.frO = d2;
    }

    public SFVector3 aEC() {
        return this.frP;
    }

    public void aO(SFVector3 sFVector3) {
        this.frP = sFVector3;
    }

    public jei aED() {
        return this.frQ;
    }

    public void z(jei jei2) {
        this.frQ = jei2;
    }

    public double aEE() {
        return this.frR;
    }

    public void aq(double d2) {
        this.frR = d2;
    }

    public SFVector3 aEF() {
        return this.frS;
    }

    public void aP(SFVector3 sFVector3) {
        this.frS = sFVector3;
    }

    public jei aEG() {
        return this.frT;
    }

    public void A(jei jei2) {
        this.frT = jei2;
    }
}

