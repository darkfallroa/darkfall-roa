// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFVector3;

public class axt
extends axs {
    private SFVector3 esl;

    public axt() {
        this.hcb = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_INITIAL_POSITION_CONSTRAINT;
    }

    @Override
    public void cef() {
        if (this.hce.ioi().isy().gdz() == null) {
            nhv.aav(5, "SFDistanceToInitialPositionConstraint", "startSession(): No MeshObject");
            assert (false);
            return;
        }
        this.esl = this.hce.ioi().isy().gdz().gav();
    }

    @Override
    public void ceg() {
        this.esl = null;
    }

    @Override
    protected boolean cdn() {
        if (this.esl == null) {
            return true;
        }
        if (this.hce.ioi().isy().gdz() == null) {
            nhv.aav(5, "SFDistanceToInitialPositionConstraint", "checkConstraint(): No MeshObject");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        SFVector3 sFVector3 = this.hce.ioi().isy().gdz().gav();
        if (this.esl == null || sFVector3 == null) {
            nhv.aav(5, "SFDistanceToInitialPositionConstraint", "checkConstraint(): Missing positions");
            assert (false);
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        float f = Math.abs(sFVector3.distanceLength(this.esl));
        if (f > this.MaxDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        if (f < this.MinDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_CLOSE;
            return false;
        }
        return true;
    }
}

