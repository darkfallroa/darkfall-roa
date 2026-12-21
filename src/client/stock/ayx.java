// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;

public class ayx
extends axn
implements ays {
    private boolean hex = false;

    public ayx() {
        this.hcb = SFConstraintConstants$ConstraintTypes.SKILL_START_CONSTRAINT;
    }

    public void aab(SFActiveSkill sFActiveSkill) {
        this.hex = true;
        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_CANT_BE_STARTED;
    }

    @Override
    public final void reset() {
        super.reset();
        this.hex = false;
    }

    @Override
    protected final boolean cdn() {
        return !this.hex;
    }

    @Override
    public void cef() {
        assert (this.hce.ioy());
        assert (!this.hex);
        this.hce.imh().aaa(this);
    }

    @Override
    public final void ceg() {
        assert (this.hce.ioy());
        this.hce.imh().aaa((ayx)null);
    }
}

