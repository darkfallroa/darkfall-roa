// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;

public class SFSpecialEffectComponentFade
extends SFSpecialEffect {
    private float FadeInPercentTime = 0.2f;
    private float FadeOutPercentTime = 0.2f;
    private float TargetStartAlpha = 0.0f;
    private float TargetEndAlpha = 0.0f;
    private boolean First = true;

    public SFSpecialEffectComponentFade() {
        this.EffectClassType = 96;
    }

    @Override
    public void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.ParentEffect == null) {
            return;
        }
        if (this.ParentEffect.StartTime == null) {
            nhv.aav(5, this.getClass().getName(), "doTickSpecialEffect() : parent start time is null. can not update fade ");
            return;
        }
        if (this.CurrentTime == null) {
            nhv.aav(5, this.getClass().getName(), "doTickSpecialEffect() : Current time is null ! can not update fade");
            return;
        }
        float f = (float)(this.CurrentTime.TotalTime - this.ParentEffect.StartTime.TotalTime);
        float f2 = (float)this.ParentEffect.getDuration() * this.FadeInPercentTime;
        float f3 = (float)this.ParentEffect.getDuration() * this.FadeOutPercentTime;
        float f4 = (float)this.ParentEffect.getDuration() - f3;
        float f5 = 1.0f;
        f5 = f <= f2 && f2 != 0.0f ? f / f2 : (f > f4 && f3 != 0.0f ? 1.0f - (f - f4) / f3 : 1.0f);
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        for (int i = 0; i < this.ParentEffect.getAtomCount(); ++i) {
            SFSpecialEffectAtom sFSpecialEffectAtom = this.ParentEffect.getAtom(i);
            if (sFSpecialEffectAtom == null) continue;
            this.calcAtomValues(sFSpecialEffectAtom, f5);
        }
    }

    private void calcAtomValues(SFSpecialEffectAtom sFSpecialEffectAtom, float f) {
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (this.First) {
                this.First = false;
                this.TargetStartAlpha = sFSpecialEffectParticleAtom.getStartColor().bood;
                this.TargetEndAlpha = sFSpecialEffectParticleAtom.getEndColor().bood;
            }
            float f2 = f * this.TargetStartAlpha;
            float f3 = f * this.TargetEndAlpha;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            ncy ncy2 = sFSpecialEffectParticleAtom.getStartColor();
            ncy ncy3 = sFSpecialEffectParticleAtom.getEndColor();
            sFSpecialEffectParticleAtom.setStartColor(ncy2.boob, ncy2.ifl, ncy2.booc, f2);
            sFSpecialEffectParticleAtom.setEndColor(ncy3.boob, ncy3.ifl, ncy3.booc, f3);
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (this.First) {
                this.First = false;
                this.TargetStartAlpha = sFSpecialEffectExplosionParticleAtom.getStartColor().a;
                this.TargetEndAlpha = sFSpecialEffectExplosionParticleAtom.getEndColor().a;
            }
            float f4 = f * this.TargetStartAlpha;
            float f5 = f * this.TargetEndAlpha;
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
            SFColorRGBA sFColorRGBA2 = sFSpecialEffectExplosionParticleAtom.getEndColor();
            sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f4, true));
            sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA2.r, sFColorRGBA2.g, sFColorRGBA2.b, f5, true));
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
            sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f, true));
        }
    }

    @Override
    public void overideParentAtomParameters(SFSpecialEffectAtom sFSpecialEffectAtom) {
        this.calcAtomValues(sFSpecialEffectAtom, 0.0f);
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        this.FadeInPercentTime = 0.2f;
        this.FadeOutPercentTime = 0.2f;
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectComponentFade sFSpecialEffectComponentFade = (SFSpecialEffectComponentFade)sFSpecialEffect;
        sFSpecialEffectComponentFade.setFadeInPercentTime(this.FadeInPercentTime);
        sFSpecialEffectComponentFade.setFadeOutPercentTime(this.FadeOutPercentTime);
    }

    public void setFadeInPercentTime(float f) {
        this.FadeInPercentTime = f;
    }

    public float getFadeInPercentTime() {
        return this.FadeInPercentTime;
    }

    public void setFadeOutPercentTime(float f) {
        this.FadeOutPercentTime = f;
    }

    public float getFadeOutPercentTime() {
        return this.FadeOutPercentTime;
    }
}

