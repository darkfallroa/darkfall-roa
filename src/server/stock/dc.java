// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dc
extends kgr {
    public SFGUID eQ = null;
    public SFGUID bT = null;
    public SFVector3 Position = null;
    public jei Rotation = null;
    public SFVector3 StartDirection = null;
    public float eR = 0.0f;
    public float eS = 0.0f;
    public float eT = 0.0f;
    public float eU = 0.0f;
    public float eV = 0.0f;
    public float MaxVelocity = 0.0f;
    public SFVector3 eW = null;
    public boolean eX = false;
    public boolean eY = false;
    public boolean eZ = false;
    public boolean fa = false;
    public SFGUID[] fb = null;
    public boolean fc = true;
    public boolean fd = true;
    public int fe = 0;

    dc() {
        this.cd(2309);
    }

    @Override
    public void i(SFGUID sFGUID) {
        super.i(sFGUID);
        this.eQ = sFGUID;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public float bG() {
        return this.eR;
    }

    public void p(float f2) {
        this.eR = f2;
    }

    public float bH() {
        return this.eS;
    }

    public void q(float f2) {
        this.eS = f2;
    }

    public float bI() {
        return this.eT;
    }

    public void r(float f2) {
        this.eT = f2;
    }

    public float bJ() {
        return this.eU;
    }

    public void s(float f2) {
        this.eU = f2;
    }

    public float bK() {
        return this.eV;
    }

    public void t(float f2) {
        this.eV = f2;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }

    public SFVector3 bL() {
        return this.eW;
    }

    public void c(SFVector3 sFVector3) {
        this.eW = sFVector3;
    }

    public boolean bM() {
        return this.eX;
    }

    public void f(boolean bl2) {
        this.eX = bl2;
    }

    public boolean bN() {
        return this.eY;
    }

    public void g(boolean bl2) {
        this.eY = bl2;
    }

    public boolean bO() {
        return this.eZ;
    }

    public void h(boolean bl2) {
        this.eZ = bl2;
    }

    public boolean bP() {
        return this.fa;
    }

    public void i(boolean bl2) {
        this.fa = bl2;
    }

    public SFGUID[] bQ() {
        return this.fb;
    }

    public void a(SFGUID[] sFGUIDArray) {
        this.fb = sFGUIDArray;
    }

    public SFGUID bR() {
        return this.eQ;
    }

    public void j(SFGUID sFGUID) {
        this.eQ = sFGUID;
    }
}

