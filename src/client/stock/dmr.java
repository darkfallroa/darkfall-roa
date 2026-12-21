// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;

public class dmr
extends dmo {
    private static final float xpc = 1.0f;
    private int xaa = 0;
    private SFMovementDurationSkill hfc = null;
    private boolean xpd = false;
    private double xpe = 0.0;

    public dmr() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_MOVEMENT_XPGAIN);
    }

    public void bzd(int n) {
        this.xaa = n;
    }

    @Override
    public void bgf() {
        if (this.xpe == 0.0) {
            return;
        }
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        if (d < this.xpe) {
            return;
        }
        if (this.xpd) {
            if (this.hfc.cgz()) {
                while (d >= this.xpe) {
                    this.xpe += 1.0;
                    this.hce.imh().aav(this.xaa, false);
                }
            } else {
                this.xpd = false;
                this.xpe = d;
            }
        } else if (this.hfc.cgz()) {
            this.xpd = true;
            this.xpe = d;
        } else {
            while (d >= this.xpe) {
                this.xpe += 1.0;
                this.hce.imh().aav(this.hce.aod(), false);
            }
        }
    }

    @Override
    public void izk() {
        assert (this.hce.ioy());
        this.hfc = (SFMovementDurationSkill)this.hce;
        this.xpd = this.hfc.cgz();
        this.xpe = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
    }

    @Override
    public void inh() {
        assert (this.hce.ioy());
        this.hfc = null;
        this.xpd = false;
        this.xpe = 0.0;
    }

    @Override
    protected void aaa(dmo dmo2) {
        super.aaa(dmo2);
        dmr dmr2 = (dmr)dmo2;
        dmr2.bzd(this.xaa);
    }
}

