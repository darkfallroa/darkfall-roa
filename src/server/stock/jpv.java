// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class jpv
extends lfn {
    public jpv() {
        this.kXG = SFConstraintConstants$ConstraintTypes.HOUSE_CONSTRAINT;
    }

    @Override
    protected boolean o() {
        beo beo2;
        this.bG = null;
        this.bH = null;
        if (this.ezX.aty().bWI() instanceof beo && (beo2 = (beo)this.ezX.aty().bWI()).Kw().bRB().bBp() == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_HOUSE_NOT_FOUND;
            return false;
        }
        return true;
    }
}

