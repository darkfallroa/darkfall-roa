// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.level;

import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage$RemoveTypes;

public class SFLevelRemoveDynamicObjectsMessage
extends fys {
    private SFLevelRemoveDynamicObjectsMessage$RemoveTypes ainr;

    public SFLevelRemoveDynamicObjectsMessage() {
        super(3844);
    }

    public SFLevelRemoveDynamicObjectsMessage$RemoveTypes lfu() {
        return this.ainr;
    }

    public void aaa(SFLevelRemoveDynamicObjectsMessage$RemoveTypes sFLevelRemoveDynamicObjectsMessage$RemoveTypes) {
        this.ainr = sFLevelRemoveDynamicObjectsMessage$RemoveTypes;
    }
}

