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
    private float ScaleRange = 0.5f;
    private float AlphaRange = 0.5f;

    public SFSpecialEffectComponentFlicker() {
        this.EffectClassType = 93;
    }

    @Override
    public void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.ParentEffect == null) {
            return;
        }
        for (int i2 = 0; i2 < this.ParentEffect.getAtomCount(); ++i2) {
            float f2;
            SFSpecialEffectAtom sFSpecialEffectAtom;
            SFSpecialEffectAtom sFSpecialEffectAtom2 = this.ParentEffect.getAtom(i2);
            if (sFSpecialEffectAtom2 == null) continue;
            boolean bl2 = false;
            lki lki2 = null;
            if (this.AlphaRange != 0.0f) {
                if (this.AlphaChannelValues == null) {
                    this.AlphaChannelValues = kvs.cgz();
                }
                if ((lki2 = (lki)this.AlphaChannelValues.get(sFSpecialEffectAtom2)) == null) {
                    lki2 = new lki(this, null);
                    this.AlphaChannelValues.put(sFSpecialEffectAtom2, lki2);
                    bl2 = true;
                }
            }
            boolean bl3 = false;
            lki lki3 = null;
            if (this.ScaleRange != 0.0f) {
                if (this.ScaleChannelValues == null) {
                    this.ScaleChannelValues = kvs.cgz();
                }
                if ((lki3 = (lki)this.ScaleChannelValues.get(sFSpecialEffectAtom2)) == null) {
                    lki3 = new lki(this, null);
                    this.ScaleChannelValues.put(sFSpecialEffectAtom2, lki3);
                    bl3 = true;
                }
            }
            if (sFSpecialEffectAtom2.getAtomClassType() == 11) {
                sFSpecialEffectAtom = (SFSpecialEffectMeshAtom)sFSpecialEffectAtom2;
                if (lki3 != null) {
                    float f3 = ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).getScale();
                    if (bl3) {
                        lki3.StartValue = f3;
                        lki3.EndValue = f3;
                    }
                    ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).setScale(lki3.c(f3, false));
                }
                if (lki2 == null) continue;
                SFColorRGBA sFColorRGBA = ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).getDiffuseColor();
                if (bl2) {
                    lki2.StartValue = sFColorRGBA.a;
                    lki2.EndValue = sFColorRGBA.a;
                }
                ((SFSpecialEffectMeshAtom)sFSpecialEffectAtom).setDiffuseColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, lki2.c(sFColorRGBA.a, true), true));
                continue;
            }
            if (sFSpecialEffectAtom2.getAtomClassType() == 14) {
                sFSpecialEffectAtom = (SFSpecialEffectParticleAtom)sFSpecialEffectAtom2;
                if (lki3 != null) {
                    float f4 = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getStartScale();
                    if (bl3) {
                        lki3.StartValue = f4;
                        lki3.EndValue = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getEndScale();
                    }
                    float f5 = lki3.c(f4, false);
                    ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setStartScale(f5);
                    ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setEndScale(f5);
                }
                if (lki2 == null) continue;
                SFColorRGBA sFColorRGBA = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getStartColor();
                SFColorRGBA sFColorRGBA2 = ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).getEndColor();
                if (bl2) {
                    lki2.StartValue = sFColorRGBA.a;
                    lki2.EndValue = sFColorRGBA2.a;
                }
                f2 = lki2.c(sFColorRGBA.a, true);
                ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
                ((SFSpecialEffectParticleAtom)sFSpecialEffectAtom).setEndColor(new SFColorRGBA(sFColorRGBA2.r, sFColorRGBA2.g, sFColorRGBA2.b, f2, true));
                continue;
            }
            if (sFSpecialEffectAtom2.getAtomClassType() != 25) continue;
            sFSpecialEffectAtom = (SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom2;
            if (lki3 != null) {
                float f6 = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getStartScale();
                if (bl3) {
                    lki3.StartValue = f6;
                    lki3.EndValue = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getEndScale();
                }
                float f7 = lki3.c(f6, false);
                ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setStartScale(f7);
                ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setEndScale(f7);
            }
            if (lki2 == null) continue;
            SFColorRGBA sFColorRGBA = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getStartColor();
            SFColorRGBA sFColorRGBA3 = ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).getEndColor();
            if (bl2) {
                lki2.StartValue = sFColorRGBA.a;
                lki2.EndValue = sFColorRGBA3.a;
            }
            f2 = lki2.c(sFColorRGBA.a, true);
            ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setStartColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f2, true));
            ((SFSpecialEffectExplosionParticleAtom)sFSpecialEffectAtom).setEndColor(new SFColorRGBA(sFColorRGBA3.r, sFColorRGBA3.g, sFColorRGBA3.b, f2, true));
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

    public void setScaleRange(float f2) {
        this.ScaleRange = f2;
    }

    public float getScaleRange() {
        return this.ScaleRange;
    }

    public void setAlphaRange(float f2) {
        this.AlphaRange = f2;
    }

    public float getAlphaRange() {
        return this.AlphaRange;
    }

    public static /* synthetic */ float a(SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker) {
        return sFSpecialEffectComponentFlicker.ScaleRange;
    }

    public static /* synthetic */ float b(SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker) {
        return sFSpecialEffectComponentFlicker.AlphaRange;
    }
}

