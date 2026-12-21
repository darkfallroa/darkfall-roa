// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class izd
extends lfg {
    public static final int FR = 1;
    public static final int FS = 2;
    public static final int fBT = 4;
    public static final int fBU = 8;
    public static final int fCd = 16;
    public static final int FW = 32;
    public static final int FX = 64;
    public static final int FY = 128;
    public static final int FZ = 256;
    public static final int Gp = 512;
    public static final int Gq = 1024;
    public static final int fCi = 2048;
    public static final int gmq = 4096;
    public static final int hnT = 8192;
    public static final int fCj = 16384;
    private String TextureName;
    private int jpz;
    private SFVector3 fCl;
    private float ParticleLifeTime;
    private int NumTextures;
    private float StartScale;
    private float EndScale;
    private float StartRotation;
    private float EndRotation;
    private SFColorRGBA StartColor;
    private SFColorRGBA EndColor;
    private boolean fCq;
    private float fCr = 0.0f;
    float StartTime;
    float DepthModifier;

    public izd() {
        this.cd(2564);
    }

    public void a(izd izd2) {
        this.TextureName = izd2.TextureName;
        this.jpz = izd2.jpz;
        this.fCl = izd2.fCl;
        this.ParticleLifeTime = izd2.ParticleLifeTime;
        this.NumTextures = izd2.NumTextures;
        this.StartScale = izd2.StartScale;
        this.EndScale = izd2.EndScale;
        this.StartRotation = izd2.StartRotation;
        this.EndRotation = izd2.EndRotation;
        this.StartColor = izd2.StartColor;
        this.EndColor = izd2.EndColor;
        this.fCq = izd2.fCq;
        this.StartTime = izd2.StartTime;
        this.DepthModifier = izd2.DepthModifier;
        this.fCr = izd2.fCr;
        super.a(izd2);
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

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
    }

    public float getEndScale() {
        return this.EndScale;
    }

    public void setEndScale(float f2) {
        this.EndScale = f2;
    }

    public int bLQ() {
        return this.jpz;
    }

    public void Ex(int n2) {
        this.jpz = n2;
    }

    public int getNumTextures() {
        return this.NumTextures;
    }

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
    }

    public SFVector3 getParticlePosition() {
        return this.fCl;
    }

    public void setParticlePosition(SFVector3 sFVector3) {
        this.fCl = sFVector3;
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

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public float getStartScale() {
        return this.StartScale;
    }

    public void setStartScale(float f2) {
        this.StartScale = f2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public boolean isUseHDRParticles() {
        return this.fCq;
    }

    public void setUseHDRParticles(boolean bl2) {
        this.fCq = bl2;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(float f2) {
        this.StartTime = f2;
    }

    public float getDepthModifier() {
        return this.DepthModifier;
    }

    public void setDepthModifier(float f2) {
        this.DepthModifier = f2;
    }

    public float getMotionBlurMultiplier() {
        return this.fCr;
    }

    public void setMotionBlurMultiplier(float f2) {
        this.fCr = f2;
    }
}

