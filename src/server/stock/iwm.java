// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFVector3;

public class iwm
extends gee
implements jmz {
    private boolean jkr = false;
    private SFVector3 jks = null;

    public iwm() {
        this.kXG = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_POSITION_CONSTRAINT;
    }

    @Override
    protected boolean o() {
        assert (this.ezX.aty().bWI().bu() != null);
        this.bG = null;
        this.bH = null;
        if (!this.jkr) {
            return true;
        }
        assert (this.jks != null);
        SFVector3 sFVector3 = this.ezX.aty().bWI().bu().getPosition();
        float f2 = Math.abs(sFVector3.distanceLength(this.jks));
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

    @Override
    public void nz() {
    }

    @Override
    public void nA() {
        this.jkr = false;
        this.jks = null;
    }

    @Override
    public int gQ() {
        return this.ezX.gQ();
    }

    @Override
    public void c(lrp lrp2) {
        assert (lrp2 != null);
        this.jkr = true;
        this.jks = lrp2.brV;
    }

    @Override
    public void bcn() {
        this.jkr = true;
        this.jks = null;
    }
}

