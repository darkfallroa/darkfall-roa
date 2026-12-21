// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SfSpecialEffectRenderBox
extends SFSpecialEffect {
    SFSpecialEffectRenderboxAtom dvE = null;
    private int NumberOfRays;
    private int NumParticlesPerLine;
    private boolean UseImpact;
    private boolean UseWindInfluence;
    private boolean UpdateAllLinesEveryFrame;
    private boolean UseCollisionTest;
    private float MaxWindLerp;
    private float ImpactLifeTime;
    private float MaxParticleSwingRadius;
    private float MaxParticleSwingFrequency;
    private SFColorRGBA MainColor;
    private SFColorRGBA ImpactStartColor;
    private SFColorRGBA ImpactEndColor;
    private SFVector3 StartingDirection;
    private SFVector3 OffsetValues;
    private SFVector2 TextureRepeat;
    private SFVector2 TextureScale;
    private SFVector2 TextureScrollSpeed;
    private SFVector2 ImpactTextureStartScale;
    private SFVector2 ImpactTextureEndScale;
    private int RenderBoxUsageType;
    private String MainTexture;
    private String ImpactTexture;
    private boolean AttachToCamera;
    private float FadeOutPercentTime = 1.0f;
    private boolean TreatOffsetAsRadius = true;
    kli EffectRelation = null;
    private int TickCreation = 0;

    public SfSpecialEffectRenderBox() {
        this.EffectClassType = 57;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeRenderBox();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createRenderBox();
        this.TickCreation = this.MessageDelegator.yx().TickCount;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.isRelationEffect() && this.EffectRelation == null && this.CurrentTime.TickCount > this.TickCreation + 2) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.dvE.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SfSpecialEffectRenderBox sfSpecialEffectRenderBox = (SfSpecialEffectRenderBox)sFSpecialEffect;
        sfSpecialEffectRenderBox.NumberOfRays = this.NumberOfRays;
        sfSpecialEffectRenderBox.NumParticlesPerLine = this.NumParticlesPerLine;
        sfSpecialEffectRenderBox.UseImpact = this.UseImpact;
        sfSpecialEffectRenderBox.UseWindInfluence = this.UseWindInfluence;
        sfSpecialEffectRenderBox.UpdateAllLinesEveryFrame = this.UpdateAllLinesEveryFrame;
        sfSpecialEffectRenderBox.UseCollisionTest = this.UseCollisionTest;
        sfSpecialEffectRenderBox.MaxWindLerp = this.MaxWindLerp;
        sfSpecialEffectRenderBox.ImpactLifeTime = this.ImpactLifeTime;
        sfSpecialEffectRenderBox.MaxParticleSwingRadius = this.MaxParticleSwingRadius;
        sfSpecialEffectRenderBox.MaxParticleSwingFrequency = this.MaxParticleSwingRadius;
        sfSpecialEffectRenderBox.MainColor = this.MainColor;
        sfSpecialEffectRenderBox.ImpactStartColor = this.ImpactStartColor;
        sfSpecialEffectRenderBox.ImpactEndColor = this.ImpactEndColor;
        sfSpecialEffectRenderBox.StartingDirection = this.StartingDirection;
        sfSpecialEffectRenderBox.OffsetValues = this.OffsetValues;
        sfSpecialEffectRenderBox.TextureRepeat = this.TextureRepeat;
        sfSpecialEffectRenderBox.TextureScale = this.TextureScale;
        sfSpecialEffectRenderBox.TextureScrollSpeed = this.TextureScrollSpeed;
        sfSpecialEffectRenderBox.ImpactTextureStartScale = this.ImpactTextureStartScale;
        sfSpecialEffectRenderBox.ImpactTextureEndScale = this.ImpactTextureEndScale;
        sfSpecialEffectRenderBox.RenderBoxUsageType = this.RenderBoxUsageType;
        sfSpecialEffectRenderBox.MainTexture = this.MainTexture;
        sfSpecialEffectRenderBox.ImpactTexture = this.ImpactTexture;
        sfSpecialEffectRenderBox.AttachToCamera = this.AttachToCamera;
        sfSpecialEffectRenderBox.FadeOutPercentTime = this.FadeOutPercentTime;
        sfSpecialEffectRenderBox.TreatOffsetAsRadius = this.TreatOffsetAsRadius;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NumberOfRays = 100;
        this.NumParticlesPerLine = 10;
        this.UseImpact = false;
        this.UseWindInfluence = false;
        this.UpdateAllLinesEveryFrame = true;
        this.UseCollisionTest = false;
        this.MaxWindLerp = 0.5f;
        this.ImpactLifeTime = 3.0f;
        this.MaxParticleSwingRadius = 0.1f;
        this.MaxParticleSwingFrequency = 1.0f;
        this.MainColor = SFColorRGBA.BRIGHT_WHITE;
        this.ImpactStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.ImpactEndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.StartingDirection = new SFVector3(0.0f, -1.0f, 0.0f);
        this.OffsetValues = new SFVector3(20.0f, 30.0f, 20.0f);
        this.TextureRepeat = new SFVector2(1.0f, 4.0f);
        this.TextureScale = new SFVector2(0.1f, 0.25f);
        this.TextureScrollSpeed = new SFVector2(0.0f, -5.0f);
        this.ImpactTextureStartScale = new SFVector2(0.1f, 0.1f);
        this.ImpactTextureEndScale = new SFVector2(0.3f, 0.3f);
        this.RenderBoxUsageType = 0;
        this.MainTexture = "";
        this.ImpactTexture = "";
        this.AttachToCamera = false;
        this.FadeOutPercentTime = 1.0f;
        this.TreatOffsetAsRadius = true;
    }

    private void createRenderBox() {
        this.dvE = (SFSpecialEffectRenderboxAtom)AtomFactory.createSpecialEffectAtom(23);
        this.dvE.setGUID(this.getMainAtomGuid());
        this.dvE.setActive(true);
        this.dvE.setNumberOfRays(this.NumberOfRays);
        this.dvE.setNumParticlesPerLine(this.NumParticlesPerLine);
        this.dvE.setUseImpact(this.UseImpact);
        this.dvE.setUseWindInfluence(this.UseWindInfluence);
        this.dvE.setUpdateAllLinesEveryFrame(this.UpdateAllLinesEveryFrame);
        this.dvE.setUseCollisionTest(this.UseCollisionTest);
        this.dvE.setMaxWindLerp(this.MaxWindLerp);
        this.dvE.setImpactLifeTime(this.ImpactLifeTime);
        this.dvE.setMaxParticleSwingFrequency(this.MaxParticleSwingFrequency);
        this.dvE.setMaxParticleSwingRadius(this.MaxParticleSwingRadius);
        this.dvE.setMainColor(this.MainColor);
        this.dvE.setImpactStartColor(this.ImpactStartColor);
        this.dvE.setImpactEndColor(this.ImpactEndColor);
        this.dvE.setStartingDirection(this.StartingDirection);
        this.dvE.setTextureRepeat(this.TextureRepeat);
        this.dvE.setTextureScale(this.TextureScale);
        this.dvE.setTextureScrollSpeed(this.TextureScrollSpeed);
        this.dvE.setImpactTextureStartScale(this.ImpactTextureStartScale);
        this.dvE.setImpactTextureEndScale(this.ImpactTextureEndScale);
        this.dvE.setRenderBoxUsageType(this.RenderBoxUsageType);
        this.dvE.setMainTexture(this.MainTexture);
        this.dvE.setImpactTexture(this.ImpactTexture);
        this.dvE.setAttachToCamera(this.AttachToCamera);
        if (this.TreatOffsetAsRadius) {
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.y -= this.OffsetValues.y;
            SFVector3 sFVector32 = new SFVector3(this.OffsetValues);
            sFVector32.y *= 2.0f;
            this.dvE.setOffsetValues(sFVector32);
            this.dvE.setPosition(sFVector3);
        } else {
            this.dvE.setOffsetValues(this.OffsetValues);
            this.dvE.setPosition(this.getTargetPosition());
        }
        this.MessageDelegator.a(this.dvE);
    }

    private void removeRenderBox() {
        if (this.dvE != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.dvE);
            this.dvE = null;
        }
    }

    public boolean isAttachToCamera() {
        return this.AttachToCamera;
    }

    public void setAttachToCamera(boolean bl2) {
        this.AttachToCamera = bl2;
    }

    public float getFadeOutPercentTime() {
        return this.FadeOutPercentTime;
    }

    public void setFadeOutPercentTime(float f2) {
        this.FadeOutPercentTime = f2;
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

    public SFVector3 getOffsetValues() {
        return this.OffsetValues;
    }

    public void setOffsetValues(SFVector3 sFVector3) {
        this.OffsetValues = sFVector3;
    }

    public int getRenderBoxUsageType() {
        return this.RenderBoxUsageType;
    }

    public void setRenderBoxUsageType(int n2) {
        this.RenderBoxUsageType = n2;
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

    public boolean isTreatOffsetAsRadius() {
        return this.TreatOffsetAsRadius;
    }

    public void setTreatOffsetAsRadius(boolean bl2) {
        this.TreatOffsetAsRadius = bl2;
    }
}

