// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class aiz
extends lmt {
    private static final float aCj = 1.0f;
    private double aCk = 0.0;

    public aiz() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_CHECKING);
    }

    @Override
    public void xc() {
        if (this.ezX.aty().bWI().atx()) {
            double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
            if (this.aCk <= 0.0) {
                this.aCk = d2 + 1.0;
                return;
            }
            while (d2 >= this.aCk) {
                this.aCk += 1.0;
                this.ezX.atU().yS(arc.aTr);
                this.ezX.atU().yS(arc.aTz);
            }
        } else if (this.aCk > 0.0) {
            this.aCk = 0.0;
        }
    }

    @Override
    public void jY() {
        assert (this.ezX.cdE());
    }

    @Override
    public void jZ() {
        assert (this.ezX.cdE());
        this.aCk = 0.0;
    }
}

