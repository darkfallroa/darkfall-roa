// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskStage;

@XStreamAlias(value="RareReward")
public class SFTaskStage$SFRareRewards {
    public String ResourceName;
    public int Amount;
    public float Probability;

    public SFTaskStage$SFRareRewards(SFTaskStage sFTaskStage) {
    }

    public SFTaskStage$SFRareRewards(SFTaskStage sFTaskStage, String string, int n, float f) {
        this.ResourceName = string;
        this.Amount = n;
        this.Probability = f;
    }
}

