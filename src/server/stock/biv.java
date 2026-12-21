// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class biv
extends kde {
    private SFGUID cva = null;

    public biv(gcu gcu2) {
        super(gcu2);
        this.cPO = 10;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bXg().isServerObject()) {
            return;
        }
        if (!this.jib && this.cva == null) {
            this.jL();
        }
        super.doTick(sFGameTime);
    }

    @Override
    public void setActive(boolean bl2) {
        super.setActive(bl2);
        if (this.jib) {
            this.NV();
        }
    }

    public void jL() {
        assert (null != this.MessageDelegator);
        aeb aeb2 = (aeb)this.MessageDelegator.ef(3342);
        aeb2.ey(true);
        aeb2.V = true;
        aeb2.c(this.aBn());
        aeb2.i(this.getGUID());
        aeb2.amD = 1 | 0x200 | 0x400 | 0x800 | 0x1000 | 0x2000 | 0x4000 | 0x8000 | 0x10000 | 0x20000 | 0x40000;
        aeb2.qc = 1.0995574f;
        aeb2.qd = 10.0f;
        aeb2.qe = 1.0f;
        aeb2.qf = 1.0f;
        aeb2.qi = 3.0f;
        aeb2.qj = 8.0f;
        aeb2.amF = 1.0471976f;
        aeb2.qg = 4.0f;
        aeb2.qh = 15.0f;
        aeb2.amG = this.bXg() != null ? arc.ft(this.bXg().br()) : 3.0f;
        this.MessageDelegator.a(aeb2);
        this.cva = aeb2.getGUID();
    }

    private void NV() {
        assert (this.bKp() != null);
        aeb aeb2 = (aeb)this.MessageDelegator.ef(3342);
        aeb2.ey(false);
        aeb2.mP(false);
        aeb2.c(this.bKp());
        aeb2.i(this.getGUID());
        aeb2.amD = 4;
        aeb2.Active = this.Active;
        this.MessageDelegator.a(aeb2);
        if (this.Active) {
            this.bKq();
        } else {
            this.bKr();
        }
    }

    @Override
    protected void a(cdg cdg2) {
        if (cdg2.gJ().equals(this.cva)) {
            assert (cdg2.getResult() == 0);
            assert (!this.jib);
            this.ko(cdg2.Jr());
            this.jib = true;
            this.cva = null;
        } else {
            super.a(cdg2);
        }
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.px() && this.isActive()) {
            assert (null != this.bKp());
            aeb aeb2 = (aeb)this.MessageDelegator.ef(3342);
            aeb2.i(this.getGUID());
            aeb2.c(this.bKp());
            aeb2.pX = false;
            aeb2.pW = false;
            aeb2.pY = false;
            aeb2.pZ = false;
            aeb2.amE = false;
            float f2 = 0.5f;
            if (sFVector3.x < -f2) {
                aeb2.pZ = true;
            }
            if (sFVector3.x > f2) {
                aeb2.pY = true;
            }
            if (sFVector3.y > f2) {
                aeb2.amE = true;
            }
            if (sFVector3.z < f2) {
                aeb2.pW = true;
            }
            if (sFVector3.z > -f2) {
                aeb2.pX = true;
            }
            aeb2.amD = 0x10 | 0x20 | 0x40 | 0x80 | 0x100;
            this.MessageDelegator.a(aeb2);
        } else {
            dkh.c(0, "SFMountSwimObjectController", "notifyDirectionVectorChanged() Controller not ready!");
        }
    }

    public void jg() {
        dkh.c(0, "SFMountSwimObjectController", "notifyJumpSkillTriggered() DUDE! You can't jump while swimming");
    }
}

