// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentFlicker;

public class lki {
    public float StartValue = 0.0f;
    public float EndValue = 0.0f;
    public float lmH = 0.0f;
    final /* synthetic */ SFSpecialEffectComponentFlicker lmI;

    private lki(SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker) {
        this.lmI = sFSpecialEffectComponentFlicker;
    }

    public float c(float f2, boolean bl2) {
        float f3 = f2;
        if (f2 == this.lmH) {
            f3 = this.StartValue;
        }
        float f4 = SFSpecialEffectComponentFlicker.a(this.lmI);
        if (bl2) {
            f4 = SFSpecialEffectComponentFlicker.b(this.lmI);
        }
        if ((f3 = (float)((double)f3 + (Math.random() - 0.5) * (double)f4)) < 0.0f) {
            f3 = 0.0f;
        }
        if (bl2 && f3 > 1.0f) {
            f3 = 1.0f;
        }
        this.lmH = f3;
        return f3;
    }

    public /* synthetic */ lki(SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker, buw buw2) {
        this(sFSpecialEffectComponentFlicker);
    }
}

