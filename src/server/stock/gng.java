// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gng
extends cxd {
    public static final int huN = 1;
    public static final int huO = 2;
    public static final int huP = 16;
    public static final int huQ = 32;
    public static final int huR = 64;
    public static final int huS = 128;
    public static final int huT = 256;
    public static final int huU = 512;
    public static final int huV = 1024;
    private int Type = 0;
    private int[] huW = null;
    private boolean huX = false;
    private boolean fhZ = false;
    private boolean fhD;
    private boolean eCD;
    private int fhL;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private boolean gfQ;
    private boolean gfR;
    public int fe = 0;
    private int fhR;
    private float fhS;
    private float Radius;
    private int huY = 10;
    private SFVector3 fhK = null;
    private float fhQ;

    public gng() {
        this.cd(1037);
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public int[] bgC() {
        return this.huW;
    }

    public void I(int[] nArray) {
        this.huW = nArray;
    }

    public void gQ(boolean bl2) {
        this.fhZ = bl2;
    }

    public boolean bgD() {
        return this.fhZ;
    }

    public void gL(boolean bl2) {
        this.fhD = bl2;
    }

    public boolean bgE() {
        return this.fhD;
    }

    public void ky(boolean bl2) {
        this.eCD = bl2;
    }

    public boolean bgF() {
        return this.eCD;
    }

    public void wG(int n2) {
        this.fhL = n2;
    }

    public int bgG() {
        return this.fhL;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void wH(int n2) {
        this.fhR = n2;
    }

    public int bgH() {
        return this.fhR;
    }

    public void gC(float f2) {
        this.fhS = f2;
    }

    public float bgI() {
        return this.fhS;
    }

    public void kz(boolean bl2) {
        this.gfQ = bl2;
    }

    public boolean bgJ() {
        return this.gfQ;
    }

    public void kA(boolean bl2) {
        this.gfR = bl2;
    }

    public boolean bgK() {
        return this.gfR;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void wI(int n2) {
        this.huY = n2;
    }

    public int bgL() {
        return this.huY;
    }

    public void aG(SFVector3 sFVector3) {
        this.fhK = sFVector3;
    }

    public SFVector3 aBq() {
        return this.fhK;
    }

    public void gD(float f2) {
        this.fhQ = f2;
    }

    public float bgM() {
        return this.fhQ;
    }

    public final boolean bgN() {
        return this.huX;
    }

    public final void kB(boolean bl2) {
        this.huX = bl2;
    }
}

