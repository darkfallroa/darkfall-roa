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
    public static SFSpecialEffectComponent createSpecialEffectComponent(short s) {
        SFSpecialEffectComponent sFSpecialEffectComponent = null;
        if (s == 0) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentBezierFloat();
        } else if (s == 1) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentBezierVector();
        } else if (s == 2) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentFlickerFloat();
        } else if (s == 3) {
            sFSpecialEffectComponent = new SFSpecialEffectComponentUVScroll();
        }
        return sFSpecialEffectComponent;
    }
}

