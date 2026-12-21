// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class akv
extends lmt {
    private static final float aFa = 1.0f;
    private int SkillType = 0;
    private double aFb = 0.0;

    public akv() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_XPGAIN_TIMED);
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    @Override
    public void xc() {
        if (this.aFb == 0.0) {
            return;
        }
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        while (d2 >= this.aFb) {
            this.aFb += 1.0;
            this.ezX.atU().yS(this.SkillType);
        }
    }

    @Override
    public void jY() {
        assert (this.ezX.cdE());
        this.aFb = this.ezX.getMessageDelegator().yx().TotalTime + 1.0;
    }

    @Override
    public void jZ() {
        assert (this.ezX.cdE());
        this.aFb = 0.0;
    }

    @Override
    protected void a(lmt lmt2) {
        super.a(lmt2);
        akv akv2 = (akv)lmt2;
        akv2.au(this.SkillType);
    }
}

