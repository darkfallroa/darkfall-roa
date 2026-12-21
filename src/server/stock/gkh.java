// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFVector3;

public class gkh
extends gee {
    private SFVector3 cmy;

    public gkh() {
        this.kXG = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_INITIAL_POSITION_CONSTRAINT;
    }

    @Override
    public void nz() {
        if (this.ezX.aty().bWI().bu() == null) {
            dkh.c(5, "SFDistanceToInitialPositionConstraint", "startSession(): No MeshObject");
            assert (false);
            return;
        }
        this.cmy = this.ezX.aty().bWI().bu().getPosition();
    }

    @Override
    public void nA() {
        this.cmy = null;
    }

    @Override
    protected boolean o() {
        if (this.cmy == null) {
            return true;
        }
        if (this.ezX.aty().bWI().bu() == null) {
            dkh.c(5, "SFDistanceToInitialPositionConstraint", "checkConstraint(): No MeshObject");
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        SFVector3 sFVector3 = this.ezX.aty().bWI().bu().getPosition();
        if (this.cmy == null || sFVector3 == null) {
            dkh.c(5, "SFDistanceToInitialPositionConstraint", "checkConstraint(): Missing positions");
            assert (false);
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        float f2 = Math.abs(sFVector3.distanceLength(this.cmy));
        if (f2 > this.MaxDistance) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        if (f2 < this.MinDistance) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_CLOSE;
            return false;
        }
        return true;
    }
}

