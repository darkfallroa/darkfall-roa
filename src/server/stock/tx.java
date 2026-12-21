// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class tx
extends lfn
implements anc {
    private boolean Rk = false;

    public tx() {
        this.kXG = SFConstraintConstants$ConstraintTypes.SKILL_START_CONSTRAINT;
    }

    public void c(loa loa2) {
        this.Rk = true;
        this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_CANT_BE_STARTED;
    }

    @Override
    public final void reset() {
        super.reset();
        this.Rk = false;
    }

    @Override
    protected final boolean o() {
        return !this.Rk;
    }

    @Override
    public void nz() {
        assert (this.ezX.cdE());
        assert (!this.Rk);
        this.ezX.atU().a(this);
    }

    @Override
    public final void nA() {
        assert (this.ezX.cdE());
        this.ezX.atU().a((tx)null);
    }
}

