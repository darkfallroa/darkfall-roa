// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFVector3;

public class axv
extends axs {
    private boolean hdb = false;
    private boolean hdc = false;
    private SFVector3 hdd = null;

    public axv() {
        this.hcb = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_WORKSTATION_CONSTRAINT;
    }

    public boolean cfd() {
        return this.hdb;
    }

    public void afj(boolean bl) {
        this.hdb = bl;
    }

    @Override
    protected boolean cdn() {
        Object object;
        Object object22;
        assert (this.hce.ioi().isy().gdz() != null) : this.hce.ioi().isy().getGUID();
        List list = this.hce.ioi().isz().hfl().ijo();
        for (Object object22 : list) {
            if (!(object22 instanceof dfv)) continue;
            this.hdb = ((dfv)object22).ijd();
        }
        if (!this.hdb) {
            return true;
        }
        if (this.hdc) {
            if (this.hdd == null) {
                return false;
            }
            object = this.hce.ioi().isy().gdz().gav();
            return this.aab(this.hdd, (SFVector3)object);
        }
        object = this.cfe();
        if (object == null) {
            return false;
        }
        object22 = this.hce.ioi().isy().gdz().gav();
        return this.aab((SFVector3)object, (SFVector3)object22);
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axv axv2 = (axv)axn2;
        axv2.afj(this.hdb);
    }

    private boolean aab(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.hcf = null;
        this.hcg = null;
        float f = Math.abs(sFVector32.distanceLength(sFVector3));
        if (f > this.MaxDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        if (f < this.MinDistance) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_CLOSE;
            return false;
        }
        return true;
    }

    private SFVector3 cfe() {
        if (this.hdb) {
            dfv dfv2 = (dfv)((cuu)this.hce.ioi().isy()).hfl().aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (dfv2 == null) {
                return null;
            }
            return dfv2.ijb();
        }
        dfy dfy2 = (dfy)((cuu)this.hce.ioi().isy()).hfl().aab(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        if (dfy2 == null) {
            return null;
        }
        return dfy2.ijh();
    }

    @Override
    public void cef() {
        this.hdc = true;
        this.hdd = this.cfe();
    }

    @Override
    public void ceg() {
        this.hdc = false;
        this.hdd = null;
    }
}

