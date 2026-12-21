// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class iky
extends lfn {
    public iky() {
        this.kXG = SFConstraintConstants$ConstraintTypes.INVENTORY_WEIGHT_CONSTRAINT;
    }

    @Override
    protected final boolean o() {
        this.bG = null;
        this.bH = null;
        drx drx2 = this.ezX.aty().bWI();
        if (drx2.atx()) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_INVENTORY_OVERWEIGHT;
            return false;
        }
        return true;
    }
}

