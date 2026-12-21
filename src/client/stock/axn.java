// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;

public abstract class axn {
    protected SFConstraintConstants$ConstraintTypes hcb = null;
    private SFConstraintConstants$CheckTypes hcc = null;
    private boolean hcd = false;
    protected SFActiveSkill hce = null;
    protected SFChatConstants$ChatNotificationType hcf = null;
    protected nlg[] hcg = null;

    public final SFConstraintConstants$ConstraintTypes cej() {
        return this.hcb;
    }

    public final SFConstraintConstants$CheckTypes cek() {
        return this.hcc;
    }

    public final void aaa(SFConstraintConstants$CheckTypes checkTypes) {
        this.hcc = checkTypes;
    }

    public final boolean cel() {
        return this.hcd;
    }

    public final void afi(boolean bl) {
        this.hcd = bl;
    }

    public final SFActiveSkill cem() {
        return this.hce;
    }

    public final void aaa(SFActiveSkill sFActiveSkill) {
        this.hce = sFActiveSkill;
    }

    public final SFChatConstants$ChatNotificationType cen() {
        return this.hcf;
    }

    public final nlg[] ceo() {
        return this.hcg;
    }

    public final axn cep() {
        axn axn2;
        block2: {
            axn2 = null;
            try {
                Class<?> clazz = this.getClass();
                axn2 = (axn)clazz.newInstance();
                this.aaa(axn2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFConstraintBase", "createCopy() Unable to create copy of constraint.");
                nhv.aav(5, "SFConstraintBase", "createCopy() Exception: " + String.valueOf(exception));
                if (hch) break block2;
                throw new AssertionError();
            }
        }
        return axn2;
    }

    public final String ceq() {
        return this.hcc.name();
    }

    public final boolean cer() {
        switch (this.hcc) {
            case CHECK_INITIAL: 
            case CHECK_INITIAL_AND_PERFORMING: {
                return true;
            }
            case CHECK_PERFORMING: {
                return false;
            }
        }
        nhv.aav(5, "SFConstraintBase", "isCheckInitially() Constraint has invalid checktype: '" + this.ceq() + "'");
        return false;
    }

    public final boolean ces() {
        switch (this.hcc) {
            case CHECK_INITIAL: {
                return false;
            }
            case CHECK_INITIAL_AND_PERFORMING: 
            case CHECK_PERFORMING: {
                return true;
            }
        }
        nhv.aav(5, "SFConstraintBase", "isCheckPerforming() Constraint has invalid checktype: '" + this.ceq() + "'");
        return false;
    }

    public final boolean cet() {
        if (this.hcd) {
            return this.cev();
        }
        return this.cdn();
    }

    public boolean ceu() {
        return SFConstraintConstants$ConstraintTypes.isSupportPerformingCheck(this.hcb);
    }

    public void reset() {
        this.hcf = null;
        this.hcg = null;
    }

    public String toString() {
        if (this.hce == null) {
            return this.hcb.name();
        }
        if (this.hce.ioy()) {
            return this.hcb.name() + " (S) ";
        }
        return this.hcb.name() + " (C) ";
    }

    protected abstract boolean cdn();

    protected boolean cev() {
        nhv.aav(5, "SFConstraintBase", "checkInvertedConstraint() Constraint '" + this.hcb.name() + "' should override this method.");
        return false;
    }

    protected void aaa(axn axn2) {
        axn2.aaa(this.hcc);
        axn2.afi(this.hcd);
    }
}

