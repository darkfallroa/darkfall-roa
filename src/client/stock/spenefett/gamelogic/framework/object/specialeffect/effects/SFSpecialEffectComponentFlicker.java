// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;

public class SFSpecialEffectComponentFlicker
extends SFSpecialEffect {
    private Map AlphaChannelValues = null;
    private Map ScaleChannelValues = null;
    public float ScaleRange = 0.5f;
    public float AlphaRange = 0.5f;

    public SFSpecialEffectComponentFlicker() {
        this.EffectClassType = 94;
    }

    @Override
    public void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.ParentEffect == null) {
            return;
        }
        for (int i = 0; i < this.ParentEffect.getAtomCount(); ++i) {
            float f;
            SFSpecialEffectAtom sFSpecialEffectAtom;
            SFSpecialEffectAtom sFSpecialEffectAtom2 = this.ParentEffect.getAtom(i);
            if (sFSpecialEffectAtom2 == null) continue;
            boolean bl = false;
            dpd dpd2 = null;
            if (this.AlphaRange != 0.0f) {
                if (this.AlphaChannelValues == null) {
                    this.AlphaChannelValues = ner.rzk();
                }
                if ((dpd2 = (dpd)this.AlphaChannelValues.get(sFSpecialEffectAtom2)) == null) {
                    dpd2 = new dpd(this);
                    this.AlphaChannelValues.put(sFSpecialEffectAtom2, dpd2);
                    bl = true;
                }
            }
            boolean bl2 = false;
            dpd dpd3 = null;
            if (this.ScaleRange != 0.0f) {
                if (this.ScaleChannelValues == null) {
                    this.ScaleChannelValues = ner.rzk();
                }
                if ((dpd3 = (dpd)this.ScaleChannelValues.get(sFSpecialEffectAtom2)) == null) {
                    dpd3 = new dpd(this);
                    this.ScaleChannelValues.put(sFSpecialEffectAtom2, dpd3);
                    bl2 = true;
                }
            }
            if (sFSpecialEffectAtom2.getAtomClassType() == 11) {
                sFSpecialEffectAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom2;
                if (dpd3 != null) {
                    float f2 = ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).getScale();
                    if (bl2) {
                        dpd3.StartValue = f2;
                        dpd3.EndValue = f2;
                    }
                    ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).setScale(dpd3.aae(f2, false));
                }
                if (dpd2 == null) continue;
                SFColorRGBA sFColorRGBA = ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).getDiffuseColor();
                if (bl) {
                    dpd2.StartValue = sFColorRGBA.a;
                    dpd2.EndValue = sFColorRGBA.a;
                }
                ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, dpd2.aae(sFColorRGBA.a, true), true));
                continue;
            }
            if (sFSpecialEffectAtom2.getAtomClassType() == 14) {
                sFSpecialEffectAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom2;
                if (dpd3 != null) {
                    float f3 = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getStartScale();
                    if (bl2) {
                        dpd3.StartValue = f3;
                        dpd3.EndValue = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getEndScale();
                    }
                    float f4 = dpd3.aae(f3, false);
                    ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setStartScale(f4);
                    ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setEndScale(f4);
                }
                if (dpd2 == null) continue;
                ncy ncy2 = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getStartColor();
                ncy ncy3 = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getEndColor();
                if (bl) {
                    dpd2.StartValue = ncy2.bood;
                    dpd2.EndValue = ncy3.bood;
                }
                f = dpd2.aae(ncy2.bood, true);
                ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setStartColor(ncy2.boob, ncy2.ifl, ncy2.booc, f);
                ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setEndColor(ncy3.boob, ncy3.ifl, ncy3.booc, f);
                continue;
            }
            if (sFSpecialEffectAtom2.getAtomClassType() != 25) continue;
            sFSpecialEffectAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom2;
            if (dpd3 != null) {
                float f5 = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getStartScale();
                if (bl2) {
                    dpd3.StartValue = f5;
                    dpd3.EndValue = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getEndScale();
                }
                float f6 = dpd3.aae(f5, false);
                ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setStartScale(f6);
                ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setEndScale(f6);
            }
            if (dpd2 == null) continue;
            SFColorRGBA sFColorRGBA = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getStartColor();
            SFColorRGBA sFColorRGBA2 = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getEndColor();
            if (bl) {
                dpd2.StartValue = sFColorRGBA.a;
                dpd2.EndValue = sFColorRGBA2.a;
            }
            f = dpd2.aae(sFColorRGBA.a, true);
            ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f, true));
            ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setEndColor(new SFColorRGBA(sFColorRGBA2.r, sFColorRGBA2.g, sFColorRGBA2.b, f, true));
        }
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.setInheritDuration(true);
        this.AlphaRange = 0.5f;
        this.ScaleRange = 0.5f;
    }

    @Override
    public void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker = (SFSpecialEffectComponentFlicker)sFSpecialEffect;
        sFSpecialEffectComponentFlicker.AlphaRange = this.AlphaRange;
        sFSpecialEffectComponentFlicker.ScaleRange = this.ScaleRange;
    }

    public void setScaleRange(float f) {
        this.ScaleRange = f;
    }

    public float getScaleRange() {
        return this.ScaleRange;
    }

    public void setAlphaRange(float f) {
        this.AlphaRange = f;
    }

    public float getAlphaRange() {
        return this.AlphaRange;
    }
}

