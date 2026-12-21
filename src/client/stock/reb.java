// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;

public class reb
extends SFDurationSkillServer {
    private static final String clzz = "SFMasterySwapSkill";

    private qta vlb() {
        if (this.rcs == null) {
            return null;
        }
        css css2 = this.rcs.isy();
        if (css2 == null || css2.bes() == null) {
            return null;
        }
        return css2.bes().vin();
    }

    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        int n;
        qta qta2 = this.vlb();
        int n2 = n = this.vul == null ? 0 : this.vul.xeq;
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            if (qta2 == null || !qta2.etv(n)) {
                if (qta2 == null) {
                    nhv.aav(5, clzz, "doPerform() no mastery manager - swap to " + n + " refused at start");
                }
                this.ius();
                return;
            }
            qta2.euf(n);
            return;
        }
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        if (qta2 == null || !qta2.etx(n)) {
            if (qta2 == null) {
                nhv.aav(5, clzz, "doPerform() no mastery manager - swap to " + n + " refused at landing");
            }
            this.ius();
            return;
        }
    }

    @Override
    public void inf() {
        super.inf();
        qta qta2 = this.vlb();
        if (qta2 != null) {
            qta2.wjh();
        }
    }
}

