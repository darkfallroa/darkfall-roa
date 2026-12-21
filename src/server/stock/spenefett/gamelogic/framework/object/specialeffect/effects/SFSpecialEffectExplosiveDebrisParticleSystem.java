// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Vector;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectExplosiveDebrisParticleSystem
extends SFSpecialEffect {
    private LinkedList ParticleShooterList = kvs.cgD();
    private Vector ParticleAtoms = new Vector();
    private String ParticleTexture = null;
    private int NumTextures = 1;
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
    private float MinStartRotation = 0.0f;
    private float MaxStartRotation = 0.0f;
    private float MinEndRotation = 0.0f;
    private float MaxEndRotation = 0.0f;
    private float DepthModifier = 1.0f;
    private boolean UseHDRLParticles = false;
    private float MotionBlurModifier = 0.0f;
    private boolean UseCollision = true;
    private String ImpactEffectName = null;
    private String RelationEffectName = null;
    private boolean DoSplatterOnImpact = false;
    private boolean UseSphereLights = false;
    private int LightNumber = 7;
    private float LightRadiusMultiplier = 1.0f;
    private SFVector3 MinTargetOffset = null;
    private SFVector3 MaxTargetOffset = null;
    private boolean UseRandomColor = false;
    private int ImpactEffectType = 0;
    private int RelationEffectType = 0;
    private boolean UsePower = false;

    SFSpecialEffectExplosiveDebrisParticleSystem() {
        this.EffectClassType = 47;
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
        this.MinStartRotation = 0.0f;
        this.MaxStartRotation = 0.0f;
        this.MinEndRotation = 0.0f;
        this.MaxEndRotation = 0.0f;
        this.UseHDRLParticles = false;
        this.UseCollision = true;
        this.UsePower = false;
        this.ImpactEffectName = "";
        this.RelationEffectName = "";
        this.DoSplatterOnImpact = false;
        this.UseSphereLights = false;
        this.LightNumber = 7;
        this.LightRadiusMultiplier = 1.0f;
        this.MinTargetOffset = new SFVector3();
        this.MaxTargetOffset = new SFVector3();
        this.DepthModifier = 1.0f;
        this.UseRandomColor = false;
        this.MotionBlurModifier = 0.0f;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectExplosiveDebrisParticleSystem sFSpecialEffectExplosiveDebrisParticleSystem = (SFSpecialEffectExplosiveDebrisParticleSystem)sFSpecialEffect;
        sFSpecialEffectExplosiveDebrisParticleSystem.ParticleTexture = this.ParticleTexture;
        sFSpecialEffectExplosiveDebrisParticleSystem.NumTextures = this.NumTextures;
        sFSpecialEffectExplosiveDebrisParticleSystem.ParticleLifeTime = this.ParticleLifeTime;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinColor = this.MinColor;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxColor = this.MaxColor;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinStartingAngle = this.MinStartingAngle;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxStartingAngle = this.MaxStartingAngle;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinNumberOfDebris = this.MinNumberOfDebris;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxNumberOfDebris = this.MaxNumberOfDebris;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinStartVelocity = this.MinStartVelocity;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxStartVelocity = this.MaxStartVelocity;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinMass = this.MinMass;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxMass = this.MaxMass;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinDebrisScale = this.MinDebrisScale;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxDebrisScale = this.MaxDebrisScale;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinMaxTravel = this.MinMaxTravel;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxMaxTravel = this.MaxMaxTravel;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxVelocity = this.MaxVelocity;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinStartRotation = this.MinStartRotation;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxStartRotation = this.MaxStartRotation;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinEndRotation = this.MinEndRotation;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxEndRotation = this.MaxEndRotation;
        sFSpecialEffectExplosiveDebrisParticleSystem.UseHDRLParticles = this.UseHDRLParticles;
        sFSpecialEffectExplosiveDebrisParticleSystem.UseCollision = this.UseCollision;
        sFSpecialEffectExplosiveDebrisParticleSystem.ImpactEffectName = this.ImpactEffectName;
        sFSpecialEffectExplosiveDebrisParticleSystem.RelationEffectName = this.RelationEffectName;
        sFSpecialEffectExplosiveDebrisParticleSystem.DoSplatterOnImpact = this.DoSplatterOnImpact;
        sFSpecialEffectExplosiveDebrisParticleSystem.UseSphereLights = this.UseSphereLights;
        sFSpecialEffectExplosiveDebrisParticleSystem.LightNumber = this.LightNumber;
        sFSpecialEffectExplosiveDebrisParticleSystem.LightRadiusMultiplier = this.LightRadiusMultiplier;
        sFSpecialEffectExplosiveDebrisParticleSystem.MinTargetOffset = this.MinTargetOffset;
        sFSpecialEffectExplosiveDebrisParticleSystem.MaxTargetOffset = this.MaxTargetOffset;
        sFSpecialEffectExplosiveDebrisParticleSystem.UsePower = this.UsePower;
        sFSpecialEffectExplosiveDebrisParticleSystem.DepthModifier = this.DepthModifier;
        sFSpecialEffectExplosiveDebrisParticleSystem.UseRandomColor = this.UseRandomColor;
        sFSpecialEffectExplosiveDebrisParticleSystem.MotionBlurModifier = this.MotionBlurModifier;
    }

    private void createParticleShooters() {
        int n2 = this.MinNumberOfDebris + (int)((double)(this.MaxNumberOfDebris - this.MinNumberOfDebris) * Math.random());
        if (n2 <= 0) {
            n2 = 1;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = null;
            sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)AtomFactory.createSpecialEffectAtom(25);
            sFSpecialEffectExplosionParticleAtom.setGUID(this.getNewEffectGuid());
            SFColorRGBA sFColorRGBA = SFColorRGBA.randomColorFromMinMax(this.MinColor, this.MaxColor);
            float f2 = this.getRandomFloatValue(this.MinDebrisScale, this.MaxDebrisScale);
            SFVector3 sFVector3 = SFVector3.getRandomVectorFromMinMax(this.MinTargetOffset, this.MaxTargetOffset);
            sFVector3.add(this.getTargetPosition());
            float f3 = this.getRandomFloatValue(this.MinEndRotation, this.MaxEndRotation);
            float f4 = this.getRandomFloatValue(this.MinStartRotation, this.MaxStartRotation);
            sFSpecialEffectExplosionParticleAtom.setActive(true);
            if (this.UseRandomColor) {
                sFSpecialEffectExplosionParticleAtom.setEndColor(sFColorRGBA);
            } else {
                sFSpecialEffectExplosionParticleAtom.setEndColor(this.MinColor);
            }
            sFSpecialEffectExplosionParticleAtom.setEndRotation(f3);
            sFSpecialEffectExplosionParticleAtom.setEndScale(f2);
            sFSpecialEffectExplosionParticleAtom.setNumTextures(this.NumTextures);
            sFSpecialEffectExplosionParticleAtom.setParticleLifeTime(this.ParticleLifeTime);
            sFSpecialEffectExplosionParticleAtom.setParticlePosition(sFVector3);
            if (this.UseRandomColor) {
                sFSpecialEffectExplosionParticleAtom.setStartColor(sFColorRGBA);
            } else {
                sFSpecialEffectExplosionParticleAtom.setStartColor(this.MaxColor);
            }
            sFSpecialEffectExplosionParticleAtom.setStartRotation(f4);
            sFSpecialEffectExplosionParticleAtom.setStartScale(f2);
            sFSpecialEffectExplosionParticleAtom.setTextureName(this.ParticleTexture);
            sFSpecialEffectExplosionParticleAtom.setUseHDRParticles(this.UseHDRLParticles);
            sFSpecialEffectExplosionParticleAtom.setDepthModifier(this.DepthModifier);
            sFSpecialEffectExplosionParticleAtom.setExplosionStartTime((float)this.getStartTime().TotalTime);
            sFSpecialEffectExplosionParticleAtom.setMotionBlurMultiplier(this.MotionBlurModifier);
            this.MessageDelegator.a(sFSpecialEffectExplosionParticleAtom);
            this.ParticleAtoms.add(sFSpecialEffectExplosionParticleAtom);
            hgr hgr2 = new hgr();
            hgr2.setGUID(this.getNewEffectGuid());
            hgr2.c(sFSpecialEffectExplosionParticleAtom.getGUID());
            hgr2.t(this.getRandomFloatValue(this.MinStartVelocity, this.MaxStartVelocity));
            hgr2.gH(this.getRandomFloatValue(this.MinMaxTravel, this.MaxMaxTravel));
            hgr2.q(f2 * 0.25f);
            hgr2.setMaxVelocity(this.MaxVelocity);
            hgr2.kF(false);
            hgr2.setStartPosition(sFSpecialEffectExplosionParticleAtom.getParticlePosition());
            hgr2.r((float)this.getStartTime().TotalTime);
            hgr2.gJ(this.getRandomFloatValue(this.MinMass, this.MaxMass));
            hgr2.setUseCollision(this.UseCollision);
            SFVector3 sFVector32 = SFVector3.getRandomVectorFromMinMax(this.MinStartingAngle, this.MaxStartingAngle);
            SFVector3 sFVector33 = jei.a(new jei(sFVector32), new SFVector3(0.0f, 1.0f, 0.0f));
            hgr2.setStartDirection(sFVector33);
            this.MessageDelegator.a(hgr2);
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = null;
            if (this.UseSphereLights) {
                sFSpecialEffectSphericalLightAtom = this.createLight(sFSpecialEffectExplosionParticleAtom.getGUID(), sFSpecialEffectExplosionParticleAtom.getParticlePosition(), f2 * this.LightRadiusMultiplier);
            }
            hir hir2 = new hir(sFSpecialEffectExplosionParticleAtom, hgr2, sFSpecialEffectSphericalLightAtom);
            this.ParticleShooterList.add(hir2);
            if (this.RelationEffectType <= 0) continue;
            this.startGenericRelationEffect(this.RelationEffectType, sFSpecialEffectExplosionParticleAtom.getParticlePosition(), sFSpecialEffectExplosionParticleAtom.getGUID());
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
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)hir2.fGI;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)hir2.fGK;
            iterator.remove();
            if (this.ImpactEffectType > 0) {
                this.startGenericMainEffect(this.ImpactEffectType, hgr2.bpK());
            }
            if (this.DoSplatterOnImpact) {
                SpecialEffectSplatterManager.cN(hgr2.bpK());
            }
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectExplosionParticleAtom);
            this.MessageDelegator.bv(hgr2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
    }

    private void removeAll() {
        for (hir hir2 : this.ParticleShooterList) {
            assert (hir2 != null);
            hgr hgr2 = (hgr)hir2.fGJ;
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)hir2.fGI;
            SFSpecialEffectSphericalLightAtom sFSpecialEffectSphericalLightAtom = (SFSpecialEffectSphericalLightAtom)hir2.fGK;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectExplosionParticleAtom);
            this.MessageDelegator.bv(hgr2.getGUID());
            if (sFSpecialEffectSphericalLightAtom == null) continue;
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectSphericalLightAtom);
        }
        this.ParticleShooterList.clear();
    }

    public boolean isDoSplatterOnImpact() {
        return this.DoSplatterOnImpact;
    }

    public void setDoSplatterOnImpact(boolean bl2) {
        this.DoSplatterOnImpact = bl2;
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

    public float getMaxEndRotation() {
        return this.MaxEndRotation;
    }

    public void setMaxEndRotation(float f2) {
        this.MaxEndRotation = f2;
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

    public float getMaxStartRotation() {
        return this.MaxStartRotation;
    }

    public void setMaxStartRotation(float f2) {
        this.MaxStartRotation = f2;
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

    public float getMinEndRotation() {
        return this.MinEndRotation;
    }

    public void setMinEndRotation(float f2) {
        this.MinEndRotation = f2;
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

    public float getMinStartRotation() {
        return this.MinStartRotation;
    }

    public void setMinStartRotation(float f2) {
        this.MinStartRotation = f2;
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

    public boolean isUsePower() {
        return this.UsePower;
    }

    public void setUsePower(boolean bl2) {
        this.UsePower = bl2;
    }

    public boolean isUseSphereLights() {
        return this.UseSphereLights;
    }

    public void setUseSphereLights(boolean bl2) {
        this.UseSphereLights = bl2;
    }

    public float getDepthModifier() {
        return this.DepthModifier;
    }

    public void setDepthModifier(float f2) {
        this.DepthModifier = f2;
    }

    public boolean isUseRandomColor() {
        return this.UseRandomColor;
    }

    public void setUseRandomColor(boolean bl2) {
        this.UseRandomColor = bl2;
    }

    public float getMotionBlurModifier() {
        return this.MotionBlurModifier;
    }

    public void setMotionBlurModifier(float f2) {
        this.MotionBlurModifier = f2;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        if (this.ParticleAtoms == null) {
            return null;
        }
        return (SFSpecialEffectAtom)this.ParticleAtoms.get(n2);
    }

    @Override
    public int getAtomCount() {
        if (this.ParticleAtoms == null) {
            return 0;
        }
        return this.ParticleAtoms.size();
    }
}

