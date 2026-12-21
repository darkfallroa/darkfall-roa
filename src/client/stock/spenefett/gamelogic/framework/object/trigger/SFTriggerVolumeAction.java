// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction$Types;
import spenefett.util.SFVector3;

public class SFTriggerVolumeAction {
    public SFTriggerVolumeAction$Types cqkn;
    public String Name = null;
    public String cqko = null;
    public int ajkl = -1;
    public String ResourceName = null;
    public int kym = 1;
    public float cqkp = 0.0f;
    public float cqkq = 0.0f;
    public SFVector3 cqkr = null;
    public float cqks = 35.0f;
    public float cqkt = 15.0f;
    public float cqku = 0.0f;
    public float cqkv = 0.0f;
    public SFVector3 Offset = new SFVector3(0.0f, -2.0f, 0.0f);
    public float Duration = 3.0f;
    public int cqkw = -1;
    public int cqkx = 0;

    public SFTriggerVolumeAction(SFTriggerVolumeAction$Types sFTriggerVolumeAction$Types) {
        this.cqkn = sFTriggerVolumeAction$Types;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(this.cqkn == null ? "NULL" : this.cqkn.name());
        if (this.Name != null) {
            stringBuilder.append(" Name=").append(this.Name);
        }
        if (this.cqko != null) {
            stringBuilder.append(" ClientName=").append(this.cqko);
        }
        if (this.ajkl >= 0) {
            stringBuilder.append(" QuestID=").append(this.ajkl);
        }
        if (this.ResourceName != null) {
            stringBuilder.append(" ResourceName=").append(this.ResourceName).append(" Count=").append(this.kym);
        }
        if (this.cqkn == SFTriggerVolumeAction$Types.MOVE_OBJECT) {
            stringBuilder.append(" Target=").append(this.cqkr).append(" Offset=").append(this.Offset).append(" Duration=").append(this.Duration);
            if (this.cqkw >= 0) {
                stringBuilder.append(" KeepQuestID=").append(this.cqkw).append(" KeepFromStep=").append(this.cqkx);
            }
        } else if (this.cqkr != null) {
            stringBuilder.append(" Target=").append(this.cqkr).append(" LaunchAngle=").append(this.cqks).append(" WaterCarry=").append(this.cqkt).append(" Clearance=").append(this.cqku).append("/").append(this.cqkv);
        }
        if (this.cqkq > 0.0f) {
            stringBuilder.append(" Delay=").append(this.cqkq);
        }
        return stringBuilder.toString();
    }
}

