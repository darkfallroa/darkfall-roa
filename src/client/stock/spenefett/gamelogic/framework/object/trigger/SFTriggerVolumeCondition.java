// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeCondition$Types;

public class SFTriggerVolumeCondition {
    public SFTriggerVolumeCondition$Types cqkz;
    public int ajkl = -1;
    public int cqla = -1;
    public String ResourceName = null;
    public int Amount = 1;

    public SFTriggerVolumeCondition(SFTriggerVolumeCondition$Types sFTriggerVolumeCondition$Types) {
        this.cqkz = sFTriggerVolumeCondition$Types;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(this.cqkz == null ? "NULL" : this.cqkz.name());
        if (this.ajkl >= 0) {
            stringBuilder.append(" QuestID=").append(this.ajkl);
        }
        if (this.cqla >= 0) {
            stringBuilder.append(" SubQuestIndex=").append(this.cqla);
        }
        if (this.ResourceName != null) {
            stringBuilder.append(" ResourceName=").append(this.ResourceName).append(" Amount=").append(this.Amount);
        }
        return stringBuilder.toString();
    }
}

