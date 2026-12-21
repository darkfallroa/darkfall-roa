// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.task.SFTaskStage$SFRareRewards;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.gamelogic.framework.task.SFTaskStage$SFRewards;
import spenefett.gamelogic.framework.task.SFTaskStage$SFTitleRewards;

@XStreamAlias(value="SFTaskStage")
public class SFTaskStage
implements Comparable {
    public int StageNumber = 1;
    public SFTaskStage$SFResourceAndQuantity[] TargetedResources = new SFTaskStage$SFResourceAndQuantity[0];
    public SFTaskStage$SFRewards[] Rewards = new SFTaskStage$SFRewards[0];
    public SFTaskStage$SFTitleRewards[] TitleRewards = new SFTaskStage$SFTitleRewards[0];
    public SFTaskStage$SFRareRewards[] RareRewards = new SFTaskStage$SFRareRewards[0];
    public String Description = "";
    private nlg DescriptionUtterance = null;
    public String ShortDescription = "";
    private nlg ShortDescriptionUtterance = null;

    public nlg getDescriptionUtterance() {
        if (this.DescriptionUtterance == null) {
            this.DescriptionUtterance = new nmc(this.Description);
        }
        return this.DescriptionUtterance;
    }

    public String getUtterDescription() {
        return this.getDescriptionUtterance().fjh();
    }

    public nlg getShortDescriptionUtterance() {
        if (this.ShortDescriptionUtterance == null) {
            this.ShortDescriptionUtterance = new nmc(this.ShortDescription);
        }
        return this.ShortDescriptionUtterance;
    }

    public String getUtterShortDescription() {
        return this.getShortDescriptionUtterance().fjh();
    }

    public int compareTo(Object object) {
        return this.StageNumber - ((SFTaskStage)object).StageNumber;
    }
}

