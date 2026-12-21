// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskStage;
import spenefett.gamelogic.framework.task.SFTaskStage$SFRareRewards;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.gamelogic.framework.task.SFTaskStage$SFRewards;
import spenefett.gamelogic.framework.task.SFTaskStage$SFTitleRewards;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="SFSimpleTask")
public class SFSimpleTaskDefinition
extends SFTaskDefinition {
    public boolean Active = false;
    public boolean NonAliveTargets = false;
    public String SkillName = "";
    public int[] RequiredTasks = new int[0];
    public int CurrentStage = 0;
    public boolean Repeatable = false;
    public SFTaskStage[] Stages = new SFTaskStage[0];
    public int PartyKillSharers = 0;
    private static Random RandomGenerator = new Random();

    public int getTargetResourceType() {
        return SFGamelogicInfo.sby().arm(this.Stages[this.CurrentStage].TargetedResources[0].ResourceName);
    }

    public int getResourceTypeRequiredQuantity(int n, int n2) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return 0;
        }
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : this.Stages[n2].TargetedResources) {
            String string2 = sFTaskStage$SFResourceAndQuantity.ResourceName;
            int n3 = SFGamelogicInfo.sby().arm(string2);
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            return sFTaskStage$SFResourceAndQuantity.Amount;
        }
        return 0;
    }

    public Map getRewards(int n) {
        Map map2 = ner.dwc(this.Stages[n].Rewards.length);
        for (SFTaskStage$SFRewards sFTaskStage$SFRewards : this.Stages[n].Rewards) {
            map2.put(SFGamelogicInfo.sby().arm(sFTaskStage$SFRewards.ResourceName), sFTaskStage$SFRewards.Amount);
        }
        return map2;
    }

    public List getTitleRewards(int n) {
        ArrayList arrayList = ner.rzj();
        if (this.Stages[n].TitleRewards != null) {
            for (SFTaskStage$SFTitleRewards sFTaskStage$SFTitleRewards : this.Stages[n].TitleRewards) {
                arrayList.add(sFTaskStage$SFTitleRewards.TitleName);
            }
        }
        return arrayList;
    }

    public Map getRareRewards(int n) {
        Map map2 = ner.dwc(this.Stages[n].RareRewards.length);
        for (SFTaskStage$SFRareRewards sFTaskStage$SFRareRewards : this.Stages[n].RareRewards) {
            float f = RandomGenerator.nextFloat();
            if (!(f < sFTaskStage$SFRareRewards.Probability)) continue;
            map2.put(SFGamelogicInfo.sby().arm(sFTaskStage$SFRareRewards.ResourceName), sFTaskStage$SFRareRewards.Amount);
        }
        return map2;
    }

    public eaj[] getRareRewardsAll(int n) {
        ArrayList arrayList = ner.rzj();
        if (this.Stages[n].RareRewards != null) {
            for (int i = 0; i < this.Stages[n].RareRewards.length; ++i) {
                eaj eaj2 = new eaj();
                eaj2.Amount = this.Stages[n].RareRewards[i].Amount;
                eaj2.ResourceName = this.Stages[n].RareRewards[i].ResourceName;
                eaj2.Probability = this.Stages[n].RareRewards[i].Probability;
                arrayList.add(eaj2);
            }
        }
        return arrayList.toArray(new eaj[arrayList.size()]);
    }

    public int getSkillTarget(int n) {
        return SFGamelogicInfo.sby().arm(this.Stages[n].TargetedResources[0].ResourceName);
    }

    public int getSkillResourceType() {
        return SFGamelogicInfo.sbz().arm(this.SkillName);
    }

    public String getSkillName() {
        return this.SkillName;
    }

    public int getFinalStage() {
        return this.Stages.length - 1;
    }

    public int getStageCount() {
        return this.Stages.length;
    }
}

