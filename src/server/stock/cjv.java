// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFVector3;

public class cjv
extends gee {
    private boolean dGX = false;
    private boolean dGY = false;
    private SFVector3 ako = null;

    public cjv() {
        this.kXG = SFConstraintConstants$ConstraintTypes.DISTANCE_TO_WORKSTATION_CONSTRAINT;
    }

    public boolean aex() {
        return this.dGX;
    }

    public void ew(boolean bl2) {
        this.dGX = bl2;
    }

    @Override
    protected boolean o() {
        assert (this.ezX.aty().bWI().bu() != null) : this.ezX.aty().bWI().getGUID();
        if (this.dGY) {
            if (this.ako == null) {
                return false;
            }
            SFVector3 sFVector3 = this.ezX.aty().bWI().bu().getPosition();
            return this.g(this.ako, sFVector3);
        }
        SFVector3 sFVector3 = this.adr();
        if (sFVector3 == null) {
            return false;
        }
        SFVector3 sFVector32 = this.ezX.aty().bWI().bu().getPosition();
        return this.g(sFVector3, sFVector32);
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        cjv cjv2 = (cjv)lfn2;
        cjv2.ew(this.dGX);
    }

    private boolean g(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        this.bG = null;
        this.bH = null;
        float f2 = Math.abs(sFVector32.distanceLength(sFVector3));
        if (f2 > this.MaxDistance) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_FAR_AWAY;
            return false;
        }
        if (f2 < this.MinDistance) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_DISTANCE_TOO_CLOSE;
            return false;
        }
        return true;
    }

    private SFVector3 adr() {
        if (this.dGX) {
            cgf cgf2 = (cgf)((knc)this.ezX.aty().bWI()).KM().c(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (cgf2 == null) {
                return null;
            }
            return cgf2.adr();
        }
        dxg dxg2 = (dxg)((knc)this.ezX.aty().bWI()).KM().c(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
        if (dxg2 == null) {
            return null;
        }
        return dxg2.adr();
    }

    @Override
    public void nz() {
        this.dGY = true;
        this.ako = this.adr();
    }

    @Override
    public void nA() {
        this.dGY = false;
        this.ako = null;
    }
}

