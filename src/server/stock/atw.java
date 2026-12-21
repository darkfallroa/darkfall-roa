// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class atw
extends gyl {
    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            this.HM.bWI().iH().hy(this.SkillType);
        }
    }

    @Override
    protected void Ei() {
        this.HM.bWI().iH().hz(this.SkillType);
        super.Ei();
    }
}

