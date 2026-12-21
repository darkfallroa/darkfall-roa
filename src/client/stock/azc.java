// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class azc
extends axn {
    private int hfj = 0;
    private dnw hfk = null;
    private chd hfl = null;
    private SFGamelogicActionHandler hfm = null;
    private SFGUID TargetObjectGUID = null;

    public azc() {
        this.hcb = SFConstraintConstants$ConstraintTypes.TARGETING_CONSTRAINT;
    }

    public int cha() {
        return this.hfj;
    }

    public void aoe(int n) {
        this.hfj = n;
        this.hfk = dho.byu(this.hfj);
        if (this.hfk == null) {
            nhv.aav(5, "SFTargetingConstraint", "setTargetGroupType() Could not find targetgroup " + this.hfj);
            assert (false);
            return;
        }
    }

    public chd chb() {
        return this.hfl;
    }

    @Override
    public void reset() {
        super.reset();
        this.hfl = null;
        this.TargetObjectGUID = null;
    }

    @Override
    protected boolean cdn() {
        boolean bl;
        assert (this.hfk != null);
        if (this.hce.ioy()) {
            assert (this.hfl == null);
            return true;
        }
        this.hcf = null;
        this.hcg = null;
        if (this.hfl == null) {
            cho cho2 = (cho)this.hce.getMessageDelegator().kbw().kbs().aad(net.bpbf);
            this.hfl = cho2.fxc();
        }
        if (this.hfm == null) {
            this.hfm = (SFGamelogicActionHandler)this.hce.getMessageDelegator().kbw().kbs().aad(net.bpbg);
        }
        if (!(bl = this.chc())) {
            this.hfl = null;
        }
        return bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        azc azc2 = (azc)axn2;
        azc2.aoe(this.hfj);
    }

    private boolean chc() {
        assert (this.hfl != null);
        float f = 6.5f;
        if (this.hfm != null && this.hfm.qir().qhs()) {
            f = 9.9f;
        }
        if (!this.hfk.cbr(this.hfl.getResourceType())) {
            String string = SFGamelogicInfo.sby().dww(this.hfl.getResourceType());
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_INVALID_TARGET;
            return false;
        }
        if (this.hfl.fvy() > f) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_TARGET_TOO_FAR_AWAY;
            return false;
        }
        if (this.TargetObjectGUID == null) {
            if (this.hfl.dop() == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_INVALID_TARGET;
                return false;
            }
            this.TargetObjectGUID = this.hfl.dop();
            return true;
        }
        if (!this.TargetObjectGUID.equals(this.hfl.dop())) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_TARGET_CHANGED;
            return false;
        }
        return true;
    }
}

