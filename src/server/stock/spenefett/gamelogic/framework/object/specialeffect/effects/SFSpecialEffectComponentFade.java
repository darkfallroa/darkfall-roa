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
        this.EffectClassType = 95;
    }

    @Override
    public void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.ParentEffect == null) {
            return;
        }
        if (this.ParentEffect.StartTime == null) {
            dkh.c(5, this.getClass().getName(), "doTickSpecialEffect() : parent start time is null. can not update fade ");
            return;
        }
        if (this.CurrentTime == null) {
            dkh.c(5, this.getClass().getName(), "doTickSpecialEffect() : Current time is null ! can not update fade");
            return;
        }
        float f2 = (float)(this.CurrentTime.TotalTime - this.ParentEffect.StartTime.TotalTime);
        float f3 = (float)this.ParentEffect.getDuration() * this.FadeInPercentTime;
        float f4 = (float)this.ParentEffect.getDuration() * this.FadeOutPercentTime;
        float f5 = (float)this.ParentEffect.getDuration() - f4;
        float f6 = 1.0f;
        f6 = f2 <= f3 && f3 != 0.0f ? f2 / f3 : (f2 > f5 && f4 != 0.0f ? 1.0f - (f2 - f5) / f4 : 1.0f);
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        for (int i2 = 0; i2 < this.ParentEffect.getAtomCount(); ++i2) {
            SFSpecialEffectAtom sFSpecialEffectAtom = this.ParentEffect.getAtom(i2);
            if (sFSpecialEffectAtom == null) continue;
            this.calcAtomValues(sFSpecialEffectAtom, f6);
        }
    }

    private void calcAtomValues(SFSpecialEffectAtom sFSpecialEffectAtom, float f2) {
        if (sFSpecialEffectAtom.getAtomClassType() == 14) {
            SFSpecialEffectParticleAtom sFSpecialEffectParticleAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom;
            if (this.First) {
                this.First = false;
                this.TargetStartAlpha = sFSpecialEffectParticleAtom.getStartColor().a;
                this.TargetEndAlpha = sFSpecialEffectParticleAtom.getEndColor().a;
            }
            float f3 = f2 * this.TargetStartAlpha;
            float f4 = f2 * this.TargetEndAlpha;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            SFColorRGBA sFColorRGBA = sFSpecialEffectParticleAtom.getStartColor();
            SFColorRGBA sFColorRGBA2 = sFSpecialEffectParticleAtom.getEndColor();
            sFSpecialEffectParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f3, true));
            sFSpecialEffectParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA2.r, sFColorRGBA2.g, sFColorRGBA2.b, f4, true));
        } else if (sFSpecialEffectAtom.getAtomClassType() == 25) {
            SFSpecialEffectExplosionParticleAtom sFSpecialEffectExplosionParticleAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom;
            if (this.First) {
                this.First = false;
                this.TargetStartAlpha = sFSpecialEffectExplosionParticleAtom.getStartColor().a;
                this.TargetEndAlpha = sFSpecialEffectExplosionParticleAtom.getEndColor().a;
            }
            float f5 = f2 * this.TargetStartAlpha;
            float f6 = f2 * this.TargetEndAlpha;
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            if (f6 < 0.0f) {
                f6 = 0.0f;
            }
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            SFColorRGBA sFColorRGBA = sFSpecialEffectExplosionParticleAtom.getStartColor();
            SFColorRGBA sFColorRGBA3 = sFSpecialEffectExplosionParticleAtom.getEndColor();
            sFSpecialEffectExplosionParticleAtom.setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f5, true));
            sFSpecialEffectExplosionParticleAtom.setEndColor(new SFColorRGBA(sFColorRGBA3.r, sFColorRGBA3.g, sFColorRGBA3.b, f6, true));
        } else if (sFSpecialEffectAtom.getAtomClassType() == 11) {
            SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom;
            SFColorRGBA sFColorRGBA = sFSpecialEffectMeshAtom.getDiffuseColor();
            sFSpecialEffectMeshAtom.setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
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

    public void setFadeInPercentTime(float f2) {
        this.FadeInPercentTime = f2;
    }

    public float getFadeInPercentTime() {
        return this.FadeInPercentTime;
    }

    public void setFadeOutPercentTime(float f2) {
        this.FadeOutPercentTime = f2;
    }

    public float getFadeOutPercentTime() {
        return this.FadeOutPercentTime;
    }
}

