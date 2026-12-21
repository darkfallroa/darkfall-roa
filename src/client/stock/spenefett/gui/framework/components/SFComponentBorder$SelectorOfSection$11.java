// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$11
extends SFComponentBorder$SelectorOfSection {
    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.S;
    }

    @Override
    public SFRectangle calculateRectangle(kkv kkv2, int n, int n2) {
        return new SFRectangle(kkv2.pim() + kkv2.ayyd, Math.max(0, n2 - kkv2.pip()), Math.max(0, n - (kkv2.pim() + kkv2.ayyd) - (kkv2.pio() + kkv2.ayyc)), kkv2.pip());
    }
}

