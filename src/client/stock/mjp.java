// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mjp
extends mjq {
    public static final int bldm = 1;
    public static final int bldn = 2;
    public static final int bldo = 4;
    public static final int bldp = 8;
    public static final int bldq = 16;
    public static final int bldr = 32;
    public static final int blds = 64;
    public static final int bldt = 128;
    public static final int bldu = 256;
    public static final int bldv = 512;
    public static final int bldw = 1024;
    public static final int bldx = 2048;
    public static final int bldy = 4096;
    public static final int bldz = 8192;
    public static final int blea = 16384;
    private String TextureName;
    private int bleb;
    private SFVector3 blec;
    private float ParticleLifeTime;
    private int NumTextures;
    private float StartScale;
    private float EndScale;
    private float StartRotation;
    private float EndRotation;
    private SFColorRGBA StartColor;
    private SFColorRGBA EndColor;
    private boolean bled;
    private float blee = 0.0f;
    float StartTime;
    float DepthModifier;

    public mjp() {
        this.clt(2564);
    }

    public void aaa(mjp mjp2) {
        this.TextureName = mjp2.TextureName;
        this.bleb = mjp2.bleb;
        this.blec = mjp2.blec;
        this.ParticleLifeTime = mjp2.ParticleLifeTime;
        this.NumTextures = mjp2.NumTextures;
        this.StartScale = mjp2.StartScale;
        this.EndScale = mjp2.EndScale;
        this.StartRotation = mjp2.StartRotation;
        this.EndRotation = mjp2.EndRotation;
        this.StartColor = mjp2.StartColor;
        this.EndColor = mjp2.EndColor;
        this.bled = mjp2.bled;
        this.StartTime = mjp2.StartTime;
        this.DepthModifier = mjp2.DepthModifier;
        this.blee = mjp2.blee;
        super.aaa(mjp2);
    }

    public SFColorRGBA getEndColor() {
        return this.EndColor;
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.EndColor = sFColorRGBA;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f) {
        this.EndRotation = f;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f) {
        this.EndScale = f;
    }

    public int rfz() {
        return this.bleb;
    }

    public void dqx(int n) {
        this.bleb = n;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n) {
        this.NumTextures = n;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f) {
        this.ParticleLifeTime = f;
    }

    public SFVector3 getParticlePosition() {
        return this.blec;
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.blec = sFVector3;
    }

    public SFColorRGBA getStartColor() {
        return this.StartColor;
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.StartColor = sFColorRGBA;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f) {
        this.StartScale = f;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUseHDRParticles() {
        return this.bled;
    }

    public void setUseHDRParticles(boolean bl) {
        this.bled = bl;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(float f) {
        this.StartTime = f;
    }

    public float getDepthModifier() {
        return this.DepthModifier;
    }

    public void setDepthModifier(float f) {
        this.DepthModifier = f;
    }

    public float getMotionBlurMultiplier() {
        return this.blee;
    }

    public void setMotionBlurMultiplier(float f) {
        this.blee = f;
    }
}

