// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$16
extends SFComponentBorder$SelectorOfSection {
    static final /* synthetic */ boolean s;

    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.NW;
    }

    @Override
    public SFRectangle calculateRectangle(iri iri2, int n2, int n3) {
        if (!s && !kax.Gm(n2 + n3)) {
            throw new AssertionError();
        }
        return new SFRectangle(0, iri2.bIv(), iri2.bIu(), iri2.jeo);
    }

    static {
        s = !kkb.class.desiredAssertionStatus();
    }
}

