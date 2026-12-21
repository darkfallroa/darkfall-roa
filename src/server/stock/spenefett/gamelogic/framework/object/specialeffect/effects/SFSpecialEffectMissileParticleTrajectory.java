// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMissileParticle;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectMissileParticleTrajectory
extends SFSpecialEffectMissileParticle {
    private SFVector3 EndPosition = null;
    private String NextEffectName = "";
    private String RandomEffectName = "";
    private float RandomEffectChance = 0.5f;
    private float Velocity = 15.0f;
    private float RandomConeRadius1 = 1.0f;
    private float RandomConeRadius2 = 1.0f;
    private String MoreEffects1 = "";
    private String MoreEffects2 = "";
    private String MoreEffects3 = "";
    private String MoreEffects4 = "";
    private String MoreEffects5 = "";
    private String MoreEffects6 = "";
    private String MoreEffects7 = "";

    public SFSpecialEffectMissileParticleTrajectory() {
        this.EffectClassType = 91;
    }

    @Override
    public void initializeSpecialEffect() {
        if (this.RandomConeRadius1 != 0.0f && this.RandomConeRadius2 != 0.0f) {
            jei jei2 = this.getSourceRotation();
            if (jei2 == null) {
                jei2 = new jei(0.0f, 0.0f, 0.0f, 1.0f);
                jei2.v(-1.57f, 0.0f, 0.0f);
                this.setSourceRotation(jei2);
            }
            SFVector3 sFVector3 = jei2.bPb();
            float f2 = ((float)Math.random() - 0.5f) * this.RandomConeRadius1;
            float f3 = ((float)Math.random() - 0.5f) * this.RandomConeRadius2;
            sFVector3.x += f2;
            sFVector3.y += f3;
            jei jei3 = new jei();
            jei3.cw(sFVector3);
            this.setSourceRotation(jei3);
        }
        super.initializeSpecialEffect();
        this.createVelocityAutoTimer(this.Particle.getGUID());
    }

    private void createVelocityAutoTimer(SFGUID sFGUID) {
        jdj jdj2 = (jdj)this.MessageDelegator.ef(2308);
        jdj2.eX = false;
        jdj2.V = false;
        jdj2.kre = true;
        jdj2.jse = false;
        jdj2.eT = (float)this.MessageDelegator.yx().TotalTime;
        jdj2.eY = true;
        jdj2.fb = new SFGUID[0];
        jdj2.fe = 0;
        jdj2.eS = 100.0f;
        jdj2.eR = 1000.0f;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        sFVector3.normalize();
        jdj2.StartDirection = sFVector3;
        jdj2.Position = this.TargetPosition;
        jdj2.Rotation = this.getSourceRotation();
        jdj2.jwz = this.Velocity;
        jdj2.dt = sFGUID;
        jdj2.bT = sFGUID;
        jdj2.eQ = sFGUID;
        jdj2.ada = sFGUID;
        this.MessageDelegator.a(jdj2);
        SFVector3 sFVector32 = jdj2.StartDirection.createCopy();
        sFVector32 = jdj2.Rotation.cx(sFVector32);
        sFVector32.multiply(jdj2.jwz * (float)this.getDuration());
        this.EndPosition = this.TargetPosition.createCopy();
        this.EndPosition.add(sFVector32);
    }

    @Override
    public void cleanUpSpecialEffect() {
        if (this.EndPosition != null) {
            if (this.NextEffectName.trim() != "") {
                this.startGenericMainEffect(this.NextEffectName, this.EndPosition);
            }
            if (this.MoreEffects1.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects1, this.EndPosition);
            }
            if (this.MoreEffects2.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects2, this.EndPosition);
            }
            if (this.MoreEffects3.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects3, this.EndPosition);
            }
            if (this.MoreEffects4.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects4, this.EndPosition);
            }
            if (this.MoreEffects5.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects5, this.EndPosition);
            }
            if (this.MoreEffects6.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects6, this.EndPosition);
            }
            if (this.MoreEffects7.trim() != "") {
                this.startGenericMainEffect(this.MoreEffects7, this.EndPosition);
            }
        }
        if (Math.random() > (double)(1.0f - this.RandomEffectChance) && this.EndPosition != null && this.RandomEffectName.trim() != "") {
            this.startGenericMainEffect(this.RandomEffectName, this.EndPosition);
        }
        gxa gxa2 = (gxa)this.MessageDelegator.ef(2310);
        gxa2.ada = this.Particle.getGUID();
        gxa2.dt = this.Particle.getGUID();
        this.MessageDelegator.a(gxa2);
        super.cleanUpSpecialEffect();
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.NextEffectName = "";
        this.Velocity = 15.0f;
        this.RandomConeRadius1 = 1.0f;
        this.RandomConeRadius2 = 1.0f;
        this.RandomEffectName = "";
        this.RandomEffectChance = 0.5f;
        this.MoreEffects1 = "";
        this.MoreEffects2 = "";
        this.MoreEffects3 = "";
        this.MoreEffects4 = "";
        this.MoreEffects5 = "";
        this.MoreEffects6 = "";
        this.MoreEffects7 = "";
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMissileParticleTrajectory sFSpecialEffectMissileParticleTrajectory = (SFSpecialEffectMissileParticleTrajectory)sFSpecialEffect;
        sFSpecialEffectMissileParticleTrajectory.setNextEffectName(this.getNextEffectName());
        sFSpecialEffectMissileParticleTrajectory.setRandomConeRadius1(this.getRandomConeRadius1());
        sFSpecialEffectMissileParticleTrajectory.setRandomConeRadius2(this.getRandomConeRadius2());
        sFSpecialEffectMissileParticleTrajectory.setVelocity(this.getVelocity());
        sFSpecialEffectMissileParticleTrajectory.setRandomEffectName(this.getRandomEffectName());
        sFSpecialEffectMissileParticleTrajectory.setRandomEffectChance(this.getRandomEffectChance());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects1(this.getMoreEffects1());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects2(this.getMoreEffects2());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects3(this.getMoreEffects3());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects4(this.getMoreEffects4());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects5(this.getMoreEffects5());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects6(this.getMoreEffects6());
        sFSpecialEffectMissileParticleTrajectory.setMoreEffects7(this.getMoreEffects7());
    }

    public float getRandomConeRadius1() {
        return this.RandomConeRadius1;
    }

    public void setRandomConeRadius1(float f2) {
        this.RandomConeRadius1 = f2;
    }

    public float getRandomConeRadius2() {
        return this.RandomConeRadius2;
    }

    public void setRandomConeRadius2(float f2) {
        this.RandomConeRadius2 = f2;
    }

    public float getVelocity() {
        return this.Velocity;
    }

    public void setVelocity(float f2) {
        this.Velocity = f2;
    }

    public String getNextEffectName() {
        return this.NextEffectName;
    }

    public void setNextEffectName(String string) {
        this.NextEffectName = string;
    }

    public void setRandomEffectName(String string) {
        this.RandomEffectName = string;
    }

    public String getRandomEffectName() {
        return this.RandomEffectName;
    }

    public void setRandomEffectChance(float f2) {
        this.RandomEffectChance = f2;
    }

    public float getRandomEffectChance() {
        return this.RandomEffectChance;
    }

    public void setMoreEffects1(String string) {
        this.MoreEffects1 = string;
    }

    public String getMoreEffects1() {
        return this.MoreEffects1;
    }

    public void setMoreEffects2(String string) {
        this.MoreEffects2 = string;
    }

    public String getMoreEffects2() {
        return this.MoreEffects2;
    }

    public void setMoreEffects3(String string) {
        this.MoreEffects3 = string;
    }

    public String getMoreEffects3() {
        return this.MoreEffects3;
    }

    public void setMoreEffects4(String string) {
        this.MoreEffects4 = string;
    }

    public String getMoreEffects4() {
        return this.MoreEffects4;
    }

    public void setMoreEffects5(String string) {
        this.MoreEffects5 = string;
    }

    public String getMoreEffects5() {
        return this.MoreEffects5;
    }

    public void setMoreEffects6(String string) {
        this.MoreEffects6 = string;
    }

    public String getMoreEffects6() {
        return this.MoreEffects6;
    }

    public void setMoreEffects7(String string) {
        this.MoreEffects7 = string;
    }

    public String getMoreEffects7() {
        return this.MoreEffects7;
    }
}

