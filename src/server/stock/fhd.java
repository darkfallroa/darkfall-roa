// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class fhd
extends lfn {
    public fhd() {
        this.kXG = SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT;
    }

    @Override
    protected final boolean o() {
        gcu gcu2;
        efr efr2;
        this.bG = null;
        this.bH = null;
        if (this.ezX.cdE()) {
            return true;
        }
        SFGUID sFGUID = this.ezX.cnW().TargetObjectGUID;
        boolean bl2 = false;
        kof kof2 = this.ezX.getMessageDelegator().aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFUnspawnableClientCheckConstraint", "checkConstraint() Could not find object " + sFGUID);
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_NOT_FOUND;
            return false;
        }
        if (kof2 instanceof gcu && ((efr2 = (gcu2 = (gcu)kof2).aup().jt(352)) == null || efr2.OX() <= 0.0f)) {
            this.bG = hsj.bvJ().isDescendant(this.ezX.cnW().TargetResourceType, lft.kYb) ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_IS_DEAD : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_IS_BROKEN;
            return false;
        }
        return true;
    }
}

