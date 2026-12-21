// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$6
extends SFComponentBorder$SelectorOfSection {
    static final /* synthetic */ boolean ayza;

    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.NE;
    }

    @Override
    public SFRectangle calculateRectangle(kkv kkv2, int n, int n2) {
        if (!ayza && !nfe.dwt(n2)) {
            throw new AssertionError();
        }
        return new SFRectangle(Math.max(0, n - kkv2.pio()), kkv2.pin(), kkv2.pio(), kkv2.ayya);
    }

    static {
        ayza = !SFComponentBorder.class.desiredAssertionStatus();
    }
}

