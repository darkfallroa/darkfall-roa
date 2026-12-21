// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectDebrisParticleSystem
extends SFSpecialEffect {
    private LinkedList ParticleShooterList = ner.rzo();
    private String ParticleTexture = null;
    private int NumTextures = 1;
    private float AnimationFrequency = 0.0f;
    private float ParticleLifeTime = 0.0f;
    private SFColorRGBA MinColor = null;
    private SFColorRGBA MaxColor = null;
    private SFVector3 MinStartingAngle = null;
    private SFVector3 MaxStartingAngle = null;
    private int MinNumberOfDebris = 0;
    private int MaxNumberOfDebris = 0;
    private float MinStartVelocity = 1.0f;
    private float MaxStartVelocity = 2.0f;
    private float MinMass = 1.0f;
    private float MaxMass = 1.0f;
    private float MinDebrisScale = 0.0f;
    private float MaxDebrisScale = 0.0f;
    private float MinMaxTravel = 99999.0f;
    private float MaxMaxTravel = 99999.0f;
    private float MaxVelocity = 100.0f;
    private float StartRotation = 0.0f;
    private float EndRotation = 0.0f;
    private boolean UseHDRLParticles = false;
    private boolean UseCollision = true;
    private String ImpactEffectName = null;
    private String RelationEffectName = null;
    private boolean DoSplatterOnImpact = false;
    private boolean UseSphereLights = false;
    private int LightNumber = 7;
    private float LightRadiusMultiplier = 1.0f;
    private float MotionBlurModifier = 0.0f;
    private SFVector3 MinTargetOffset = null;
    private SFVector3 MaxTargetOffset = null;
    private int ImpactEffectType = 0;
    private int RelationEffectType = 0;

    SFSpecialEffectDebrisParticleSystem() {
        this.EffectClassType = 46;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeAll();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (this.ImpactEffectName != null && this.ImpactEffectName != "") {
            this.ImpactEffectType = SFSpecialEffectConstants.ago(this.ImpactEffectName);
            if (this.ImpactEffectType <= 0) {
                // empty if block
            }
        }
        if (this.RelationEffectName != null && this.RelationEffectName != "") {
            this.RelationEffectType = SFSpecialEffectConstants.ago(this.RelationEffectName);
            if (this.RelationEffectType <= 0) {
                // empty if block
            }
        }
        this.setDeltaPos(null);
        this.setDeltaRot(null);
        this.createParticleShooters();
        assert (!this.isRelationEffect()) : "This effect can NOT be a relationeffect";
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkShooters();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.ParticleTexture = "";
        this.NumTextures = 1;
        this.AnimationFrequency = 0.25f;
        this.ParticleLifeTime = 1.0f;
        this.MinColor = SFColorRGBA.BRIGHT_WHITE;
        this.MaxColor = SFColorRGBA.BRIGHT_WHITE;
        this.MinStartingAngle = new SFVector3(-0.78, -3.14, -0.78);
        this.MaxStartingAngle = new SFVector3(0.78, 3.14, 0.78);
        this.MinNumberOfDebris = 1;
        this.MaxNumberOfDebris = 5;
        this.MinStartVelocity = 25.0f;
        this.MaxStartVelocity = 40.0f;
        this.MinMass = 1.0f;
        this.MaxMass = 1.0f;
        this.MinDebrisScale = 1.0f;
        this.MaxDebrisScale = 2.0f;
        this.MinMaxTravel = 1000.0f;
        this.MaxMaxTravel = 1000.0f;
        this.MaxVelocity = 150.0f;
        this.StartRotation = 0.0f;
        this.EndRotation = 0.0f;
        this.UseHDRLParticles = false;
        this.UseCollision = true;
        this.ImpactEffectName = "";
        this.RelationEffectName = "";
        this.DoSplatterOnImpact = false;
        this.UseSphereLights = false;
        this.LightNumber = 7;
        this.LightRadiusMultiplier = 1.0f;
        this.MotionBlurModifier = 0.0f;
        this.MinTargetOffset = new SFVector3();
        this.MaxTargetOffset = new SFVector3();
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectDebrisParticleSystem sFSpecialEffectDebrisParticleSystem = (SFSpecialEffectDebrisParticleSystem)sFSpecialEffect;
        sFSpecialEffectDebrisParticleSystem.ParticleTexture = this.ParticleTexture;
        sFSpecialEffectDebrisParticleSystem.NumTextures = this.NumTextures;
        sFSpecialEffectDebrisParticleSystem.AnimationFrequency = this.AnimationFrequency;
        sFSpecialEffectDebrisParticleSystem.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectDebrisParticleSystem.MinColor = this.MinColor;
        sFSpecialEffectDebrisParticleSystem.MaxColor = this.MaxColor;
        sFSpecialEffectDebrisParticleSystem.MinStartingAngle = this.MinStartingAngle;
        sFSpecialEffectDebrisParticleSystem.MaxStartingAngle = this.MaxStartingAngle;
        sFSpecialEffectDebrisParticleSystem.MinNumberOfDebris = this.MinNumberOfDebris;
        sFSpecialEffectDebrisParticleSystem.MaxNumberOfDebris = this.MaxNumberOfDebris;
        sFSpecialEffectDebrisParticleSystem.MinStartVelocity = this.MinStartVelocity;
        sFSpecialEffectDebrisParticleSystem.MaxStartVelocity = this.MaxStartVelocity;
        sFSpecialEffectDebrisParticleSystem.MinMass = this.MinMass;
        sFSpecialEffectDebrisParticleSystem.MaxMass = this.MaxMass;
        sFSpecialEffectDebrisParticleSystem.MinDebrisScale = this.MinDebrisScale;
        sFSpecialEffectDebrisParticleSystem.MaxDebrisScale = this.MaxDebrisScale;
        sFSpecialEffectDebrisParticleSystem.MinMaxTravel = this.MinMaxTravel;
        sFSpecialEffectDebrisParticleSystem.MaxMaxTravel = this.MaxMaxTravel;
        sFSpecialEffectDebrisParticleSystem.MaxVelocity = this.MaxVelocity;
        sFSpecialEffectDebrisParticleSystem.StartRotation = this.StartRotation;
        sFSpecialEffectDebrisParticleSystem.EndRotation = this.EndRotation;
        sFSpecialEffectDebrisParticleSystem.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectDebrisParticleSystem.UseCollision = this.UseCollision;
        sFSpecialEffectDebrisParticleSystem.ImpactEffectName = this.ImpactEffectName;
        sFSpecialEffectDebrisParticleSystem.RelationEffectName = this.RelationEffectName;
        sFSpecialEffectDebrisParticleSystem.DoSplatterOnImpact = this.DoSplatterOnImpact;
        sFSpecialEffectDebrisParticleSystem.UseSphereLights = this.UseSphereLights;
        sFSpecialEffectDebrisParticleSystem.LightNumber = this.LightNumber;
        sFSpecialEffectDebrisParticleSystem.LightRadiusMultiplier = this.LightRadiusMultiplier;
        sFSpecialEffectDebrisParticleSystem.MotionBlurModifier = this.MotionBlurModifier;
        sFSpecialEffectDebrisParticleSystem.MinTargetOffset = this.MinTargetOffset;
        sFSpecialEffectDebrisParticleSystem.MaxTargetOffset = this.MaxTargetOffset;
    }

    private void createParticleShooters() {
        int n = this.MinNumberOfDebris + (int)((double)(this.MaxNumberOfDebris - this.MinNumberOfDebris) * Math.random());
        if (n <= 0) {
            n = 1;
        }
        for (int i = 0; i < n; ++i) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = null;
            sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
            sFSpecialEffectParticleAtom.setGUID(this.getNewEffectGuid());
            SFColorRGBA sFColorRGBA = SFColorRGBA.randomColorFromMinMax(this.MinColor, this.MaxColor);
            float f = this.getRandomFloatValue(this.MinDebrisScale, this.MaxDebrisScale);
            SFVector3 sFVector3 = SFVector3.getRandomVectorFromMinMax(this.MinTargetOffset, this.MaxTargetOffset);
            sFVector3.add(this.getTargetPosition());
            sFSpecialEffectParticleAtom.setActive(true);
            sFSpecialEffectParticleAtom.setEndColor(sFColorRGBA);
            sFSpecialEffectParticleAtom.setEndRotation(this.EndRotation);
            sFSpecialEffectParticleAtom.setEndScale(f);
            sFSpecialEffectParticleAtom.setGravityInfluence(0.0f);
            sFSpecialEffectParticleAtom.setNumParticles(1);
            sFSpecialEffectParticleAtom.setNumTextures(this.NumTextures);
            sFSpecialEffectParticleAtom.setParticleAcceleration(0.0f);
            sFSpecialEffectParticleAtom.setParticleLifeTime(this.ParticleLifeTime);
            sFSpecialEffectParticleAtom.setAnimationFrequency(this.AnimationFrequency);
            sFSpecialEffectParticleAtom.setParticleOffsetScale(0.0f);
            sFSpecialEffectParticleAtom.setParticlePosition(sFVector3);
            sFSpecialEffectParticleAtom.setParticleStartDirection(new SFVector3());
            sFSpecialEffectParticleAtom.setParticleStartSpeed(0.0f);
            sFSpecialEffectParticleAtom.setPullAcceleration(0.0f);
            sFSpecialEffectParticleAtom.setPullPoint(new SFVector3());
            sFSpecialEffectParticleAtom.setRotationTurbulencePercent(0.0f);
            sFSpecialEffectParticleAtom.setScaleTurbulencePercent(0.0f);
            sFSpecialEffectParticleAtom.setColorTurbulencePercent(0.0f);
            sFSpecialEffectParticleAtom.setStartColor(sFColorRGBA);
            sFSpecialEffectParticleAtom.setStartRotation(this.StartRotation);
            sFSpecialEffectParticleAtom.setStartScale(f);
            sFSpecialEffectParticleAtom.setTextureName(this.ParticleTexture);
            sFSpecialEffectParticleAtom.setWindInfluence(0.0f);
            sFSpecialEffectParticleAtom.setUseHDRParticles(this.UseHDRLParticles);
            sFSpecialEffectParticleAtom.setMotionBlurMultiplier(this.MotionBlurModifier);
            this.sendAtomOverideToChildren(sFSpecialEffectParticleAtom);
            this.MessageDelegator.aaa(sFSpecialEffectParticleAtom);
            dpt dpt2 = new dpt();
            dpt2.setGUID(this.getNewEffectGuid());
            dpt2.ahm(sFSpecialEffectParticleAtom.getGUID());
            dpt2.abv(this.getRandomFloatValue(this.MinStartVelocity, this.MaxStartVelocity));
            dpt2.anx(this.getRandomFloatValue(this.MinMaxTravel, this.MaxMaxTravel));
            dpt2.aik(f * 0.25f);
            dpt2.setMaxVelocity(this.MaxVelocity);
            dpt2.asi(false);
            dpt2.setStartPosition(new SFVector3(sFSpecialEffectParticleAtom.getParticlePosition()));
            dpt2.anw((float)this.getStartTime().TotalTime);
            dpt2.anz(this.getRandomFloatValue(this.MinMass, this.MaxMass));
            dpt2.setUseCollision(this.UseCollision);
            SFVector3 sFVector32 = SFVector3.getRandomVectorFromMinMax(this.MinStartingAngle, this.MaxStartingAngle);
            SFVector3 sFVector33 = nir.aaa(new nir(sFVector32), new SFVector3(0.0f, 1.0f, 0.0f));
            dpt2.setStartDirection(sFVector33);
            this.MessageDelegator.aaa(dpt2);
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = null;
            if (this.UseSphereLights) {
                sFSpecialEffectSphericalLightAtom = this.createLight(sFSpecialEffectParticleAtom.getGUID(), new SFVector3(sFSpecialEffectParticleAtom.getParticlePosition()), f * this.LightRadiusMultiplier);
            }
            nlc nlc2 = new nlc(sFSpecialEffectParticleAtom, dpt2, sFSpecialEffectSphericalLightAtom);
            this.ParticleShooterList.add(nlc2);
            if (this.RelationEffectType <= 0) continue;
            this.startGenericRelationEffect(this.RelationEffectType, new SFVector3(sFSpecialEffectParticleAtom.getParticlePosition()), sFSpecialEffectParticleAtom.getGUID());
        }
    }

    private SFSpecialEffectSphericalLightAtom createLight(SFGUID sFGUID, SFVector3 sFVector3, float f) {
        SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)AtomFactory.createSpecialEffectAtom(21);
        sFSpecialEffectSphericalLightAtom.setGUID(this.getNewEffectGuid());
        sFSpecialEffectSphericalLightAtom.setActive(true);
        sFSpecialEffectSphericalLightAtom.setDefaultValues();
        sFSpecialEffectSphericalLightAtom.setInnerColor(SFColorRGBA.BRIGHT_WHITE);
        sFSpecialEffectSphericalLightAtom.setInnerIntensity(0.0f);
        sFSpecialEffectSphericalLightAtom.setInnerOn(false);
        sFSpecialEffectSphericalLightAtom.setInnerRadius(0.0f);
        sFSpecialEffectSphericalLightAtom.setOn(true);
        sFSpecialEffectSphericalLightAtom.setOuterColorNumber(this.LightNumber);
        sFSpecialEffectSphericalLightAtom.setOuterOn(true);
        sFSpecialEffectSphericalLightAtom.setOuterRadius(f);
        sFSpecialEffectSphericalLightAtom.setPosition(sFVector3);
        sFSpecialEffectSphericalLightAtom.setTextureName("");
        this.MessageDelegator.aaa(sFSpecialEffectSphericalLightAtom);
        this.setupPositionalRelation(sFGUID, sFSpecialEffectSphericalLightAtom.getGUID(), 2);
        return sFSpecialEffectSphericalLightAtom;
    }

    private void checkShooters() {
        Iterator iterator = this.ParticleShooterList.iterator();
        while (iterator.hasNext()) {
            nlc nlc2 = (nlc)iterator.next();
            assert (nlc2 != null);
            dpt dpt2 = (dpt)nlc2.bszw;
            if (!dpt2.jgm()) continue;
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)nlc2.bszv;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)nlc2.bszx;
            iterator.remove();
            if (this.ImpactEffectType > 0) {
                this.startGenericMainEffect(this.ImpactEffectType, dpt2.jgx());
            }
            if (this.DoSplatterOnImpact) {
                SpecialEffectSplatterManager.afk(dpt2.jgx());
            }
            sFSpecialEffectParticleAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectParticleAtom);
            this.MessageDelegator.aoi(dpt2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
    }

    private void removeAll() {
        for (nlc nlc2 : this.ParticleShooterList) {
            assert (nlc2 != null);
            dpt dpt2 = (dpt)nlc2.bszw;
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)nlc2.bszv;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)nlc2.bszx;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectParticleAtom);
            this.MessageDelegator.aoi(dpt2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
        this.ParticleShooterList.clear();
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f) {
        this.AnimationFrequency = f;
    }

    public boolean isDoSplatterOnImpact() {
        return this.DoSplatterOnImpact;
    }

    public void setDoSplatterOnImpact(boolean bl) {
        this.DoSplatterOnImpact = bl;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f) {
        this.EndRotation = f;
    }

    public String getImpactEffectName() {
        return this.ImpactEffectName;
    }

    public void setImpactEffectName(String string) {
        this.ImpactEffectName = string;
    }

    public int getLightNumber() {
        return this.LightNumber;
    }

    public void setLightNumber(int n) {
        this.LightNumber = n;
    }

    public float getLightRadiusMultiplier() {
        return this.LightRadiusMultiplier;
    }

    public void setLightRadiusMultiplier(float f) {
        this.LightRadiusMultiplier = f;
    }

    public SFColorRGBA getMaxColor() {
        return this.MaxColor;
    }

    public void setMaxColor(SFColorRGBA sFColorRGBA) {
        this.MaxColor = sFColorRGBA;
    }

    public float getMaxDebrisScale() {
        return this.MaxDebrisScale;
    }

    public void setMaxDebrisScale(float f) {
        this.MaxDebrisScale = f;
    }

    public float getMaxMass() {
        return this.MaxMass;
    }

    public void setMaxMass(float f) {
        this.MaxMass = f;
    }

    public float getMaxMaxTravel() {
        return this.MaxMaxTravel;
    }

    public void setMaxMaxTravel(float f) {
        this.MaxMaxTravel = f;
    }

    public int getMaxNumberOfDebris() {
        return this.MaxNumberOfDebris;
    }

    public void setMaxNumberOfDebris(int n) {
        this.MaxNumberOfDebris = n;
    }

    public SFVector3 getMaxStartingAngle() {
        return this.MaxStartingAngle;
    }

    public void setMaxStartingAngle(SFVector3 sFVector3) {
        this.MaxStartingAngle = sFVector3;
    }

    public float getMaxStartVelocity() {
        return this.MaxStartVelocity;
    }

    public void setMaxStartVelocity(float f) {
        this.MaxStartVelocity = f;
    }

    public SFVector3 getMaxTargetOffset() {
        return this.MaxTargetOffset;
    }

    public void setMaxTargetOffset(SFVector3 sFVector3) {
        this.MaxTargetOffset = sFVector3;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public SFColorRGBA getMinColor() {
        return this.MinColor;
    }

    public void setMinColor(SFColorRGBA sFColorRGBA) {
        this.MinColor = sFColorRGBA;
    }

    public float getMinDebrisScale() {
        return this.MinDebrisScale;
    }

    public void setMinDebrisScale(float f) {
        this.MinDebrisScale = f;
    }

    public float getMinMass() {
        return this.MinMass;
    }

    public void setMinMass(float f) {
        this.MinMass = f;
    }

    public float getMinMaxTravel() {
        return this.MinMaxTravel;
    }

    public void setMinMaxTravel(float f) {
        this.MinMaxTravel = f;
    }

    public int getMinNumberOfDebris() {
        return this.MinNumberOfDebris;
    }

    public void setMinNumberOfDebris(int n) {
        this.MinNumberOfDebris = n;
    }

    public SFVector3 getMinStartingAngle() {
        return this.MinStartingAngle;
    }

    public void setMinStartingAngle(SFVector3 sFVector3) {
        this.MinStartingAngle = sFVector3;
    }

    public float getMinStartVelocity() {
        return this.MinStartVelocity;
    }

    public void setMinStartVelocity(float f) {
        this.MinStartVelocity = f;
    }

    public SFVector3 getMinTargetOffset() {
        return this.MinTargetOffset;
    }

    public void setMinTargetOffset(SFVector3 sFVector3) {
        this.MinTargetOffset = sFVector3;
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

    public LinkedList getParticleShooterList() {
        return this.ParticleShooterList;
    }

    public void setParticleShooterList(LinkedList linkedList) {
        this.ParticleShooterList = linkedList;
    }

    public String getParticleTexture() {
        return this.ParticleTexture;
    }

    public void setParticleTexture(String string) {
        this.ParticleTexture = string;
    }

    public String getRelationEffectName() {
        return this.RelationEffectName;
    }

    public void setRelationEffectName(String string) {
        this.RelationEffectName = string;
    }

    public float getStartRotation() {
        return this.StartRotation;
    }

    public void setStartRotation(float f) {
        this.StartRotation = f;
    }

    public boolean isUseCollision() {
        return this.UseCollision;
    }

    public void setUseCollision(boolean bl) {
        this.UseCollision = bl;
    }

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl) {
        this.UseHDRLParticles = bl;
    }

    public boolean isUseSphereLights() {
        return this.UseSphereLights;
    }

    public void setUseSphereLights(boolean bl) {
        this.UseSphereLights = bl;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f) {
        this.MotionBlurModifier = f;
    }
}

