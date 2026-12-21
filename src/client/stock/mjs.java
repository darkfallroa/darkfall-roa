// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mjs
extends mjq {
    public static final int bleg = 1;
    public static final int bleh = 2;
    public static final int blei = 4;
    public static final int blej = 8;
    public static final int blek = 16;
    public static final int blel = 32;
    public static final int blem = 64;
    public static final int blen = 128;
    public static final int bleo = 256;
    public static final int blep = 512;
    public static final int bleq = 1024;
    public static final int bler = 2048;
    public static final int bles = 4096;
    public static final int blet = 8192;
    public static final int bleu = 16384;
    public static final int blev = 32768;
    public static final int blew = 65536;
    public static final int blex = 131072;
    public static final int bley = 262144;
    public static final int blez = 524288;
    public static final int blfa = 0x100000;
    public static final int blfb = 0x200000;
    public static final int blfc = 0x400000;
    public static final int blfd = 0x800000;
    public static final int blfe = 0x1000000;
    public static final int blff = 0x2000000;
    private int blfg = 0;
    private String TextureName = null;
    private SFVector3 blec = null;
    private float ParticleLifeTime = 0.0f;
    private float blfh = 0.0f;
    private float ParticleAcceleration = 0.0f;
    private float blfi = 0.0f;
    private SFVector3 blfj = null;
    private SFVector3 blfk = null;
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
    private boolean bled = false;
    private float blee = 0.0f;
    private float ScaleY = 1.0f;

    mjs() {
        this.clt(2563);
    }

    public void aaa(mjs mjs2) {
        this.blfg = mjs2.blfg;
        this.TextureName = mjs2.TextureName;
        this.blec = mjs2.blec;
        this.ParticleLifeTime = mjs2.ParticleLifeTime;
        this.blfh = mjs2.blfh;
        this.ParticleAcceleration = mjs2.ParticleAcceleration;
        this.blfi = mjs2.blfi;
        this.blfj = mjs2.blfj;
        this.blfk = mjs2.blfk;
        this.PullAcceleration = mjs2.PullAcceleration;
        this.GravityInfluence = mjs2.GravityInfluence;
        this.WindInfluence = mjs2.WindInfluence;
        this.NumTextures = mjs2.NumTextures;
        this.StartScale = mjs2.StartScale;
        this.EndScale = mjs2.EndScale;
        this.StartRotation = mjs2.StartRotation;
        this.EndRotation = mjs2.EndRotation;
        this.StartColor = mjs2.StartColor;
        this.EndColor = mjs2.EndColor;
        this.ScaleTurbulencePercent = mjs2.ScaleTurbulencePercent;
        this.RotationTurbulencePercent = mjs2.RotationTurbulencePercent;
        this.ColorTurbulencePercent = mjs2.ColorTurbulencePercent;
        this.NumParticles = mjs2.NumParticles;
        this.AnimationFrequency = mjs2.AnimationFrequency;
        this.bled = mjs2.bled;
        this.blee = mjs2.blee;
        this.ScaleY = mjs2.ScaleY;
        super.aaa(mjs2);
    }

    public int rga() {
        return this.blfg;
    }

    public void dqz(int n) {
        this.blfg = n;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public SFVector3 getParticlePosition() {
        return this.blec;
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.blec = sFVector3;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f) {
        this.ParticleLifeTime = f;
    }

    public float getParticleOffsetScale() {
        return this.blfh;
    }

    public void setParticleOffsetScale(float f) {
        this.blfh = f;
    }

    public float getParticleAcceleration() {
        return this.ParticleAcceleration;
    }

    public void setParticleAcceleration(float f) {
        this.ParticleAcceleration = f;
    }

    public float getParticleStartSpeed() {
        return this.blfi;
    }

    public void setParticleStartSpeed(float f) {
        this.blfi = f;
    }

    public SFVector3 getParticleStartDirection() {
        return this.blfj;
    }

    public void setParticleStartDirection(SFVector3 sFVector3) {
        this.blfj = sFVector3;
    }

    public SFVector3 rgb() {
        return this.blfk;
    }

    public void setPullPoint(SFVector3 sFVector3) {
        this.blfk = sFVector3;
    }

    public float getPullAcceleration() {
        return this.PullAcceleration;
    }

    public void setPullAcceleration(float f) {
        this.PullAcceleration = f;
    }

    public float getGravityInfluence() {
        return this.GravityInfluence;
    }

    public void setGravityInfluence(float f) {
        this.GravityInfluence = f;
    }

    public float getWindInfluence() {
        return this.WindInfluence;
    }

    public void setWindInfluence(float f) {
        this.WindInfluence = f;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n) {
        this.NumTextures = n;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f) {
        this.EndRotation = f;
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

    public void setScaleTurbulencePercent(float f) {
        this.ScaleTurbulencePercent = f;
    }

    public float getRotationTurbulencePercent() {
        return this.RotationTurbulencePercent;
    }

    public void setRotationTurbulencePercent(float f) {
        this.RotationTurbulencePercent = f;
    }

    public float getColorTurbulencePercent() {
        return this.ColorTurbulencePercent;
    }

    public void setColorTurbulencePercent(float f) {
        this.ColorTurbulencePercent = f;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n) {
        this.NumParticles = n;
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public boolean isUseHDRParticles() {
        return this.bled;
    }

    public void setUseHDRParticles(boolean bl) {
        this.bled = bl;
    }

    public float getMotionBlurMultiplier() {
        return this.blee;
    }

    public void setMotionBlurMultiplier(float f) {
        this.blee = f;
    }

    public void setScaleY(float f) {
        this.ScaleY = f;
    }

    public float getScaleY() {
        return this.ScaleY;
    }
}

