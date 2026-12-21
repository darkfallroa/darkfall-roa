// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;

public class dic
extends SFDurationSkillClient {
    @Override
    public void aaa(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        switch (sFDurationSkillClient$PerformingStates) {
            case FIRST_TIME: {
                if (this.vul.mfo == null) {
                    return;
                }
                this.rcs.isy().hah().bfk(this.SkillType);
                this.rcs.isy().haq().aab(this.vul.mfo);
                break;
            }
        }
    }

    @Override
    public void ing() {
        this.rcs.isy().hah().bfl(this.SkillType);
        super.ing();
    }

    @Override
    public final void bwb(int n) {
        if ((n & 0x40) > 0) {
            this.rcs.isy().haq().aab(this.vul.mfo);
        }
    }
}

