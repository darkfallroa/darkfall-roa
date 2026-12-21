// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class azh
extends axn {
    public azh() {
        this.hcb = SFConstraintConstants$ConstraintTypes.UNSPAWNABLE_CLIENT_CHECK_CONSTRAINT;
    }

    @Override
    protected final boolean cdn() {
        SFPhysicalObject sFPhysicalObject;
        afu afu2;
        this.hcf = null;
        this.hcg = null;
        if (this.hce.ioy()) {
            return true;
        }
        SFGUID sFGUID = this.hce.imd().TargetObjectGUID;
        boolean bl = false;
        SFObject sFObject = this.hce.getMessageDelegator().kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFUnspawnableClientCheckConstraint", "checkConstraint() Could not find object " + String.valueOf(sFGUID));
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_NOT_FOUND;
            return false;
        }
        if (sFObject instanceof SFPhysicalObject && ((afu2 = (sFPhysicalObject = (SFPhysicalObject)sFObject).gvx().adb(352)) == null || afu2.aom() <= 0.0f)) {
            this.hcf = SFGamelogicInfo.sby().adz(this.hce.imd().TargetResourceType, SFResourceConstants.ucl) ? SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_IS_DEAD : SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_UNSPAWNABLE_OBJECT_IS_BROKEN;
            return false;
        }
        return true;
    }
}

