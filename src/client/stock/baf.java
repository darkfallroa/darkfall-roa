// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;

public class baf {
    private final SFEffectModifierInfo hki;
    private final float hkj;

    public baf(SFEffectModifierInfo sFEffectModifierInfo, float f) {
        this.hki = sFEffectModifierInfo;
        this.hkj = f;
    }

    public float cjt() {
        return this.hki.acn(this.hkj);
    }
}

