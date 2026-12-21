// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$4
extends SFComponentBorder$SelectorOfSection {
    static final /* synthetic */ boolean s;

    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.NE;
    }

    @Override
    public SFRectangle calculateRectangle(iri iri2, int n2, int n3) {
        if (!s && !kax.Gm(n3)) {
            throw new AssertionError();
        }
        return new SFRectangle(Math.max(0, n2 - (iri2.bIw() + iri2.jeq)), 0, iri2.jeq, iri2.bIv());
    }

    static {
        s = !kkb.class.desiredAssertionStatus();
    }
}

