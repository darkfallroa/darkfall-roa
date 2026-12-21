// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="SFComplexQuest")
public class SFComplexQuestDefinitionNew
extends SFQuestDefinition {
    public boolean PartyQuest;
    public int RumourLevelReward;
    public int GloryPointsReward;
    public String FactionAvatar = "";
    public boolean OneTimeOnly;
    public long AvailabilityTimeWindow = 0L;
    public boolean RestartIfFailed;
    public boolean RestartIfCancelled;
    public boolean HighScoreRecording;
    public int HighScoreGoldPerExtraKill = 0;
    public float MinPrestigeRequirement;
    public float MinGloryRequirement;
    public float MinAlignmentRequirement;
    public float MaxAlignmentRequirement;
    public int[] SolvedQuestsRequirement = new int[0];
    public boolean SolvedQuestsRequirementSelective;
    public String[] RaceRequirement = new String[0];
    public SFComplexQuestDefinitionNew$SFSkillRequirement[] SkillRequirement = new SFComplexQuestDefinitionNew$SFSkillRequirement[0];
    public int[] SubQuestIDs = new int[0];
    public String[] FactionsRequired = null;
    public int RequiredSolvedQuestsNumber = 0;
    private SFGUID ComplexQuestGUID = null;
    public String StoryLineName = null;
    public int StoryLineIndex = -1;
    public boolean TrainingQuest = false;
    public SFQuestDefinition$SFRewards[] StartRewards = new SFQuestDefinition$SFRewards[0];

    public nlc getStartRewards() {
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = this.StartRewards != null ? this.StartRewards : new SFQuestDefinition$SFRewards[]{};
        nlc nlc2 = new nlc(new int[sFQuestDefinition$SFRewardsArray.length], new int[sFQuestDefinition$SFRewardsArray.length], new float[sFQuestDefinition$SFRewardsArray.length]);
        for (int i = 0; i < sFQuestDefinition$SFRewardsArray.length; ++i) {
            if (sFQuestDefinition$SFRewardsArray[i] == null) {
                nhv.aav(5, "SFComplexQuestDefinitionNew", "getStartRewards() quest " + this.ID + " has a null StartRewards entry at index " + i + ", skipping it");
                continue;
            }
            ((int[])nlc2.bszv)[i] = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFRewardsArray[i].ResourceName);
            ((int[])nlc2.bszw)[i] = sFQuestDefinition$SFRewardsArray[i].Amount;
            ((float[])nlc2.bszx)[i] = sFQuestDefinition$SFRewardsArray[i].Probability;
        }
        return nlc2;
    }

    public Map getStartRewardCargo(int n) {
        LinkedHashMap<Object, Integer> linkedHashMap = new LinkedHashMap<Object, Integer>();
        if (!this.hasStartRewards()) {
            return linkedHashMap;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        List list = this.getSimpleQuestDefinitions();
        for (int i = Math.max(n, 0); i < list.size(); ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i);
            if (sFSimpleQuestDefinitionNew == null || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.DELIVERY_QUEST || sFSimpleQuestDefinitionNew.TargetedResources == null) continue;
            for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFSimpleQuestDefinitionNew.TargetedResources) {
                hashSet.add(SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName));
            }
        }
        nlc nlc2 = this.getStartRewards();
        for (int i = 0; i < ((int[])nlc2.bszv).length; ++i) {
            ngx ngx2;
            Integer n2 = ((int[])nlc2.bszv)[i];
            if (((int[])nlc2.bszw)[i] <= 0 || !hashSet.contains(n2) || !((ngx2 = SFGamelogicInfo.sby().dxj(n2)) instanceof njb) || ((njb)ngx2).fnz()) continue;
            Integer n3 = (Integer)linkedHashMap.get(n2);
            linkedHashMap.put(n2, (n3 == null ? 0 : n3) + ((int[])nlc2.bszw)[i]);
        }
        return linkedHashMap;
    }

    public boolean hasStartRewards() {
        return this.StartRewards != null && this.StartRewards.length > 0;
    }

    public SFGUID getQuestDefinitionGuid() {
        if (this.ComplexQuestGUID == null) {
            this.ComplexQuestGUID = new SFGUID(0, 0, this.ID);
        }
        return this.ComplexQuestGUID;
    }

    public SFSimpleQuestDefinitionNew getQuestDefinition(int n) {
        return SFGamelogicInfo.sec().afl(this.ID, n);
    }

    public List getSimpleQuestDefinitions() {
        ArrayList arrayList = ner.dwb(this.SubQuestIDs.length);
        for (int n : this.SubQuestIDs) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = SFGamelogicInfo.sec().cgd(n);
            arrayList.add(sFSimpleQuestDefinitionNew);
        }
        return arrayList;
    }

    public boolean isHighscoreEnabled() {
        boolean bl;
        int n = this.SubQuestIDs.length;
        if (n != 1) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = SFGamelogicInfo.sec().cgd(this.SubQuestIDs[0]);
        boolean bl2 = bl = sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST;
        if (!bl) {
            return false;
        }
        int n2 = sFSimpleQuestDefinitionNew.TargetedResources.length;
        if (n2 != 1) {
            return false;
        }
        int n3 = sFSimpleQuestDefinitionNew.TargetedResources[0].LeastTargets;
        if (n3 == -1) {
            return false;
        }
        return sFSimpleQuestDefinitionNew.isATimeLimitQuest();
    }

    public boolean isAvailableEveryXTime() {
        if (this.OneTimeOnly) {
            return false;
        }
        return this.AvailabilityTimeWindow != -1L;
    }

    public long getAvailabilityTimeWindow() {
        return this.AvailabilityTimeWindow;
    }

    public void setAvailabilityTimeWindow(long l) {
        this.AvailabilityTimeWindow = l;
    }
}

