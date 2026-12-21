// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class rad
extends djy {
    private boolean ckou = true;

    @Override
    protected void aac(dnq dnq2) {
        boolean bl;
        super.aac(dnq2);
        this.ckou = true;
        boolean bl2 = SFSkillConstants.ckop > 0 && this.SkillType == SFSkillConstants.ckop;
        boolean bl3 = bl = SFSkillConstants.ckoq > 0 && this.SkillType == SFSkillConstants.ckoq;
        if (!bl2 && !bl) {
            return;
        }
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 == null || aiq2.vin() == null) {
            return;
        }
        qta qta2 = aiq2.vin();
        boolean bl4 = this.ckou = bl2 ? qta2.wax() : qta2.wav();
        if (!this.ckou) {
            this.vuo = true;
            this.rcs.aeu(this.SkillType, this.SkillType);
            this.wjq();
        }
    }

    private void wjq() {
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        aiq aiq2 = ((cux)this.rcs.isy()).bes();
        if (aiq2 != null && aiq2.vin() != null) {
            aiq2.vin().etu(this.SkillType);
        }
    }

    @Override
    protected boolean cao(int n) {
        return this.ckou;
    }
}

