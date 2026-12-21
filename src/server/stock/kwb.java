// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kwb
extends kde {
    private SFGUID cva = null;
    private float dqr = 10.0f;
    private float elM = (float)Math.PI;
    private float iEH = 2.0f;
    private float iEI = 3.0f;
    private float iEJ = 3.0f;
    private float iEK = 0.75f;
    private float iEL = 0.4f;
    private float iEM = 0.3f;
    private float iEN = 0.2f;
    private float iEO = 0.1f;
    private float fYm = 4.0f;
    private float fVI = 0.95f;
    private float fYl = 0.55f;

    public kwb(gcu gcu2) {
        super(gcu2);
        this.cPO = 11;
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

    private void NV() {
        assert (this.bKp() != null);
        hxj hxj2 = (hxj)this.MessageDelegator.ef(3344);
        hxj2.ey(false);
        hxj2.mP(false);
        hxj2.c(this.bKp());
        hxj2.i(this.getGUID());
        hxj2.iEG = 4;
        hxj2.Active = this.Active;
        this.MessageDelegator.a(hxj2);
        if (this.Active) {
            this.bKq();
        } else {
            this.bKr();
        }
    }

    public void jL() {
        assert (null != this.MessageDelegator);
        hxj hxj2 = (hxj)this.MessageDelegator.ef(3344);
        hxj2.V = true;
        hxj2.ey(true);
        assert (this.aBn() != null);
        hxj2.c(this.aBn());
        hxj2.i(this.getGUID());
        hxj2.iEG = 1048449;
        hxj2.dqr = this.dqr;
        hxj2.elM = this.elM;
        hxj2.iEH = this.iEH;
        hxj2.iEI = this.iEI;
        hxj2.iEJ = this.iEJ;
        hxj2.iEK = this.iEK;
        hxj2.iEL = this.iEL;
        hxj2.iEM = this.iEM;
        hxj2.iEN = this.iEN;
        hxj2.iEO = this.iEO;
        hxj2.fYm = this.fYm;
        hxj2.fVI = this.fVI;
        hxj2.fYl = this.fYl;
        this.MessageDelegator.a(hxj2);
        this.cva = hxj2.getGUID();
    }

    @Override
    public void n(SFVector3 sFVector3) {
        if (this.isActive()) {
            assert (null != this.bKp());
            hxj hxj2 = (hxj)this.MessageDelegator.ef(3344);
            hxj2.i(this.getGUID());
            hxj2.c(this.bKp());
            hxj2.elI = false;
            hxj2.elJ = false;
            hxj2.elK = false;
            hxj2.elL = false;
            float f2 = 0.5f;
            if (sFVector3.z < -f2) {
                hxj2.elI = true;
            }
            if (sFVector3.z > f2) {
                hxj2.elJ = true;
            }
            if (sFVector3.x < -f2) {
                hxj2.elK = true;
            }
            if (sFVector3.x > f2) {
                hxj2.elL = true;
            }
            hxj2.iEG = 8 | 0x10 | 0x40 | 0x20;
            this.MessageDelegator.a(hxj2);
        }
    }

    public void aMI() {
        this.nx(false);
        this.bKr();
    }

    public void aMJ() {
        this.nx(false);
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

    public void fV(float f2) {
        this.elM = f2;
    }

    public float aLE() {
        return this.elM;
    }

    public void jA(float f2) {
        this.dqr = f2;
    }

    public float chf() {
        return this.dqr;
    }

    public void jB(float f2) {
        this.iEH = f2;
    }

    public float chg() {
        return this.iEH;
    }

    public void jC(float f2) {
        this.iEI = f2;
    }

    public float chh() {
        return this.iEI;
    }

    public void jD(float f2) {
        this.iEJ = f2;
    }

    public float chi() {
        return this.iEJ;
    }

    public void jE(float f2) {
        this.iEK = f2;
    }

    public float chj() {
        return this.iEK;
    }

    public void jF(float f2) {
        this.iEL = f2;
    }

    public float chk() {
        return this.iEL;
    }

    public void jG(float f2) {
        this.iEM = f2;
    }

    public float chl() {
        return this.iEM;
    }

    public void jH(float f2) {
        this.iEN = f2;
    }

    public float chm() {
        return this.iEN;
    }

    public void jI(float f2) {
        this.iEO = f2;
    }

    public float chn() {
        return this.iEO;
    }

    public void jJ(float f2) {
        this.fYm = f2;
    }

    public float cho() {
        return this.fYm;
    }

    public void fY(float f2) {
        this.fVI = f2;
    }

    public float aML() {
        return this.fVI;
    }

    public void jK(float f2) {
        this.fYl = f2;
    }

    public float chp() {
        return this.fYl;
    }
}

