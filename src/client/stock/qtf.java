// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class qtf
extends djw {
    private boolean cigw = true;

    @Override
    protected void aac(dnq dnq2) {
        super.aac(dnq2);
        this.cigw = true;
        if (SFSkillConstants.cign <= 0 || this.SkillType != SFSkillConstants.cign) {
            return;
        }
        dnq2.Magnitude = qsz.bcu(this.ioo());
        dnq2.Duration = qsz.ciaf;
        qta qta2 = this.vlb();
        if (qta2 != null) {
            qta2.vkv();
        }
    }

    @Override
    protected boolean cao(int n) {
        return this.cigw;
    }

    private qta vlb() {
        if (!(this.rcs.isy() instanceof cux)) {
            return null;
        }
        cux cux2 = (cux)this.rcs.isy();
        if (cux2.bes() == null) {
            return null;
        }
        return cux2.bes().vin();
    }
}

