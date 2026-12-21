// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class jds
extends lfn {
    private static dux ResourceTree = hsj.bvJ();

    public jds() {
        this.kXG = SFConstraintConstants$ConstraintTypes.SPECIAL_CHECK_CONSTRAINT;
    }

    @Override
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
            dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() TargetObjectGUID is null.");
            return false;
        }
        if (lca2.IU == null) {
            keb keb2 = this.ezX.aty().bWI().iH().LI();
            if (keb2.bXY() && keb2.abG()) {
                dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() Player is mounted and moving.");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SPECIAL_CHECK_MOUNTED_AND_MOVING;
                return false;
            }
            return true;
        }
        if (lca2.TargetResourceType <= 0) {
            dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() TargetResourceType is invalid.");
            return false;
        }
        int n2 = lca2.TargetResourceType;
        if (ResourceTree.isDescendant(n2, lft.lad)) {
            if (!lft.Jj(n2)) {
                return true;
            }
            int n3 = lft.Jt(n2);
            fec fec2 = this.ezX.aty().bWI().eR().rK().ccY();
            buk buk2 = fec2.sL(n3);
            if (buk2 == null) {
                dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() Could not find key '" + ResourceTree.getName(n3) + "'");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SPECIAL_CHECK_KEY_NOT_FOUND;
                this.bH = new hbe[2];
                this.bH[0] = lft.Jo(n3);
                this.bH[1] = lft.Jo(n2);
                return false;
            }
        } else if (ResourceTree.isDescendant(n2, lft.laz) || ResourceTree.isDescendant(n2, lft.lgz)) {
            beo beo2;
            if (this.ezX.cdE() && this.ezX.aty().bWI() instanceof beo && (beo2 = (beo)this.ezX.aty().bWI()).Kw() != null && beo2.Kw().bRD().cey()) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
                return false;
            }
        } else if (ResourceTree.isDescendant(n2, lft.lcW)) {
            keb keb3 = this.ezX.aty().bWI().iH().LI();
            if (keb3.abG()) {
                dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is moving.");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_IDLE;
                return false;
            }
            if (keb3.bXH() != 3) {
                dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is not grounded.");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_GROUNDED;
                return false;
            }
            if (keb3.aYH() != 3 && keb3.aYH() != 6) {
                dkh.c(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is not staninding.");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_WRONG_POSTURE_MODE;
                this.bH = new hbe[2];
                this.bH[0] = new fsj("crouching");
                this.bH[1] = new fsj("standing");
                return false;
            }
        }
        return true;
    }
}

