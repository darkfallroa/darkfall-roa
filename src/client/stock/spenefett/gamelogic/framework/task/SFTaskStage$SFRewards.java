// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskStage;

@XStreamAlias(value="Reward")
public class SFTaskStage$SFRewards {
    public String ResourceName;
    public int Amount;

    public SFTaskStage$SFRewards(SFTaskStage sFTaskStage) {
    }

    public SFTaskStage$SFRewards(SFTaskStage sFTaskStage, String string, int n) {
        this.ResourceName = string;
        this.Amount = n;
    }
}

