// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$7
extends SFComponentBorder$SelectorOfSection {
    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.E;
    }

    @Override
    public SFRectangle calculateRectangle(kkv kkv2, int n, int n2) {
        return new SFRectangle(Math.max(0, n - kkv2.pio()), kkv2.pin() + kkv2.ayya, kkv2.pio(), Math.max(0, n2 - (kkv2.pin() + kkv2.ayya) - (kkv2.pip() + kkv2.ayyb)));
    }
}

