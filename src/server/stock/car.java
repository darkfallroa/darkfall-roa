// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class car
extends lfn {
    private int duZ = 0;
    private bks dvC = null;
    private atl dvD = null;
    private SFGUID TargetObjectGUID = null;

    public car() {
        this.kXG = SFConstraintConstants$ConstraintTypes.TARGETING_CONSTRAINT;
    }

    public int aaA() {
        return this.duZ;
    }

    public void kE(int n2) {
        this.duZ = n2;
        this.dvC = lji.Fr(this.duZ);
        if (this.dvC == null) {
            dkh.c(5, "SFTargetingConstraint", "setTargetGroupType() Could not find targetgroup " + this.duZ);
            assert (false);
            return;
        }
    }

    public atl aaR() {
        return this.dvD;
    }

    @Override
    public void reset() {
        super.reset();
        this.dvD = null;
        this.TargetObjectGUID = null;
    }

    @Override
    protected boolean o() {
        boolean bl2;
        assert (this.dvC != null);
        if (this.ezX.cdE()) {
            assert (this.dvD == null);
            return true;
        }
        this.bG = null;
        this.bH = null;
        if (this.dvD == null) {
            hiv hiv2 = (hiv)this.ezX.getMessageDelegator().aKm().bkz().br(bvd.cWV);
            this.dvD = hiv2.bqN();
        }
        if (!(bl2 = this.aaS())) {
            this.dvD = null;
        }
        return bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        car car2 = (car)lfn2;
        car2.kE(this.duZ);
    }

    private boolean aaS() {
        assert (this.dvD != null);
        if (!this.dvC.im(this.dvD.br())) {
            String string = hsj.bvJ().getName(this.dvD.br());
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_INVALID_TARGET;
            return false;
        }
        if (this.dvD.DJ() > 6.5f) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_TARGET_TOO_FAR_AWAY;
            return false;
        }
        if (this.TargetObjectGUID == null) {
            if (this.dvD.DI() == null) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_INVALID_TARGET;
                return false;
            }
            this.TargetObjectGUID = this.dvD.DI();
            return true;
        }
        if (!this.TargetObjectGUID.equals(this.dvD.DI())) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_TARGETING_TARGET_CHANGED;
            return false;
        }
        return true;
    }
}

