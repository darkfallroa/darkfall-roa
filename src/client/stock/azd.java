// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class azd
extends azc {
    private float MaxDistance = 0.0f;
    private cjc hfo = null;

    public azd() {
        this.hcb = SFConstraintConstants$ConstraintTypes.TARGETING_DISTANCE_CONSTRAINT;
    }

    public float getMaxDistance() {
        return this.MaxDistance;
    }

    public void setMaxDistance(float f) {
        this.MaxDistance = f;
    }

    @Override
    public void reset() {
        super.reset();
        this.hfo = null;
    }

    @Override
    protected boolean cdn() {
        Object object;
        assert (this.hce.ioi().isy().gdz() != null);
        if (this.hce.ioy()) {
            return true;
        }
        boolean bl = super.cdn();
        if (!bl) {
            return false;
        }
        if (this.hfo == null) {
            object = this.chb().cwn();
            this.hfo = (cjc)this.hce.getMessageDelegator().kbw().kbs().aad((SFGUID)object);
            if (this.hfo == null) {
                return false;
            }
        }
        object = this.hfo.gav();
        SFVector3 sFVector3 = this.hce.ioi().isy().gdz().gav();
        float f = Math.abs(sFVector3.distanceLength((SFVector3)object));
        if (f > this.MaxDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        return true;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        azd azd2 = (azd)axn2;
        azd2.setMaxDistance(this.MaxDistance);
    }
}

