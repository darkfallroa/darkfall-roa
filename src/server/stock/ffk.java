// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class ffk
extends lmt {
    private static final float aFa = 1.0f;
    private int bkW = 0;
    private guc dwA = null;
    private boolean gaU = false;
    private double aFb = 0.0;

    public ffk() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_XPGAIN);
    }

    public void ge(int n2) {
        this.bkW = n2;
    }

    @Override
    public void xc() {
        if (this.aFb == 0.0) {
            return;
        }
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        if (d2 < this.aFb) {
            return;
        }
        if (this.gaU) {
            if (this.dwA.abg()) {
                while (d2 >= this.aFb) {
                    this.aFb += 1.0;
                    this.ezX.atU().yS(this.bkW);
                }
            } else {
                this.gaU = false;
                this.aFb = d2;
            }
        } else if (this.dwA.abg()) {
            this.gaU = true;
            this.aFb = d2;
        } else {
            while (d2 >= this.aFb) {
                this.aFb += 1.0;
                this.ezX.atU().yS(this.ezX.gQ());
            }
        }
    }

    @Override
    public void jY() {
        assert (this.ezX.cdE());
        this.dwA = (guc)this.ezX;
        this.gaU = this.dwA.abg();
        this.aFb = this.ezX.getMessageDelegator().yx().TotalTime + 1.0;
    }

    @Override
    public void jZ() {
        assert (this.ezX.cdE());
        this.dwA = null;
        this.gaU = false;
        this.aFb = 0.0;
    }

    @Override
    protected void a(lmt lmt2) {
        super.a(lmt2);
        ffk ffk2 = (ffk)lmt2;
        ffk2.ge(this.bkW);
    }
}

