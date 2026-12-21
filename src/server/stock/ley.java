// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

public class ley
extends lmt {
    private double kWt = 0.0;

    public ley() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK);
    }

    @Override
    public void jY() {
        assert (this.kWt == 0.0);
        double d2 = this.ezX.i(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.kWt = this.ezX.getMessageDelegator().yx().TotalTime + d2;
    }

    @Override
    public void jZ() {
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        if (d2 >= this.kWt) {
            this.ckI();
        }
        this.kWt = 0.0;
    }

    private void ckI() {
        dsh dsh2 = (dsh)this.ezX.getMessageDelegator().ef(1039);
        dsh2.awP = true;
        dsh2.ada = this.ezX.getGUID();
        dsh2.bT = this.ezX.aty().bWI().bu().getGUID();
        dsh2.eCD = false;
        dsh2.eCE = 100;
        dsh2.eCF = 10.0f;
        this.ezX.getMessageDelegator().a(dsh2);
    }
}

