// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class z
extends lfn {
    private int at = 0;
    private int au = 0;

    public z() {
        this.kXG = SFConstraintConstants$ConstraintTypes.ALIGNMENT_CONSTRAINT;
    }

    public void e(int n2) {
        this.at = n2;
    }

    public int m() {
        return this.au;
    }

    public void f(int n2) {
        this.au = n2;
    }

    public String n() {
        return po.bI(this.au);
    }

    @Override
    protected boolean o() {
        this.bG = null;
        this.bH = null;
        int n2 = this.ezX.aty().bWI().aup().jv(1296);
        boolean bl2 = false;
        switch (this.au) {
            case 1: {
                boolean bl3 = bl2 = n2 >= this.at;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_LOW;
                break;
            }
            case 2: {
                boolean bl4 = bl2 = n2 > this.at;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_LOW;
                break;
            }
            case 3: {
                boolean bl5 = bl2 = n2 <= this.at;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_HIGH;
                break;
            }
            case 4: {
                boolean bl6 = bl2 = n2 < this.at;
                if (bl2) break;
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_HIGH;
                break;
            }
            default: {
                return false;
            }
        }
        return bl2;
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        z z2 = (z)lfn2;
        z2.e(this.at);
        z2.f(this.au);
    }
}

