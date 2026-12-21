// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.components;

import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierFloat;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentBezierVector;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentFlickerFloat;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponentUVScroll;

public class SFSpecialEffectComponentFactory {
    public static SFSpecialEffectComponent createSpecialEffectComponent(short s2) {
        SFSpecialEffectComponent sFSpecialEffectComponent = null;
        if (s2 == 0) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentBezierFloat();
        } else if (s2 == 1) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentBezierVector();
        } else if (s2 == 2) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentFlickerFloat();
        } else if (s2 == 3) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentUVScroll();
        }
        return sFSpecialEffectComponent;
    }
}

