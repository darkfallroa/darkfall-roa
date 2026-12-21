// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class dmv
extends dmo {
    private static final float xpo = 1.0f;
    private int SkillType = 0;
    private double xpe = 0.0;

    public dmv() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_TIMED);
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    @Override
    public void bgf() {
        if (this.xpe == 0.0) {
            return;
        }
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        while (d >= this.xpe) {
            this.xpe += 1.0;
            this.hce.imh().aav(this.SkillType, false);
        }
    }

    @Override
    public void izk() {
        assert (this.hce.ioy());
        this.xpe = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
    }

    @Override
    public void inh() {
        assert (this.hce.ioy());
        this.xpe = 0.0;
    }

    @Override
    protected void aaa(dmo dmo2) {
        super.aaa(dmo2);
        dmv dmv2 = (dmv)dmo2;
        dmv2.aep(this.SkillType);
    }
}

