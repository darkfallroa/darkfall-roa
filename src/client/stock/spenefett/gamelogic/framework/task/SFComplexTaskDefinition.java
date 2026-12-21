// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="SFComplexTask")
public class SFComplexTaskDefinition
extends SFTaskDefinition {
    public boolean PartyTask;
    public boolean OneTimeOnly;
    public long AvailabilityTimeWindow = 0L;
    public boolean RestartIfFailed;
    public boolean RestartIfCancelled;
    public boolean HighScoreRecording;
    public int[] SolvedTasksRequirement = new int[0];
    public boolean SolvedTasksRequirementSelective;
    public SFSkillRequirement[] SkillRequirement = new SFSkillRequirement[0];
    public int SubTaskID;
    public int RequiredSolvedTasksNumber = 0;
    private SFGUID ComplexQuestGUID = null;
    public boolean TrainingTask = false;

    public SFGUID getTaskDefinitionGuid() {
        if (this.ComplexQuestGUID == null) {
            this.ComplexQuestGUID = new SFGUID(0, 0, this.ID);
        }
        return this.ComplexQuestGUID;
    }

    public SFSimpleQuestDefinitionNew getQuestDefinition(int n) {
        return SFGamelogicInfo.sec().afl(this.ID, n);
    }

    public SFSimpleTaskDefinition getSimpleTaskDefinition() {
        SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(this.SubTaskID);
        return sFSimpleTaskDefinition;
    }

    public boolean isHighscoreEnabled() {
        boolean bl;
        int n = this.SubTaskID;
        if (n != 1) {
            return false;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = SFGamelogicInfo.sec().cgd(this.SubTaskID);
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

