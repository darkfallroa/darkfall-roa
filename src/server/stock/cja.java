// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cja
extends kde {
    private SFGUID cva = null;

    public cja(gcu gcu2) {
        super(gcu2);
        this.cPO = 2;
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
        int n2;
        assert (null != this.MessageDelegator);
        dba dba2 = (dba)this.MessageDelegator.ef(3334);
        dba2.ey(true);
        dba2.V = true;
        dba2.c(this.aBn());
        dba2.i(this.getGUID());
        dba2.elH = n2 = 1 | 0x100 | 0x200 | 0x400 | 0x800 | 0x1000 | 0x2000 | 0x4000 | 0x8000 | 0x10000 | 0x20000 | 0x40000 | 0x80000 | 0x100000 | 0x200000;
        dba2.dqr = 2.25f;
        dba2.elM = 0.0f;
        dba2.elN = 0.15f;
        dba2.elO = 2.0f;
        dba2.elP = 1.0f;
        dba2.elQ = 1.0f;
        dba2.elR = 0.3f;
        dba2.elS = 0.6f;
        dba2.elT = 1.2f;
        dba2.elU = 0.6f;
        dba2.elV = 0.4f;
        dba2.elW = 0.3f;
        dba2.elX = 0.523599f;
        dba2.elY = 0.3f;
        this.MessageDelegator.a(dba2);
        this.cva = dba2.getGUID();
    }

    private void NV() {
        assert (this.bKp() != null);
        dba dba2 = (dba)this.MessageDelegator.ef(3334);
        dba2.ey(false);
        dba2.mP(false);
        dba2.c(this.bKp());
        dba2.i(this.getGUID());
        dba2.elH = 4;
        dba2.Active = this.Active;
        this.MessageDelegator.a(dba2);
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
            dba dba2 = (dba)this.MessageDelegator.ef(3334);
            dba2.i(this.getGUID());
            dba2.c(this.bKp());
            dba2.elI = false;
            dba2.elJ = false;
            dba2.elK = false;
            dba2.elL = false;
            float f2 = 0.5f;
            if (sFVector3.z < -f2) {
                dba2.elI = true;
            }
            if (sFVector3.z > f2) {
                dba2.elJ = true;
            }
            if (sFVector3.x < -f2) {
                dba2.elK = true;
            }
            if (sFVector3.x > f2) {
                dba2.elL = true;
            }
            dba2.elH = 8 | 0x10 | 0x40 | 0x20;
            this.MessageDelegator.a(dba2);
        } else {
            dkh.c(0, "notifyDirectionVectorChanged", "controller not ready!");
        }
    }

    public void jg() {
        if (this.px() && this.isActive()) {
            dba dba2 = (dba)this.MessageDelegator.ef(3334);
            dba2.elH = 128;
            dba2.i(this.getGUID());
            dba2.c(this.bKp());
            dba2.amE = true;
            this.MessageDelegator.a(dba2);
        } else {
            dkh.c(0, "notifyJumpSkillTriggered : ", "controller not ready!");
        }
    }
}

