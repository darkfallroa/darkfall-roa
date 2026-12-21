// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class axc
extends axn {
    private int hbc = 0;
    private int hbd = 0;

    public axc() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ALIGNMENT_CONSTRAINT;
    }

    public void ang(int n) {
        this.hbc = n;
    }

    public int cdl() {
        return this.hbd;
    }

    public void anh(int n) {
        this.hbd = n;
    }

    public String cdm() {
        return SFConstraintConstants.anq(this.hbd);
    }

    @Override
    protected boolean cdn() {
        this.hcf = null;
        this.hcg = null;
        int n = this.hce.ioi().isy().gvx().adj(1296);
        boolean bl = false;
        switch (this.hbd) {
            case 1: {
                boolean bl2 = bl = n >= this.hbc;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_LOW;
                break;
            }
            case 2: {
                boolean bl3 = bl = n > this.hbc;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_LOW;
                break;
            }
            case 3: {
                boolean bl4 = bl = n <= this.hbc;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_HIGH;
                break;
            }
            case 4: {
                boolean bl5 = bl = n < this.hbc;
                if (bl) break;
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ALIGNMENT_TOO_HIGH;
                break;
            }
            default: {
                return false;
            }
        }
        return bl;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axc axc2 = (axc)axn2;
        axc2.ang(this.hbc);
        axc2.anh(this.hbd);
    }
}

