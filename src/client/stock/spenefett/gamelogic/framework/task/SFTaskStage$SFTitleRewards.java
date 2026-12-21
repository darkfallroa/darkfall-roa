// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskStage;

@XStreamAlias(value="TitleReward")
public class SFTaskStage$SFTitleRewards {
    public String TitleName;

    public SFTaskStage$SFTitleRewards(SFTaskStage sFTaskStage) {
    }

    public SFTaskStage$SFTitleRewards(SFTaskStage sFTaskStage, int n, String string) {
        this.TitleName = string;
    }
}

