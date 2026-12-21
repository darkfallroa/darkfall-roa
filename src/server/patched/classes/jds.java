// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;

public class jds
extends lfn {
    private static dux ResourceTree = hsj.bvJ();

    public jds() {
        this.kXG = SFConstraintConstants.ConstraintTypes.SPECIAL_CHECK_CONSTRAINT;
    }

    protected boolean o() {
        this.bG = null;
        this.bH = null;
        if (this.ezX.gQ() == arc.aQL) {
            return this.bOK();
        }
        return this.bOJ();
    }

    private boolean bOJ() {
        if (this.ezX.cdE()) {
            return true;
        }
        return true;
    }

    private boolean bOK() {
        lca lca2 = this.ezX.cnW();
        if (lca2.TargetObjectGUID == null) {
            dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() TargetObjectGUID is null.");
            return false;
        }
        if (lca2.IU == null) {
            keb keb2 = this.ezX.aty().bWI().iH().LI();
            if (keb2.bXY() && DfBoatControls.movingUse(keb2.abG(), this)) {
                dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() Player is mounted and moving.");
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_SPECIAL_CHECK_MOUNTED_AND_MOVING;
                return false;
            }
            return true;
        }
        if (lca2.TargetResourceType <= 0) {
            dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() TargetResourceType is invalid.");
            return false;
        }
        int n = lca2.TargetResourceType;
        if (ResourceTree.isDescendant(n, lft.lad)) {
            if (!lft.Jj(n)) {
                return true;
            }
            int n2 = lft.Jt(n);
            fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
            buk buk2 = fec2.sL(n2);
            if (buk2 == null) {
                dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)("doUseObjectSpecialCheck() Could not find key '" + ResourceTree.getName(n2) + "'"));
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_SPECIAL_CHECK_KEY_NOT_FOUND;
                this.bH = new hbe[2];
                this.bH[0] = lft.Jo(n2);
                this.bH[1] = lft.Jo(n);
                return false;
            }
        } else if (ResourceTree.isDescendant(n, lft.laz) || ResourceTree.isDescendant(n, lft.lgz)) {
            beo beo2;
            if (this.ezX.cdE() && this.ezX.aty().bWI() instanceof beo && (beo2 = (beo)((Object)this.ezX.aty().bWI())).Kw() != null && beo2.Kw().bRD().cey()) {
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
                return false;
            }
        } else if (ResourceTree.isDescendant(n, lft.lcW)) {
            keb keb3 = this.ezX.aty().bWI().iH().LI();
            if (keb3.abG()) {
                dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() SkillOwner is moving.");
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_IDLE;
                return false;
            }
            if (keb3.bXH() != 3) {
                dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() SkillOwner is not grounded.");
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_GROUNDED;
                return false;
            }
            if (keb3.aYH() != 3 && keb3.aYH() != 6) {
                dkh.c((int)5, (String)"SFSpecialCheckConstraint", (String)"doUseObjectSpecialCheck() SkillOwner is not staninding.");
                this.bG = SFChatConstants.ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_WRONG_POSTURE_MODE;
                this.bH = new hbe[2];
                this.bH[0] = new fsj("crouching");
                this.bH[1] = new fsj("standing");
                return false;
            }
        }
        return true;
    }
}

