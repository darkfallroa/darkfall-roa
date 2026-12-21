// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class dkj
extends lmt {
    public dkj() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION);
    }

    @Override
    public void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME && this.ezX.cdE()) {
            ((fgx)this.ezX).aOK();
        }
    }
}

