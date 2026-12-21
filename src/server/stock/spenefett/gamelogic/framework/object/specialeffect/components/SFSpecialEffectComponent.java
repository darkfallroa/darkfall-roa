// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$EAtomParameterFloat;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFactory;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSpecialEffectComponent {
    protected short ComponentType = 0;
    private float Duration = -2.0f;
    private float StartTime = 0.0f;
    private float RepeatTime = -2.0f;
    protected static SFSpecialEffectAtom Atom = null;
    protected static kli Relation = null;
    protected static SFVector3 WorldPosition = null;
    protected static SFGameTime EffectStartTime = null;
    protected static SFGameTime CurrentTime = null;
    protected static double EffectDuration = -2.0;
    protected static float MyTime = 0.0f;

    public short getComponentType() {
        return this.ComponentType;
    }

    public void copyValues(SFSpecialEffectComponent sFSpecialEffectComponent) {
        String string = lut.a(this.ComponentType);
        bqk bqk2 = (bqk)hsj.bvZ().get(string);
        if (bqk2 == null) {
            dkh.c(5, this.getClass().getName(), "copyValues() : component " + string + " can not be copied because it was not found in the reflected class map!");
            return;
        }
        for (gor gor2 : bqk2.Vh()) {
            Object object = hcr.a(gor2, this);
            hcr.a(gor2, sFSpecialEffectComponent, object);
        }
    }

    public SFSpecialEffectComponent createCopy() {
        SFSpecialEffectComponent sFSpecialEffectComponent = SFSpecialEffectComponentFactory.createSpecialEffectComponent(this.ComponentType);
        this.copyValues(sFSpecialEffectComponent);
        return sFSpecialEffectComponent;
    }

    protected void updateAtom(float f2) {
    }

    public final void setParameters(SFSpecialEffectAtom sFSpecialEffectAtom, kli kli2, SFVector3 sFVector3, SFGameTime sFGameTime, SFGameTime sFGameTime2, double d2) {
        Atom = sFSpecialEffectAtom;
        Relation = kli2;
        WorldPosition = sFVector3;
        EffectStartTime = sFGameTime;
        CurrentTime = sFGameTime2;
        EffectDuration = d2;
    }

    public final void updateAtom() {
        float f2;
        if (EffectStartTime == null) {
            dkh.c(5, this.getClass().getName(), "updateAtom() : EffectStartTime is null. can not update atom. ");
            return;
        }
        if (CurrentTime == null) {
            dkh.c(5, this.getClass().getName(), "updateAtom() : CurrentTime is null can not update atom. ");
            return;
        }
        float f3 = (float)(SFSpecialEffectComponent.CurrentTime.TotalTime - SFSpecialEffectComponent.EffectStartTime.TotalTime);
        float f4 = f3 - this.StartTime;
        if (f4 < 0.0f) {
            return;
        }
        MyTime = f4;
        if (this.RepeatTime > 0.0f) {
            int n2 = (int)(f4 / this.RepeatTime);
            f4 -= this.RepeatTime * (float)n2;
        }
        if ((f2 = this.Duration) == -2.0f) {
            f2 = (float)EffectDuration - this.StartTime;
        }
        if (f4 > f2) {
            return;
        }
        this.updateAtom(f4 / f2);
    }

    public void setStartTime(float f2) {
        this.StartTime = f2;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setDuration(float f2) {
        this.Duration = f2;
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

    protected static float getAtomValueFloat(SFSpecialEffectAtom sFSpecialEffectAtom, int n2) {
        if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            return 0.0f;
        }
        float f2 = 0.0f;
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticelOffsetScale.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getParticleOffsetScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getParticleLifeTime();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleAcceleration.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getParticleAcceleration();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartSpeed.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getParticleStartSpeed();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticlePullAcceleration.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getPullAcceleration();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleGravityInfluence.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getGravityInfluence();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleWindInfluence.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getWindInfluence();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartRotation();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndRotation();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartColor().a;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndColor().a;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartColor().r;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndColor().r;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartColor().g;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndColor().g;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getStartColor().b;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getEndColor().b;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleTurbulencePercent.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getScaleTurbulencePercent();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleRotationTurbulencePercent.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getRotationTurbulencePercent();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleColorTurbulencePercent.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getColorTurbulencePercent();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleY.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getScaleY();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleNumParticles.ordinal()) {
                f2 = sFSpecialEffectParticleAtom.getNumParticles();
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n2 + " is invalid for paricle atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshScale.ordinal()) {
                f2 = sFSpecialEffectMeshAtom.getScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshAlpha.ordinal()) {
                f2 = sFSpecialEffectMeshAtom.getDiffuseColor().a;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshRed.ordinal()) {
                f2 = sFSpecialEffectMeshAtom.getDiffuseColor().r;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshGreen.ordinal()) {
                f2 = sFSpecialEffectMeshAtom.getDiffuseColor().g;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshBlue.ordinal()) {
                f2 = sFSpecialEffectMeshAtom.getDiffuseColor().b;
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n2 + " is invalid for mesh atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndScale();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getParticleLifeTime();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartRotation();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndRotation();
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartColor().a;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndColor().a;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartColor().r;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndColor().r;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartColor().g;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndColor().g;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getStartColor().b;
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                f2 = sFSpecialEffectExplosionParticleAtom.getEndColor().b;
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "getValueFloat() : float parameter " + n2 + " is invalid for paricle atom");
            }
        }
        return f2;
    }

    protected static void setAtomValueFloat(SFSpecialEffectAtom sFSpecialEffectAtom, int n2, float f2) {
        if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.None.ordinal()) {
            return;
        }
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                sFSpecialEffectParticleAtom.setStartScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                sFSpecialEffectParticleAtom.setEndScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticelOffsetScale.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleOffsetScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleLifeTime(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleAcceleration.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleAcceleration(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartSpeed.ordinal()) {
                sFSpecialEffectParticleAtom.setParticleStartSpeed(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticlePullAcceleration.ordinal()) {
                sFSpecialEffectParticleAtom.setPullAcceleration(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleGravityInfluence.ordinal()) {
                sFSpecialEffectParticleAtom.setGravityInfluence(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleWindInfluence.ordinal()) {
                sFSpecialEffectParticleAtom.setWindInfluence(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                sFSpecialEffectParticleAtom.setStartRotation(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                sFSpecialEffectParticleAtom.setEndRotation(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(new SFColorRGBA(f2, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(new SFColorRGBA(f2, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, f2, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, f2, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getStartColor();
                sFSpecialEffectParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f2, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getEndColor();
                sFSpecialEffectParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f2, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setScaleTurbulencePercent(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleRotationTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setRotationTurbulencePercent(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleColorTurbulencePercent.ordinal()) {
                sFSpecialEffectParticleAtom.setColorTurbulencePercent(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleScaleY.ordinal()) {
                sFSpecialEffectParticleAtom.setScaleY(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleNumParticles.ordinal()) {
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                sFSpecialEffectParticleAtom.setNumParticles((int)f2);
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n2 + " is invalid for particle atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshScale.ordinal()) {
                sFSpecialEffectMeshAtom.setScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(f2, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, f2, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.MeshBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
                sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f2, sFColorRGBA.a, true));
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n2 + " is invalid for mesh atom");
            }
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartScale.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setStartScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndScale.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setEndScale(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleLifeTime.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setParticleLifeTime(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRotation.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setStartRotation(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRotation.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setEndRotation(f2);
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndAlpha.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(f2, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndRed.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(f2, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, f2, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndGreen.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, f2, sFColorRGBA.b, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleStartBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
                sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f2, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ParticleEndBlue.ordinal()) {
                SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getEndColor();
                sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, f2, sFColorRGBA.a, true));
            } else if (n2 == SFSpecialEffectConstants$EAtomParameterFloat.ExplosionDepthModifier.ordinal()) {
                sFSpecialEffectExplosionParticleAtom.setDepthModifier(n2);
            } else {
                dkh.c(5, "SFSpecialEffectComponent", "setValueFloat() : float parameter " + n2 + " is invalid for explosion particle atom");
            }
        }
    }

    public float getRepeatTime() {
        return this.RepeatTime;
    }

    public void setRepeatTime(float f2) {
        this.RepeatTime = f2;
    }
}

