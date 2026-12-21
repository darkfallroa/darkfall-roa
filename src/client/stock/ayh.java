// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class ayh
extends axn {
    private float Velocity = 0.0f;

    public ayh() {
        this.hcb = SFConstraintConstants$ConstraintTypes.OBJECT_VELOCITY_CONSTRAINT;
    }

    public float getVelocity() {
        return this.Velocity;
    }

    public void setVelocity(float f) {
        this.Velocity = f;
    }

    @Override
    protected boolean cdn() {
        assert (this.Velocity >= 0.0f);
        if (this.hce.ioy()) {
            return true;
        }
        this.hcf = null;
        this.hcg = null;
        float f = this.hce.ioi().isy().hah().gox();
        if (f > this.Velocity) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_VELOCITY_TOO_HIGH;
            return false;
        }
        return true;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        ayh ayh2 = (ayh)axn2;
        ayh2.setVelocity(this.Velocity);
    }
}

