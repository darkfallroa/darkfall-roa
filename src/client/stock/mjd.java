// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class mjd
extends mje {
    public static final int blao = 1;
    public static final int blap = 2;
    public static final int blaq = 4;
    public static final int blar = 8;
    public static final int blas = 16;
    public static final int blat = 32;
    public static final int blau = 64;
    public static final int blav = 128;
    public static final int blaw = 256;
    public static final int blax = 512;
    public static final int blay = 1024;
    public static final int blaz = 2048;
    public static final int blba = 4096;
    public static final int blbb = 8192;
    public static final int blbc = 16384;
    public static final int blbd = 32768;
    public static final int blbe = 65536;
    public static final int blbf = 131072;
    public static final int blbg = 262144;
    public static final int blbh = 524288;
    public static final int blbi = 0x100000;
    public static final int blbj = 0;
    public static final int blbk = 1;
    private int blbl;
    private int blbm;
    private int NumberOfRays;
    private int NumParticlesPerLine;
    private boolean UseImpact;
    private boolean UseWindInfluence;
    private boolean UpdateAllLinesEveryFrame;
    private boolean njs;
    private boolean UseCollisionTest;
    private float MaxWindLerp;
    private float ImpactLifeTime;
    private float MaxParticleSwingRadius;
    private float MaxParticleSwingFrequency;
    private SFColorRGBA MainColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA ImpactStartColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA ImpactEndColor = SFColorRGBA.BRIGHT_WHITE;
    private SFVector3 StartingDirection = SFVector3.ZERO;
    private SFVector3 OffsetValues = SFVector3.ZERO;
    private SFVector3 Position = SFVector3.ZERO;
    private SFVector2 TextureRepeat = SFVector2.ZERO;
    private SFVector2 TextureScale = SFVector2.ZERO;
    private SFVector2 TextureScrollSpeed = SFVector2.ZERO;
    private SFVector2 ImpactTextureStartScale = SFVector2.ZERO;
    private SFVector2 ImpactTextureEndScale = SFVector2.ZERO;
    private String MainTexture = "";
    private String ImpactTexture = "";

    mjd() {
        this.clt(1038);
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public SFColorRGBA getImpactEndColor() {
        return this.ImpactEndColor;
    }

    public void setImpactEndColor(SFColorRGBA sFColorRGBA) {
        this.ImpactEndColor = sFColorRGBA;
    }

    public float getImpactLifeTime() {
        return this.ImpactLifeTime;
    }

    public void setImpactLifeTime(float f) {
        this.ImpactLifeTime = f;
    }

    public SFColorRGBA getImpactStartColor() {
        return this.ImpactStartColor;
    }

    public void setImpactStartColor(SFColorRGBA sFColorRGBA) {
        this.ImpactStartColor = sFColorRGBA;
    }

    public String getImpactTexture() {
        return this.ImpactTexture;
    }

    public void setImpactTexture(String string) {
        this.ImpactTexture = string;
    }

    public SFVector2 getImpactTextureEndScale() {
        return this.ImpactTextureEndScale;
    }

    public void setImpactTextureEndScale(SFVector2 sFVector2) {
        this.ImpactTextureEndScale = sFVector2;
    }

    public SFVector2 getImpactTextureStartScale() {
        return this.ImpactTextureStartScale;
    }

    public void setImpactTextureStartScale(SFVector2 sFVector2) {
        this.ImpactTextureStartScale = sFVector2;
    }

    public SFColorRGBA getMainColor() {
        return this.MainColor;
    }

    public void setMainColor(SFColorRGBA sFColorRGBA) {
        this.MainColor = sFColorRGBA;
    }

    public String getMainTexture() {
        return this.MainTexture;
    }

    public void setMainTexture(String string) {
        this.MainTexture = string;
    }

    public float getMaxParticleSwingFrequency() {
        return this.MaxParticleSwingFrequency;
    }

    public void setMaxParticleSwingFrequency(float f) {
        this.MaxParticleSwingFrequency = f;
    }

    public float getMaxParticleSwingRadius() {
        return this.MaxParticleSwingRadius;
    }

    public void setMaxParticleSwingRadius(float f) {
        this.MaxParticleSwingRadius = f;
    }

    public float getMaxWindLerp() {
        return this.MaxWindLerp;
    }

    public void setMaxWindLerp(float f) {
        this.MaxWindLerp = f;
    }

    public int getNumberOfRays() {
        return this.NumberOfRays;
    }

    public void setNumberOfRays(int n) {
        this.NumberOfRays = n;
    }

    public int getNumParticlesPerLine() {
        return this.NumParticlesPerLine;
    }

    public void setNumParticlesPerLine(int n) {
        this.NumParticlesPerLine = n;
    }

    public int rfc() {
        return this.blbl;
    }

    public void dqn(int n) {
        this.blbl = n;
    }

    public int rfd() {
        return this.blbm;
    }

    public void dqo(int n) {
        this.blbm = n;
    }

    public SFVector3 getOffsetValues() {
        return this.OffsetValues;
    }

    public void setOffsetValues(SFVector3 sFVector3) {
        this.OffsetValues = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getStartingDirection() {
        return this.StartingDirection;
    }

    public void setStartingDirection(SFVector3 sFVector3) {
        this.StartingDirection = sFVector3;
    }

    public SFVector2 getTextureRepeat() {
        return this.TextureRepeat;
    }

    public void setTextureRepeat(SFVector2 sFVector2) {
        this.TextureRepeat = sFVector2;
    }

    public SFVector2 getTextureScale() {
        return this.TextureScale;
    }

    public void setTextureScale(SFVector2 sFVector2) {
        this.TextureScale = sFVector2;
    }

    public SFVector2 getTextureScrollSpeed() {
        return this.TextureScrollSpeed;
    }

    public void setTextureScrollSpeed(SFVector2 sFVector2) {
        this.TextureScrollSpeed = sFVector2;
    }

    public boolean isUpdateAllLinesEveryFrame() {
        return this.UpdateAllLinesEveryFrame;
    }

    public void setUpdateAllLinesEveryFrame(boolean bl) {
        this.UpdateAllLinesEveryFrame = bl;
    }

    public boolean isUseCollisionTest() {
        return this.UseCollisionTest;
    }

    public void setUseCollisionTest(boolean bl) {
        this.UseCollisionTest = bl;
    }

    public boolean isUseImpact() {
        return this.UseImpact;
    }

    public void setUseImpact(boolean bl) {
        this.UseImpact = bl;
    }

    public boolean isUseWindInfluence() {
        return this.UseWindInfluence;
    }

    public void setUseWindInfluence(boolean bl) {
        this.UseWindInfluence = bl;
    }
}

