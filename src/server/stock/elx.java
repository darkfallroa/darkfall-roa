// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;

public class elx
extends dbn {
    @Override
    protected void a(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        switch (sFDurationSkillClient$PerformingStates) {
            case FIRST_TIME: {
                if (this.loN.aGP == null) {
                    return;
                }
                this.HM.bWI().iH().hy(this.SkillType);
                this.HM.bWI().atF().a(this.loN.aGP);
                break;
            }
        }
    }

    @Override
    protected void Ei() {
        this.HM.bWI().iH().hz(this.SkillType);
        super.Ei();
    }

    @Override
    protected final void gf(int n2) {
        if ((n2 & 0x40) > 0) {
            this.HM.bWI().atF().a(this.loN.aGP);
        }
    }
}

