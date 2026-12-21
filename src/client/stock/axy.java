// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class axy
extends axn
implements ays {
    protected int goz = 0;
    protected boolean hdm = false;

    public axy() {
        this.hcb = SFConstraintConstants$ConstraintTypes.EVENT_CONSTRAINT;
    }

    public final int cfm() {
        return this.goz;
    }

    public final void ant(int n) {
        this.goz = n;
    }

    public boolean equals(Object object) {
        assert (this.hce != null);
        if (object instanceof axy) {
            axy axy2 = (axy)object;
            if (this.hce.aod() == axy2.cem().aod() && this.goz == axy2.cfm()) {
                return true;
            }
        }
        return false;
    }

    public final String cfn() {
        return bsf.amb(this.goz);
    }

    public void aab(bse bse2) {
        this.hcf = null;
        this.hcg = null;
        if (bse2 == null) {
            return;
        }
        if (this.goz != bse2.Type) {
            return;
        }
        this.hdm = true;
        this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
    }

    @Override
    public final void cef() {
        assert (this.hce.ioi() != null);
        assert (this.hce.ioi().isy() != null);
        this.hdm = false;
        this.hce.ioi().isy().hax().aaa(this);
    }

    @Override
    public final void ceg() {
        assert (this.hce.ioi() != null);
        assert (this.hce.ioi().isy() != null);
        this.hce.ioi().isy().hax().aab(this);
    }

    @Override
    protected final boolean cdn() {
        return this.hdm;
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axy axy2 = (axy)axn2;
        axy2.ant(this.goz);
    }
}

