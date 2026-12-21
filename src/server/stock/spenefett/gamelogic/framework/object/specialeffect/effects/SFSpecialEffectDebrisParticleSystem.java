// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Iterator;
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectDebrisParticleSystem
extends SFSpecialEffect {
    private LinkedList ParticleShooterList = kvs.cgD();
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
            this.ImpactEffectType = lut.Q(this.ImpactEffectName);
            if (this.ImpactEffectType <= 0) {
                // empty if block
            }
        }
        if (this.RelationEffectName != null && this.RelationEffectName != "") {
            this.RelationEffectType = lut.Q(this.RelationEffectName);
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
        int n2 = this.MinNumberOfDebris + (int)((double)(this.MaxNumberOfDebris - this.MinNumberOfDebris) * Math.random());
        if (n2 <= 0) {
            n2 = 1;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = null;
            sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)AtomFactory.createSpecialEffectAtom(14);
            sFSpecialEffectParticleAtom.setGUID(this.getNewEffectGuid());
            SFColorRGBA sFColorRGBA = SFColorRGBA.randomColorFromMinMax(this.MinColor, this.MaxColor);
            float f2 = this.getRandomFloatValue(this.MinDebrisScale, this.MaxDebrisScale);
            SFVector3 sFVector3 = SFVector3.getRandomVectorFromMinMax(this.MinTargetOffset, this.MaxTargetOffset);
            sFVector3.add(this.getTargetPosition());
            sFSpecialEffectParticleAtom.setActive(true);
            sFSpecialEffectParticleAtom.setEndColor(sFColorRGBA);
            sFSpecialEffectParticleAtom.setEndRotation(this.EndRotation);
            sFSpecialEffectParticleAtom.setEndScale(f2);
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
            sFSpecialEffectParticleAtom.setStartScale(f2);
            sFSpecialEffectParticleAtom.setTextureName(this.ParticleTexture);
            sFSpecialEffectParticleAtom.setWindInfluence(0.0f);
            sFSpecialEffectParticleAtom.setUseHDRParticles(this.UseHDRLParticles);
            sFSpecialEffectParticleAtom.setMotionBlurMultiplier(this.MotionBlurModifier);
            this.sendAtomOverideToChildren(sFSpecialEffectParticleAtom);
            this.MessageDelegator.a(sFSpecialEffectParticleAtom);
            hgr hgr2 = new hgr();
            hgr2.setGUID(this.getNewEffectGuid());
            hgr2.c(sFSpecialEffectParticleAtom.getGUID());
            hgr2.t(this.getRandomFloatValue(this.MinStartVelocity, this.MaxStartVelocity));
            hgr2.gH(this.getRandomFloatValue(this.MinMaxTravel, this.MaxMaxTravel));
            hgr2.q(f2 * 0.25f);
            hgr2.setMaxVelocity(this.MaxVelocity);
            hgr2.kF(false);
            hgr2.setStartPosition(sFSpecialEffectParticleAtom.getParticlePosition());
            hgr2.r((float)this.getStartTime().TotalTime);
            hgr2.gJ(this.getRandomFloatValue(this.MinMass, this.MaxMass));
            hgr2.setUseCollision(this.UseCollision);
            SFVector3 sFVector32 = SFVector3.getRandomVectorFromMinMax(this.MinStartingAngle, this.MaxStartingAngle);
            SFVector3 sFVector33 = jei.a(new jei(sFVector32), new SFVector3(0.0f, 1.0f, 0.0f));
            hgr2.setStartDirection(sFVector33);
            this.MessageDelegator.a(hgr2);
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = null;
            if (this.UseSphereLights) {
                sFSpecialEffectSphericalLightAtom = this.createLight(sFSpecialEffectParticleAtom.getGUID(), sFSpecialEffectParticleAtom.getParticlePosition(), f2 * this.LightRadiusMultiplier);
            }
            hir hir2 = new hir(sFSpecialEffectParticleAtom, hgr2, sFSpecialEffectSphericalLightAtom);
            this.ParticleShooterList.add(hir2);
            if (this.RelationEffectType <= 0) continue;
            this.startGenericRelationEffect(this.RelationEffectType, sFSpecialEffectParticleAtom.getParticlePosition(), sFSpecialEffectParticleAtom.getGUID());
        }
    }

    private SFSpecialEffectSphericalLightAtom createLight(SFGUID sFGUID, SFVector3 sFVector3, float f2) {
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
        sFSpecialEffectSphericalLightAtom.setOuterRadius(f2);
        sFSpecialEffectSphericalLightAtom.setPosition(sFVector3);
        sFSpecialEffectSphericalLightAtom.setTextureName("");
        this.MessageDelegator.a(sFSpecialEffectSphericalLightAtom);
        this.setupPositionalRelation(sFGUID, sFSpecialEffectSphericalLightAtom.getGUID(), 2);
        return sFSpecialEffectSphericalLightAtom;
    }

    private void checkShooters() {
        Iterator iterator = this.ParticleShooterList.iterator();
        while (iterator.hasNext()) {
            hir hir2 = (hir)iterator.next();
            assert (hir2 != null);
            hgr hgr2 = (hgr)hir2.fGJ;
            if (!hgr2.bhe()) continue;
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)hir2.fGI;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)hir2.fGK;
            iterator.remove();
            if (this.ImpactEffectType > 0) {
                this.startGenericMainEffect(this.ImpactEffectType, hgr2.bpK());
            }
            if (this.DoSplatterOnImpact) {
                SpecialEffectSplatterManager.cN(hgr2.bpK());
            }
            sFSpecialEffectParticleAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectParticleAtom);
            this.MessageDelegator.bv(hgr2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
    }

    private void removeAll() {
        for (hir hir2 : this.ParticleShooterList) {
            assert (hir2 != null);
            hgr hgr2 = (hgr)hir2.fGJ;
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)hir2.fGI;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)hir2.fGK;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectParticleAtom);
            this.MessageDelegator.bv(hgr2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
        this.ParticleShooterList.clear();
    }

    public float getAnimationFrequency() {
        return this.AnimationFrequency;
    }

    public void setAnimationFrequency(float f2) {
        this.AnimationFrequency = f2;
    }

    public boolean isDoSplatterOnImpact() {
        return this.DoSplatterOnImpact;
    }

    public void setDoSplatterOnImpact(boolean bl2) {
        this.DoSplatterOnImpact = bl2;
    }

    public float getEndRotation() {
        return this.EndRotation;
    }

    public void setEndRotation(float f2) {
        this.EndRotation = f2;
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

    public void setLightNumber(int n2) {
        this.LightNumber = n2;
    }

    public float getLightRadiusMultiplier() {
        return this.LightRadiusMultiplier;
    }

    public void setLightRadiusMultiplier(float f2) {
        this.LightRadiusMultiplier = f2;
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

    public void setMaxDebrisScale(float f2) {
        this.MaxDebrisScale = f2;
    }

    public float getMaxMass() {
        return this.MaxMass;
    }

    public void setMaxMass(float f2) {
        this.MaxMass = f2;
    }

    public float getMaxMaxTravel() {
        return this.MaxMaxTravel;
    }

    public void setMaxMaxTravel(float f2) {
        this.MaxMaxTravel = f2;
    }

    public int getMaxNumberOfDebris() {
        return this.MaxNumberOfDebris;
    }

    public void setMaxNumberOfDebris(int n2) {
        this.MaxNumberOfDebris = n2;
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

    public void setMaxStartVelocity(float f2) {
        this.MaxStartVelocity = f2;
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

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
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

    public void setMinDebrisScale(float f2) {
        this.MinDebrisScale = f2;
    }

    public float getMinMass() {
        return this.MinMass;
    }

    public void setMinMass(float f2) {
        this.MinMass = f2;
    }

    public float getMinMaxTravel() {
        return this.MinMaxTravel;
    }

    public void setMinMaxTravel(float f2) {
        this.MinMaxTravel = f2;
    }

    public int getMinNumberOfDebris() {
        return this.MinNumberOfDebris;
    }

    public void setMinNumberOfDebris(int n2) {
        this.MinNumberOfDebris = n2;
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

    public void setMinStartVelocity(float f2) {
        this.MinStartVelocity = f2;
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

    public void setNumTextures(int n2) {
        this.NumTextures = n2;
    }

    public float getParticleLifeTime() {
        return this.ParticleLifeTime;
    }

    public void setParticleLifeTime(float f2) {
        this.ParticleLifeTime = f2;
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

    public void setStartRotation(float f2) {
        this.StartRotation = f2;
    }

    public boolean isUseCollision() {
        return this.UseCollision;
    }

    public void setUseCollision(boolean bl2) {
        this.UseCollision = bl2;
    }

    public boolean isUseHDRLParticles() {
        return this.UseHDRLParticles;
    }

    public void setUseHDRLParticles(boolean bl2) {
        this.UseHDRLParticles = bl2;
    }

    public boolean isUseSphereLights() {
        return this.UseSphereLights;
    }

    public void setUseSphereLights(boolean bl2) {
        this.UseSphereLights = bl2;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
    }
}

