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
    SFSpecialEffectRenderboxAtom ymn = null;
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
    dpp EffectRelation = null;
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
        this.TickCreation = this.MessageDelegator.fcs().TickCount;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.isRelationEffect() && this.EffectRelation == null && this.CurrentTime.TickCount > this.TickCreation + 2) {
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.ymn.getGUID(), this.getMainEffectObjectType());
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
        this.ymn = (SFSpecialEffectRenderboxAtom)AtomFactory.createSpecialEffectAtom(23);
        this.ymn.setGUID(this.getMainAtomGuid());
        this.ymn.setActive(true);
        this.ymn.setNumberOfRays(this.NumberOfRays);
        this.ymn.setNumParticlesPerLine(this.NumParticlesPerLine);
        this.ymn.setUseImpact(this.UseImpact);
        this.ymn.setUseWindInfluence(this.UseWindInfluence);
        this.ymn.setUpdateAllLinesEveryFrame(this.UpdateAllLinesEveryFrame);
        this.ymn.setUseCollisionTest(this.UseCollisionTest);
        this.ymn.setMaxWindLerp(this.MaxWindLerp);
        this.ymn.setImpactLifeTime(this.ImpactLifeTime);
        this.ymn.setMaxParticleSwingFrequency(this.MaxParticleSwingFrequency);
        this.ymn.setMaxParticleSwingRadius(this.MaxParticleSwingRadius);
        this.ymn.setMainColor(this.MainColor);
        this.ymn.setImpactStartColor(this.ImpactStartColor);
        this.ymn.setImpactEndColor(this.ImpactEndColor);
        this.ymn.setStartingDirection(this.StartingDirection);
        this.ymn.setTextureRepeat(this.TextureRepeat);
        this.ymn.setTextureScale(this.TextureScale);
        this.ymn.setTextureScrollSpeed(this.TextureScrollSpeed);
        this.ymn.setImpactTextureStartScale(this.ImpactTextureStartScale);
        this.ymn.setImpactTextureEndScale(this.ImpactTextureEndScale);
        this.ymn.setRenderBoxUsageType(this.RenderBoxUsageType);
        this.ymn.setMainTexture(this.MainTexture);
        this.ymn.setImpactTexture(this.ImpactTexture);
        this.ymn.setAttachToCamera(this.AttachToCamera);
        if (this.TreatOffsetAsRadius) {
            SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
            sFVector3.y -= this.OffsetValues.y;
            SFVector3 sFVector32 = new SFVector3(this.OffsetValues);
            sFVector32.y *= 2.0f;
            this.ymn.setOffsetValues(sFVector32);
            this.ymn.setPosition(sFVector3);
        } else {
            this.ymn.setOffsetValues(this.OffsetValues);
            this.ymn.setPosition(this.getTargetPosition());
        }
        this.MessageDelegator.aaa(this.ymn);
    }

    private void removeRenderBox() {
        if (this.ymn != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.ymn);
            this.ymn = null;
        }
    }

    public boolean isAttachToCamera() {
        return this.AttachToCamera;
    }

    public void setAttachToCamera(boolean bl) {
        this.AttachToCamera = bl;
    }

    public float getFadeOutPercentTime() {
        return this.FadeOutPercentTime;
    }

    public void setFadeOutPercentTime(float f) {
        this.FadeOutPercentTime = f;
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

    public SFVector3 getOffsetValues() {
        return this.OffsetValues;
    }

    public void setOffsetValues(SFVector3 sFVector3) {
        this.OffsetValues = sFVector3;
    }

    public int getRenderBoxUsageType() {
        return this.RenderBoxUsageType;
    }

    public void setRenderBoxUsageType(int n) {
        this.RenderBoxUsageType = n;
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

    public boolean isTreatOffsetAsRadius() {
        return this.TreatOffsetAsRadius;
    }

    public void setTreatOffsetAsRadius(boolean bl) {
        this.TreatOffsetAsRadius = bl;
    }
}

