// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mou
extends mpb {
    public SFGUID saj = null;
    public SFGUID eer = null;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public SFVector3 StartDirection = null;
    public float gsn = 0.0f;
    public float etu = 0.0f;
    public float yoq = 0.0f;
    public float pvy = 0.0f;
    public float gso = 0.0f;
    public float MaxVelocity = 0.0f;
    public SFVector3 bmqg = null;
    public boolean bmqh = false;
    public boolean bmqi = false;
    public boolean pvv = false;
    public boolean bmqj = false;
    public SFGUID[] gsp = null;
    public boolean bmqk = true;
    public boolean bmql = true;
    public int bkoy = 0;

    mou() {
        this.clt(2309);
    }

    @Override
    public void blu(SFGUID sFGUID) {
        super.blu(sFGUID);
        this.saj = sFGUID;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFVector3 getStartDirection() {
        return this.StartDirection;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public float ghl() {
        return this.gsn;
    }

    public void abt(float f) {
        this.gsn = f;
    }

    public float ggz() {
        return this.etu;
    }

    public void aik(float f) {
        this.etu = f;
    }

    public float jgl() {
        return this.yoq;
    }

    public void anw(float f) {
        this.yoq = f;
    }

    public float ghk() {
        return this.pvy;
    }

    public void aip(float f) {
        this.pvy = f;
    }

    public float ghm() {
        return this.gso;
    }

    public void abv(float f) {
        this.gso = f;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public SFVector3 rlv() {
        return this.bmqg;
    }

    public void aio(SFVector3 sFVector3) {
        this.bmqg = sFVector3;
    }

    public boolean rlw() {
        return this.bmqh;
    }

    public void bnm(boolean bl) {
        this.bmqh = bl;
    }

    public boolean rlx() {
        return this.bmqi;
    }

    public void bnn(boolean bl) {
        this.bmqi = bl;
    }

    public boolean ghh() {
        return this.pvv;
    }

    public void ani(boolean bl) {
        this.pvv = bl;
    }

    public boolean rly() {
        return this.bmqj;
    }

    public void bno(boolean bl) {
        this.bmqj = bl;
    }

    public SFGUID[] gib() {
        return this.gsp;
    }

    public void aad(SFGUID[] sFGUIDArray) {
        this.gsp = sFGUIDArray;
    }

    public SFGUID hlg() {
        return this.saj;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }
}

