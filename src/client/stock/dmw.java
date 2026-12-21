// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class dmw
extends dmo {
    public dmw() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION);
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME && this.hce.ioy()) {
            ((djq)this.hce).iui();
        }
    }
}

