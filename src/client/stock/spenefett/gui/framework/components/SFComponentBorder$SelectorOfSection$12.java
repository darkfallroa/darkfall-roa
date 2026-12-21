// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$12
extends SFComponentBorder$SelectorOfSection {
    static final /* synthetic */ boolean ayyr;

    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.SW;
    }

    @Override
    public SFRectangle calculateRectangle(kkv kkv2, int n, int n2) {
        if (!ayyr && !nfe.dwt(n)) {
            throw new AssertionError();
        }
        return new SFRectangle(kkv2.pim(), Math.max(0, n2 - kkv2.pip()), kkv2.ayyd, kkv2.pip());
    }

    static {
        ayyr = !SFComponentBorder.class.desiredAssertionStatus();
    }
}

