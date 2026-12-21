// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class ayc
extends axn {
    public ayc() {
        this.hcb = SFConstraintConstants$ConstraintTypes.INVENTORY_WEIGHT_CONSTRAINT;
    }

    @Override
    protected final boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        css css2 = this.hce.ioi().isy();
        if (css2.hab()) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_OVERWEIGHT;
            return false;
        }
        return true;
    }
}

