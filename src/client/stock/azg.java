// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class azg
extends axn {
    public azg() {
        this.hcb = SFConstraintConstants$ConstraintTypes.TRADE_ROUTE_CONSTRAINT;
    }

    @Override
    protected boolean cdn() {
        cux cux2;
        this.hcf = null;
        this.hcg = null;
        if (this.hce.ioi().isy() instanceof cux && (cux2 = (cux)this.hce.ioi().isy()).bes().bai().bzd()) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
            return false;
        }
        return true;
    }
}

