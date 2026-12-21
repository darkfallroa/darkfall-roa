// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;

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

    public SFGUID getQuestDefinitionGuid() {
        if (this.ComplexQuestGUID == null) {
            this.ComplexQuestGUID = new SFGUID(0, 0, this.ID);
        }
        return this.ComplexQuestGUID;
    }

    public SFSimpleQuestDefinitionNew getQuestDefinition(int n2) {
        return hsj.bwE().aG(this.ID, n2);
    }

    public List getSimpleQuestDefinitions() {
        ArrayList arrayList = kvs.Il(this.SubQuestIDs.length);
        for (int n2 : this.SubQuestIDs) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = hsj.bwE().qm(n2);
            arrayList.add(sFSimpleQuestDefinitionNew);
        }
        return arrayList;
    }

    public boolean isHighscoreEnabled() {
        boolean bl2;
        int n2 = this.SubQuestIDs.length;
        if (n2 != 1) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = hsj.bwE().qm(this.SubQuestIDs[0]);
        boolean bl3 = bl2 = sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST;
        if (!bl2) {
            return false;
        }
        int n3 = sFSimpleQuestDefinitionNew.TargetedResources.length;
        if (n3 != 1) {
            return false;
        }
        int n4 = sFSimpleQuestDefinitionNew.TargetedResources[0].LeastTargets;
        if (n4 == -1) {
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

    public void setAvailabilityTimeWindow(long l2) {
        this.AvailabilityTimeWindow = l2;
    }
}

