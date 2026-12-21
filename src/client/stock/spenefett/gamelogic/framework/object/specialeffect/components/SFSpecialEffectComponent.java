// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFSpecialEffectComponent {
    protected short ComponentType = 0;
    private float Duration = -2.0f;
    private float StartTime = 0.0f;
    private float RepeatTime = -2.0f;
    protected static SFSpecialEffectAtom Atom = null;
    protected static dpp Relation = null;
    protected static SFVector3 WorldPosition = null;
    protected static SFGameTime EffectStartTime = null;
    protected static SFGameTime CurrentTime = null;
    protected static double EffectDuration = -2.0;
    protected static float MyTime = 0.0f;

    public short getComponentType() {
        return this.ComponentType;
    }

    public void copyValues(SFSpecialEffectComponent sFSpecialEffectComponent) {
        String string = SFSpecialEffectConstants.aaa(this.ComponentType);
        dyl dyl2 = (dyl)SFGamelogicInfo.scn().get(string);
        if (dyl2 == null) {
            nhv.aav(5, this.getClass().getName(), "copyValues() : component " + string + " can not be copied because it was not found in the reflected class map!");
            return;
        }
        for (dyp dyp2 : dyl2.kel()) {
            Object object = mxp.aaa(dyp2, this);
            mxp.aaa(dyp2, sFSpecialEffectComponent, object);
        }
    }

    public SFSpecialEffectComponent createCopy() {
        SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(this.ComponentType);
        this.copyValues(sFSpecialEffectComponent);
        return sFSpecialEffectComponent;
    }

    protected void updateAtom(float f) {
    }

    public final void setParameters(SFSpecialEffectAtom sFSpecialEffectAtom, dpp dpp2, SFVector3 sFVector3, SFGameTime sFGameTime, SFGameTime sFGameTime2, double d) {
        Atom = sFSpecialEffectAtom;
        Relation = dpp2;
        WorldPosition = sFVector3;
        EffectStartTime = sFGameTime;
        CurrentTime = sFGameTime2;
        EffectDuration = d;
    }

    public final void updateAtom() {
        float f;
        if (EffectStartTime == null) {
            nhv.aav(5, this.getClass().getName(), "updateAtom() : EffectStartTime is null. can not update atom. ");
            return;
        }
        if (CurrentTime == null) {
            nhv.aav(5, this.getClass().getName(), "updateAtom() : CurrentTime is null can not update atom. ");
            return;
        }
        float f2 = (float)(SFSpecialEffectComponent.CurrentTime.TotalTime - SFSpecialEffectComponent.EffectStartTime.TotalTime);
        float f3 = f2 - this.StartTime;
        if (f3 < 0.0f) {
            return;
        }
        MyTime = f3;
        if (this.RepeatTime > 0.0f) {
            int n = (int)(f3 / this.RepeatTime);
            f3 -= this.RepeatTime * (float)n;
        }
        if ((f = this.Duration) == -2.0f) {
            f = (float)EffectDuration - this.StartTime;
        }
        if (f3 > f) {
            return;
        }
        this.updateAtom(f3 / f);
    }

    public void setStartTime(float f) {
        this.StartTime = f;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setDuration(float f) {
        this.Duration = f;
    }

    public float getDuration() {
        return this.Duration;
    }

    protected static void setAtomPosition(SFSpecialEffectAtom sFSpecialEffectAtom, SFVector3 sFVector3) {
        if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            sFSpecialEffectMeshAtom.setPosition(sFVector3);
        } else if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            sFSpecialEffectParticleAtom.setParticlePosition(sFVector3);
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            sFSpecialEffectExplosionParticleAtom.setParticlePosition(sFVector3);
        }
    }

    protected static float getAtomValueFloat(SFSpecialEffectAtom sFSpecialEffectAtom, int n) {
        if (n == SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            return 0.0f;
        }
        float f = 0.0f;
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticelOffsetScale.ordinal()) {
                f = sFSpecialEffectParticleAtom.getParticleOffsetScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                f = sFSpecialEffectParticleAtom.getParticleLifeTime();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleAcceleration.ordinal()) {
                f = sFSpecialEffectParticleAtom.getParticleAcceleration();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartSpeed.ordinal()) {
                f = sFSpecialEffectParticleAtom.getParticleStartSpeed();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticlePullAcceleration.ordinal()) {
                f = sFSpecialEffectParticleAtom.getPullAcceleration();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleGravityInfluence.ordinal()) {
                f = sFSpecialEffectParticleAtom.getGravityInfluence();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleWindInfluence.ordinal()) {
                f = sFSpecialEffectParticleAtom.getWindInfluence();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartRotation();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndRotation();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartColor().bood;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndColor().bood;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartColor().boob;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndColor().boob;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartColor().ifl;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndColor().ifl;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                f = sFSpecialEffectParticleAtom.getStartColor().booc;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                f = sFSpecialEffectParticleAtom.getEndColor().booc;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleTurbulencePercent.ordinal()) {
                f = sFSpecialEffectParticleAtom.getScaleTurbulencePercent();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleRotationTurbulencePercent.ordinal()) {
                f = sFSpecialEffectParticleAtom.getRotationTurbulencePercent();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleColorTurbulencePercent.ordinal()) {
                f = sFSpecialEffectParticleAtom.getColorTurbulencePercent();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleY.ordinal()) {
                f = sFSpecialEffectParticleAtom.getScaleY();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleNumParticles.ordinal()) {
                f = sFSpecialEffectParticleAtom.getNumParticles();
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n + " is invalid for paricle atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshScale.ordinal()) {
                f = sFSpecialEffectMeshAtom.getScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshAlpha.ordinal()) {
                f = sFSpecialEffectMeshAtom.getDiffuseColor().a;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshRed.ordinal()) {
                f = sFSpecialEffectMeshAtom.getDiffuseColor().r;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshGreen.ordinal()) {
                f = sFSpecialEffectMeshAtom.getDiffuseColor().g;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshBlue.ordinal()) {
                f = sFSpecialEffectMeshAtom.getDiffuseColor().b;
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n + " is invalid for mesh atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndScale();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getParticleLifeTime();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartRotation();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndRotation();
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartColor().a;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndColor().a;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartColor().r;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndColor().r;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartColor().g;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndColor().g;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getStartColor().b;
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                f = sFSpecialEffectExplosionParticleAtom.getEndColor().b;
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n + " is invalid for paricle atom");
            }
        }
        return f;
    }

    protected static void setAtomValueFloat(SFSpecialEffectAtom sFSpecialEffectAtom, int n, float f) {
        if (n == SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            return;
        }
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                sFSpecialEffectParticleAtom.setStartScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                sFSpecialEffectParticleAtom.setEndScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticelOffsetScale.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleOffsetScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleLifeTime(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleAcceleration.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleAcceleration(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartSpeed.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleStartSpeed(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticlePullAcceleration.ordinal()) {
                sFSpecialEffectParticleAtom.setPullAcceleration(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleGravityInfluence.ordinal()) {
                sFSpecialEffectParticleAtom.setGravityInfluence(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleWindInfluence.ordinal()) {
                sFSpecialEffectParticleAtom.setWindInfluence(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                sFSpecialEffectParticleAtom.setStartRotation(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                sFSpecialEffectParticleAtom.setEndRotation(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                ncy ncy2 = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(ncy2.boob, ncy2.ifl, ncy2.booc, f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                ncy ncy3 = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(ncy3.boob, ncy3.ifl, ncy3.booc, f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                ncy ncy4 = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(f, ncy4.ifl, ncy4.booc, ncy4.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                ncy ncy5 = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(f, ncy5.ifl, ncy5.booc, ncy5.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                ncy ncy6 = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(ncy6.boob, f, ncy6.booc, ncy6.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                ncy ncy7 = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(ncy7.boob, f, ncy7.booc, ncy7.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                ncy ncy8 = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(ncy8.boob, ncy8.ifl, f, ncy8.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                ncy ncy9 = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(ncy9.boob, ncy9.ifl, f, ncy9.bood);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setScaleTurbulencePercent(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleRotationTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setRotationTurbulencePercent(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleColorTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setColorTurbulencePercent(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleY.ordinal()) {
                sFSpecialEffectParticleAtom.setScaleY(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleNumParticles.ordinal()) {
                if (f < 0.0f) {
                    f = 0.0f;
                }
                sFSpecialEffectParticleAtom.setNumParticles((int)f);
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n + " is invalid for particle atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshScale.ordinal()) {
                sFSpecialEffectMeshAtom.setScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(f, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, f, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.MeshBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f, sFColorRGBA.a, true));
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n + " is invalid for mesh atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setStartScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setEndScale(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setParticleLifeTime(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setStartRotation(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setEndRotation(f);
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(f, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(f, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, f, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, f, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f, sFColorRGBA.a, true));
            } else if (n == SFSpecialEffectConstants$EAtomParameterFloat.ExplosionDepthModifier.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setDepthModifier(n);
            } else {
                nhv.aav(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n + " is invalid for explosion particle atom");
            }
        }
    }

    public float getRepeatTime() {
        return this.RepeatTime;
    }

    public void setRepeatTime(float f) {
        this.RepeatTime = f;
    }
}

