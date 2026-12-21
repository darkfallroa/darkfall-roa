// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentFlicker;

public class dpd {
    public float StartValue = 0.0f;
    public float EndValue = 0.0f;
    public float yko = 0.0f;
    final /* synthetic */ SFSpecialEffectComponentFlicker ykp;

    public dpd(SFSpecialEffectComponentFlicker sFSpecialEffectComponentFlicker) {
        this.ykp = sFSpecialEffectComponentFlicker;
    }

    public float aae(float f, boolean bl) {
        float f2 = f;
        if (f == this.yko) {
            f2 = this.StartValue;
        }
        float f3 = this.ykp.ScaleRange;
        if (bl) {
            f3 = this.ykp.AlphaRange;
        }
        if ((f2 = (float)((double)f2 + (Math.random() - 0.5) * (double)f3)) < 0.0f) {
            f2 = 0.0f;
        }
        if (bl && f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.yko = f2;
        return f2;
    }
}

