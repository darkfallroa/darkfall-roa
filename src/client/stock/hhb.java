// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hhb
extends hge {
    private int EffectType;
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private SFGUID aace;
    private SFGUID akvb;
    private double Duration = -2.0;
    private nir SourceRotation;
    private SFGUID hjp;
    private boolean akvc = false;
    private boolean akvd = false;
    private float Velocity = 2.0f;

    hhb() {
        super(4117);
    }

    public void setSourceRotation(nir nir2) {
        this.SourceRotation = nir2;
    }

    public nir getSourceRotation() {
        return this.SourceRotation;
    }

    public void setVelocity(float f) {
        this.Velocity = f;
    }

    public float getVelocity() {
        return this.Velocity;
    }

    public void bai(boolean bl) {
        this.akvd = bl;
    }

    public boolean lvr() {
        return this.akvd;
    }

    public final double lvs() {
        return this.Duration;
    }

    public final void ahc(double d) {
        this.Duration = d;
    }

    public final int lvt() {
        return this.EffectType;
    }

    public final void cwf(int n) {
        this.EffectType = n;
    }

    public final SFVector3 lvu() {
        return this.SourcePosition;
    }

    public final void ahq(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final SFGUID lvv() {
        return this.hjp;
    }

    public final void bjw(SFGUID sFGUID) {
        this.hjp = sFGUID;
    }

    public final SFVector3 lvw() {
        return this.TargetPosition;
    }

    public final void ahr(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }

    public SFGUID lvx() {
        return this.akvb;
    }

    public void bjx(SFGUID sFGUID) {
        this.akvb = sFGUID;
    }

    public SFGUID jzr() {
        return this.aace;
    }

    public void bea(SFGUID sFGUID) {
        this.aace = sFGUID;
    }

    public void baj(boolean bl) {
        this.akvc = bl;
    }

    public boolean lvy() {
        return this.akvc;
    }
}

