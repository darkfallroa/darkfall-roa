// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class gaz
extends lfn {
    private float Velocity = 0.0f;

    public gaz() {
        this.kXG = SFConstraintConstants$ConstraintTypes.OBJECT_VELOCITY_CONSTRAINT;
    }

    public float getVelocity() {
        return this.Velocity;
    }

    public void setVelocity(float f2) {
        this.Velocity = f2;
    }

    @Override
    protected boolean o() {
        assert (this.Velocity >= 0.0f);
        if (this.ezX.cdE()) {
            return true;
        }
        this.bG = null;
        this.bH = null;
        float f2 = this.ezX.aty().bWI().iH().LH();
        if (f2 > this.Velocity) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_OBJECT_VELOCITY_TOO_HIGH;
            return false;
        }
        return true;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        gaz gaz2 = (gaz)lfn2;
        gaz2.setVelocity(this.Velocity);
    }
}

