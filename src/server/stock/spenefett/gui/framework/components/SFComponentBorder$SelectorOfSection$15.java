// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder$DirectionEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFRectangle;

final class SFComponentBorder$SelectorOfSection$15
extends SFComponentBorder$SelectorOfSection {
    static final /* synthetic */ boolean s;

    @Override
    public SFComponentBorder$DirectionEnum getDirection() {
        return SFComponentBorder$DirectionEnum.W;
    }

    @Override
    public SFRectangle calculateRectangle(iri iri2, int n2, int n3) {
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        return new SFRectangle(0, iri2.bIv() + iri2.jeo, iri2.bIu(), Math.max(0, n3 - (iri2.bIv() + iri2.jeo) - (iri2.bIx() + iri2.jev)));
    }

    static {
        s = !kkb.class.desiredAssertionStatus();
    }
}

