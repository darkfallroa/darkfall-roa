// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;

public class dno
extends SFSkillTimer {
    public SFSkillConstants$BlockingGroupTypes xaw;
    public int xsj = 0;

    @Override
    public void aab(SFSkillTimer sFSkillTimer) {
        super.aab(sFSkillTimer);
        dno dno2 = (dno)sFSkillTimer;
        dno2.xaw = this.xaw;
        dno2.xsj = this.xsj;
    }
}

