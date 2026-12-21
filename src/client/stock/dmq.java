// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class dmq
extends dmo {
    private static final float xoz = 1.0f;
    private double xpa = 0.0;

    public dmq() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_CHECKING);
    }

    @Override
    public void bgf() {
        if (this.hce.ioi().isy().hab()) {
            double d = this.hce.getMessageDelegator().fcs().TotalTime;
            if (this.xpa <= 0.0) {
                this.xpa = d + 1.0;
                return;
            }
            while (d >= this.xpa) {
                this.xpa += 1.0;
                this.hce.imh().aav(SFSkillConstants.wgk, false);
            }
        } else if (this.xpa > 0.0) {
            this.xpa = 0.0;
        }
    }

    @Override
    public void izk() {
        assert (this.hce.ioy());
    }

    @Override
    public void inh() {
        assert (this.hce.ioy());
        this.xpa = 0.0;
    }
}

