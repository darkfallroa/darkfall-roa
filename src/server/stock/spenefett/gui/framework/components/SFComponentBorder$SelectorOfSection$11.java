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
    public SFRectangle calculateRectangle(iri iri2, int n2, int n3) {
        return new SFRectangle(iri2.bIu() + iri2.jeu, Math.max(0, n3 - iri2.bIx()), Math.max(0, n2 - (iri2.bIu() + iri2.jeu) - (iri2.bIw() + iri2.jet)), iri2.bIx());
    }
}

