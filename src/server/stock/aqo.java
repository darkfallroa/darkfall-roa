// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class aqo
extends cxd {
    public static final int aPc = 1;
    public static final int aPd = 2;
    public static final int aPe = 4;
    public static final int aPf = 8;
    public static final int aPg = 16;
    public static final int aPh = 32;
    public static final int aPi = 64;
    public static final int aPj = 128;
    public static final int aPk = 256;
    public static final int aPl = 512;
    public static final int aPm = 1024;
    public static final int aPn = 2048;
    public static final int aPo = 4096;
    public static final int aPp = 8192;
    public static final int aPq = 16384;
    public static final int aPr = 32768;
    public static final int aPs = 65536;
    public static final int aPt = 131072;
    public static final int aPu = 262144;
    public static final int aPv = 524288;
    public static final int aPw = 0x100000;
    public static final int aPx = 0;
    public static final int aPy = 1;
    private int aPz;
    private int aPA;
    private int NumberOfRays;
    private int NumParticlesPerLine;
    private boolean UseImpact;
    private boolean UseWindInfluence;
    private boolean UpdateAllLinesEveryFrame;
    private boolean V;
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

    aqo() {
        this.cd(1038);
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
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

    public void setImpactLifeTime(float f2) {
        this.ImpactLifeTime = f2;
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

    public void setMaxParticleSwingFrequency(float f2) {
        this.MaxParticleSwingFrequency = f2;
    }

    public float getMaxParticleSwingRadius() {
        return this.MaxParticleSwingRadius;
    }

    public void setMaxParticleSwingRadius(float f2) {
        this.MaxParticleSwingRadius = f2;
    }

    public float getMaxWindLerp() {
        return this.MaxWindLerp;
    }

    public void setMaxWindLerp(float f2) {
        this.MaxWindLerp = f2;
    }

    public int getNumberOfRays() {
        return this.NumberOfRays;
    }

    public void setNumberOfRays(int n2) {
        this.NumberOfRays = n2;
    }

    public int getNumParticlesPerLine() {
        return this.NumParticlesPerLine;
    }

    public void setNumParticlesPerLine(int n2) {
        this.NumParticlesPerLine = n2;
    }

    public int BJ() {
        return this.aPz;
    }

    public void eU(int n2) {
        this.aPz = n2;
    }

    public int BK() {
        return this.aPA;
    }

    public void eV(int n2) {
        this.aPA = n2;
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

    public void setUpdateAllLinesEveryFrame(boolean bl2) {
        this.UpdateAllLinesEveryFrame = bl2;
    }

    public boolean isUseCollisionTest() {
        return this.UseCollisionTest;
    }

    public void setUseCollisionTest(boolean bl2) {
        this.UseCollisionTest = bl2;
    }

    public boolean isUseImpact() {
        return this.UseImpact;
    }

    public void setUseImpact(boolean bl2) {
        this.UseImpact = bl2;
    }

    public boolean isUseWindInfluence() {
        return this.UseWindInfluence;
    }

    public void setUseWindInfluence(boolean bl2) {
        this.UseWindInfluence = bl2;
    }
}

