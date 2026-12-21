// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

public class dmp
extends dmo {
    private double xox = 0.0;

    public dmp() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK);
    }

    @Override
    public void izk() {
        assert (this.xox == 0.0);
        double d = this.hce.aac(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.xox = this.hce.getMessageDelegator().fcs().TotalTime + d;
    }

    @Override
    public void inh() {
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        if (d >= this.xox) {
            this.izl();
        }
        this.xox = 0.0;
    }

    private void izl() {
        mjk mjk2 = (mjk)this.hce.getMessageDelegator().aae(1039);
        mjk2.ajnu = true;
        mjk2.afs = this.hce.getGUID();
        mjk2.eer = this.hce.ioi().isy().gdz().getGUID();
        mjk2.psu = false;
        mjk2.blcu = 100;
        mjk2.blcv = 10.0f;
        this.hce.getMessageDelegator().aaa(mjk2);
    }
}

