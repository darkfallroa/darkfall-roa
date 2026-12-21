// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class ben
extends lfn {
    public ben() {
        this.kXG = SFConstraintConstants$ConstraintTypes.TRADE_ROUTE_CONSTRAINT;
    }

    @Override
    protected boolean o() {
        beo beo2;
        this.bG = null;
        this.bH = null;
        if (this.ezX.aty().bWI() instanceof beo && (beo2 = (beo)this.ezX.aty().bWI()).Kw().bRD().cey()) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
            return false;
        }
        return true;
    }
}

