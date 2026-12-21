// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;

public class ayo
extends aym {
    private boolean hbi = true;
    private int hbj = 0;

    public ayo() {
        this.hcb = SFConstraintConstants$ConstraintTypes.RESOURCE_FUNCTION_QUANTITY_CONSTRAINT;
    }

    public boolean cdz() {
        return this.hbi;
    }

    public void afg(boolean bl) {
        this.hbi = bl;
    }

    public int cea() {
        return this.hbj;
    }

    public void anl(int n) {
        this.hbj = n;
    }

    public String ceb() {
        return SFSkillFunctionConstants.anp(this.hbj);
    }

    @Override
    protected int cgb() {
        if (this.hbi) {
            if (!dhk.aef(0, this.hbj)) {
                return 0;
            }
            return (int)dhk.aad((dhf)this.hce, this.hbj);
        }
        if (!dhk.aef(this.hce.aod(), this.hbj)) {
            return 0;
        }
        return (int)dhk.aac((dhf)this.hce, this.hbj);
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayo ayo2 = (ayo)axn2;
        ayo2.afg(this.hbi);
        ayo2.anl(this.hbj);
    }
}

