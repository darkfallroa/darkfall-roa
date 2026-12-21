// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class djl
extends car {
    private float MaxDistance = 0.0f;
    private bdf esP = null;

    public djl() {
        this.kXG = SFConstraintConstants$ConstraintTypes.TARGETING_DISTANCE_CONSTRAINT;
    }

    public float getMaxDistance() {
        return this.MaxDistance;
    }

    public void setMaxDistance(float f2) {
        this.MaxDistance = f2;
    }

    @Override
    public void reset() {
        super.reset();
        this.esP = null;
    }

    @Override
    protected boolean o() {
        Object object;
        assert (this.ezX.aty().bWI().bu() != null);
        if (this.ezX.cdE()) {
            return true;
        }
        boolean bl2 = super.o();
        if (!bl2) {
            return false;
        }
        if (this.esP == null) {
            object = this.aaR().cp();
            this.esP = (bdf)this.ezX.getMessageDelegator().aKm().bkz().br((SFGUID)object);
            if (this.esP == null) {
                return false;
            }
        }
        object = this.esP.getPosition();
        SFVector3 sFVector3 = this.ezX.aty().bWI().bu().getPosition();
        float f2 = Math.abs(sFVector3.distanceLength((SFVector3)object));
        if (f2 > this.MaxDistance) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        return true;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        djl djl2 = (djl)lfn2;
        djl2.setMaxDistance(this.MaxDistance);
    }
}

