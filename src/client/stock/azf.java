// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class azf
extends axn {
    private float hfq = 0.0f;

    public azf() {
        this.hcb = SFConstraintConstants$ConstraintTypes.TIME_AFTER_LAST_SUCCESS;
    }

    @Override
    protected boolean cdn() {
        boolean bl;
        if (!this.hce.ioy()) {
            return true;
        }
        if (this.hce.imh().isz() == null) {
            nhv.aav(5, "SFTimeConstraint", "checkConstraint() Skill owner is NULL!!");
            return false;
        }
        if (this.hce.imh().isz().bes() == null) {
            nhv.aav(5, "SFTimeConstraint", "checkConstraint() PSO is NULL!!");
            return false;
        }
        long l = this.hce.getMessageDelegator().kbz().getTimeInMillis();
        double d = this.hce.imh().isz().bes().bau();
        long l2 = (long)((double)(this.hfq * 1000.0f) - ((double)l - d));
        long l3 = TimeUnit.MILLISECONDS.toHours(l2);
        long l4 = TimeUnit.MILLISECONDS.toMinutes(l2);
        long l5 = l4 - TimeUnit.HOURS.toMinutes(l3);
        boolean bl2 = bl = (double)l >= d + (double)(this.hfq * 1000.0f);
        if (!bl) {
            StringBuffer stringBuffer = new StringBuffer();
            if (l3 > 0L) {
                stringBuffer.append(l3 + "h");
            }
            if (l5 > 0L) {
                if (l3 > 0L) {
                    stringBuffer.append(", " + l5 + "m");
                } else {
                    stringBuffer.append(l5 + "m");
                }
            } else if (l3 > 0L) {
                stringBuffer.append(", " + l5 + "m");
            } else {
                stringBuffer.append("less than 1 m");
            }
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_WAIT;
            this.hcg = new nly[1];
            this.hcg[0] = new nly(stringBuffer.toString());
            return false;
        }
        return true;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        azf azf2 = (azf)axn2;
        azf2.ace(this.hfq);
    }

    public final void ace(float f) {
        this.hfq = f;
    }
}

