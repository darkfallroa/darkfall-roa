// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class euu
extends lfg {
    public static final int FR = 1;
    public static final int FS = 2;
    public static final int fBT = 4;
    public static final int fBU = 8;
    public static final int fBV = 16;
    public static final int fBW = 32;
    public static final int fBX = 64;
    public static final int fBY = 128;
    public static final int fBZ = 256;
    public static final int fCa = 512;
    public static final int fCb = 1024;
    public static final int fCc = 2048;
    public static final int fCd = 4096;
    public static final int FW = 8192;
    public static final int FX = 16384;
    public static final int FY = 32768;
    public static final int FZ = 65536;
    public static final int Gp = 131072;
    public static final int Gq = 262144;
    public static final int fCe = 524288;
    public static final int fCf = 0x100000;
    public static final int fCg = 0x200000;
    public static final int Gr = 0x400000;
    public static final int fCh = 0x800000;
    public static final int fCi = 0x1000000;
    public static final int fCj = 0x2000000;
    private int fCk = 0;
    private String TextureName = null;
    private SFVector3 fCl = null;
    private float ParticleLifeTime = 0.0f;
    private float fCm = 0.0f;
    private float ParticleAcceleration = 0.0f;
    private float fCn = 0.0f;
    private SFVector3 fCo = null;
    private SFVector3 fCp = null;
    private float PullAcceleration = 0.0f;
    private float GravityInfluence = 0.0f;
    private float WindInfluence = 0.0f;
    private int NumTextures = 0;
    private float StartScale = 0.0f;
    private float EndScale = 0.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private SFColorRGBA StartColor = null;
    private SFColorRGBA EndColor = null;
    private float ScaleTurbulencePercent = 0.0f;
    private float RotationTurbulencePercent = 0.0f;
    private float ColorTurbulencePercent = 0.0f;
    private int NumParticles = 0;
    private float AnimationFrequency = 0.0f;
    private boolean fCq = false;
    private float fCr = 0.0f;
    private float ScaleY = 1.0f;

    euu() {
        this.cd(2563);
    }

    public void a(euu euu2) {
        this.fCk = euu2.fCk;
        this.TextureName = euu2.TextureName;
        this.fCl = euu2.fCl;
        this.ParticleLifeTime = euu2.ParticleLifeTime;
        this.fCm = euu2.fCm;
        this.ParticleAcceleration = euu2.ParticleAcceleration;
        this.fCn = euu2.fCn;
        this.fCo = euu2.fCo;
        this.fCp = euu2.fCp;
        this.PullAcceleration = euu2.PullAcceleration;
        this.GravityInfluence = euu2.GravityInfluence;
        this.WindInfluence = euu2.WindInfluence;
        this.NumTextures = euu2.NumTextures;
        this.StartScale = euu2.StartScale;
        this.EndScale = euu2.EndScale;
        this.StartRotation = euu2.StartRotation;
        this.EndRotation = euu2.EndRotation;
        this.StartColor = euu2.StartColor;
        this.EndColor = euu2.EndColor;
        this.ScaleTurbulencePercent = euu2.ScaleTurbulencePercent;
        this.RotationTurbulencePercent = euu2.RotationTurbulencePercent;
        this.ColorTurbulencePercent = euu2.ColorTurbulencePercent;
        this.NumParticles = euu2.NumParticles;
        this.AnimationFrequency = euu2.AnimationFrequency;
        this.fCq = euu2.fCq;
        this.fCr = euu2.fCr;
        this.ScaleY = euu2.ScaleY;
        super.a(euu2);
    }

    public int aIx() {
        return this.fCk;
    }

    public void rC(int n2) {
        this.fCk = n2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public SFVector3 getParticlePosition() {
        return this.fCl;
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.fCl = sFVector3;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
    }

    public float getParticleOffsetScale() {
        return this.fCm;
    }

    public void setParticleOffsetScale(float f2) {
        this.fCm = f2;
    }

    public float getParticleAcceleration() {
        return this.ParticleAcceleration;
    }

    public void setParticleAcceleration(float f2) {
        this.ParticleAcceleration = f2;
    }

    public float getParticleStartSpeed() {
        return this.fCn;
    }

    public void setParticleStartSpeed(float f2) {
        this.fCn = f2;
    }

    public SFVector3 getParticleStartDirection() {
        return this.fCo;
    }

    public void setParticleStartDirection(SFVector3 sFVector3) {
        this.fCo = sFVector3;
    }

    public SFVector3 getPullPoint() {
        return this.fCp;
    }

    public void setPullPoint(SFVector3 sFVector3) {
        this.fCp = sFVector3;
    }

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f2) {
        this.PullAcceleration = f2;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f2) {
        this.GravityInfluence = f2;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f2) {
        this.WindInfluence = f2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f2) {
        this.StartScale = f2;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f2) {
        this.EndScale = f2;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
    }

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public float getScaleTurbulencePercent() {
        return this.ScaleTurbulencePercent;
    }

    public void setScaleTurbulencePercent(float f2) {
        this.ScaleTurbulencePercent = f2;
    }

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f2) {
        this.RotationTurbulencePercent = f2;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f2) {
        this.ColorTurbulencePercent = f2;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
    }

    public boolean isUseHDRParticles() {
        return this.fCq;
    }

    public void setUseHDRParticles(boolean bl2) {
        this.fCq = bl2;
    }

    public float getMotionBlurMultiplier() {
        return this.fCr;
    }

    public void setMotionBlurMultiplier(float f2) {
        this.fCr = f2;
    }

    public void setScaleY(float f2) {
        this.ScaleY = f2;
    }

    public float getScaleY() {
        return this.ScaleY;
    }
}

