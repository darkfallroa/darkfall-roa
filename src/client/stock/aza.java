// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class aza
extends axn {
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public aza() {
        this.hcb = SFConstraintConstants$ConstraintTypes.SPECIAL_CHECK_CONSTRAINT;
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        if (this.hce.aod() == SFSkillConstants.vyf) {
            return this.cgy();
        }
        return this.cgx();
    }

    private boolean cgx() {
        if (this.hce.ioy()) {
            return true;
        }
        return true;
    }

    private boolean cgy() {
        dml dml2 = this.hce.imd();
        if (dml2.TargetObjectGUID == null) {
            nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() TargetObjectGUID is null.");
            return false;
        }
        if (dml2.njt == null) {
            cnw cnw2 = this.hce.ioi().isy().hah().goy();
            return true;
        }
        if (dml2.TargetResourceType <= 0) {
            nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() TargetResourceType is invalid.");
            return false;
        }
        int n = dml2.TargetResourceType;
        if (ResourceTree.adz(n, SFResourceConstants.ujv)) {
            if (!SFResourceConstants.brm(n)) {
                return true;
            }
            int n2 = SFResourceConstants.brz(n);
            cea cea2 = this.hce.ioi().isy().hag().fgb().fmk();
            cdi cdi2 = cea2.bci(n2);
            if (cdi2 == null) {
                nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() Could not find key '" + ResourceTree.dww(n2) + "'");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SPECIAL_CHECK_KEY_NOT_FOUND;
                this.hcg = new nlg[2];
                this.hcg[0] = SFResourceConstants.bru(n2);
                this.hcg[1] = SFResourceConstants.bru(n);
                return false;
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.ulh) || ResourceTree.adz(n, SFResourceConstants.vfk)) {
            cux cux2;
            if (this.hce.ioy() && this.hce.ioi().isy() instanceof cux && (cux2 = (cux)this.hce.ioi().isy()).bes() != null && cux2.bes().bai().bzd()) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
                return false;
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.uuf)) {
            cux cux3;
            if (this.hce.ioy() && this.hce.ioi().isy() instanceof cux && (cux3 = (cux)this.hce.ioi().isy()).bes() != null && cux3.bes().bai().bzd()) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TRADE_ROUTE_RUN;
                return false;
            }
        } else if (ResourceTree.adz(n, SFResourceConstants.uto)) {
            cnw cnw3 = this.hce.ioi().isy().hah().goy();
            if (cnw3.dca()) {
                nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is moving.");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_IDLE;
                return false;
            }
            if (cnw3.gni() != 3) {
                nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is not grounded.");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_GROUNDED;
                return false;
            }
            if (cnw3.gnm() != 3 && cnw3.gnm() != 6) {
                nhv.aav(5, "SFSpecialCheckConstraint", "doUseObjectSpecialCheck() SkillOwner is not staninding.");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_STATE_WRONG_POSTURE_MODE;
                this.hcg = new nlg[2];
                this.hcg[0] = new nmc("crouching");
                this.hcg[1] = new nmc("standing");
                return false;
            }
        }
        return true;
    }
}

