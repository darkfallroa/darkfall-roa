// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFGUID;

public class ne
extends lmt {
    private boolean FP = false;
    private double FQ = 0.0;

    public ne() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_TELEPORTATION);
    }

    public void N(boolean bl2) {
        this.FP = bl2;
    }

    @Override
    public void jY() {
        assert (this.FQ == 0.0);
        double d2 = this.ezX.i(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.FQ = this.ezX.getMessageDelegator().yx().TotalTime + d2;
    }

    @Override
    public void jZ() {
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        if (d2 >= this.FQ) {
            this.ka();
        }
        this.FQ = 0.0;
    }

    @Override
    protected void a(lmt lmt2) {
        super.a(lmt2);
        ne ne2 = (ne)lmt2;
        ne2.N(this.FP);
    }

    private void ka() {
        SFGUID sFGUID = null;
        sFGUID = this.ezX.cdE() ? this.ezX.aty().bWI().getGUID() : this.ezX.atT().cjD();
        dtz dtz2 = (dtz)this.ezX.getMessageDelegator().a(11048, this.ezX.getGUID(), sFGUID);
        dtz2.FP = this.FP;
        dtz2.cQt = this.ezX.gQ() == arc.aQB;
        this.ezX.getMessageDelegator().w(dtz2);
    }
}

