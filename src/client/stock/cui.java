// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class cui {
    private final double rnt = 0.7;
    private final double rnu = 0.3;
    private final cuv rnv;
    private double rnw = 0.0;
    private double rnx = 0.0;

    public cui(cuv cuv2) {
        this.rnv = cuv2;
    }

    public boolean hez() {
        double d = this.rnv.getMessageDelegator().fcs().TotalTime;
        if (d < this.rnw) {
            return true;
        }
        this.rnw = d + 0.7;
        return false;
    }

    public boolean aai(SFActiveSkill sFActiveSkill) {
        assert (sFActiveSkill != null);
        if (sFActiveSkill.aod() != SFSkillConstants.vym && sFActiveSkill.aod() != SFSkillConstants.vyt) {
            return false;
        }
        double d = this.rnv.getMessageDelegator().fcs().TotalTime;
        if (d < this.rnx) {
            return true;
        }
        this.rnx = d + 0.3;
        return false;
    }
}

