// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class mbq
extends lfn {
    private float lHG = 0.0f;

    public mbq() {
        this.kXG = SFConstraintConstants$ConstraintTypes.TIME_AFTER_LAST_SUCCESS;
    }

    @Override
    protected boolean o() {
        boolean bl2;
        if (!this.ezX.cdE()) {
            return true;
        }
        if (this.ezX.atU().bWJ() == null) {
            dkh.c(5, "SFTimeConstraint", "checkConstraint() Skill owner is NULL!!");
            return false;
        }
        if (this.ezX.atU().bWJ().Kw() == null) {
            dkh.c(5, "SFTimeConstraint", "checkConstraint() PSO is NULL!!");
            return false;
        }
        long l2 = this.ezX.getMessageDelegator().aKo().getTimeInMillis();
        double d2 = this.ezX.atU().bWJ().Kw().cwz();
        long l3 = (long)((double)(this.lHG * 1000.0f) - ((double)l2 - d2));
        long l4 = TimeUnit.MILLISECONDS.toHours(l3);
        long l5 = TimeUnit.MILLISECONDS.toMinutes(l3);
        long l6 = l5 - TimeUnit.HOURS.toMinutes(l4);
        boolean bl3 = bl2 = (double)l2 >= d2 + (double)(this.lHG * 1000.0f);
        if (!bl2) {
            StringBuffer stringBuffer = new StringBuffer();
            if (l4 > 0L) {
                stringBuffer.append(l4 + "h");
            }
            if (l6 > 0L) {
                if (l4 > 0L) {
                    stringBuffer.append(", " + l6 + "m");
                } else {
                    stringBuffer.append(l6 + "m");
                }
            } else if (l4 > 0L) {
                stringBuffer.append(", " + l6 + "m");
            } else {
                stringBuffer.append("less than 1 m");
            }
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_WAIT;
            this.bH = new lns[1];
            this.bH[0] = new lns(stringBuffer.toString());
            return false;
        }
        return true;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        mbq mbq2 = (mbq)lfn2;
        mbq2.iJ(this.lHG);
    }

    public final void iJ(float f2) {
        this.lHG = f2;
    }
}

