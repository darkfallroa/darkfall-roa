// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bqf
extends bqm {
    private SFGUID mfq = null;
    private float hyw = 0.4f;
    private float hyx = 1.0f;
    private float hyy = 1.0f;
    private float hyz = 0.75f;
    private float hza = 0.35f;
    private float hzb = 0.0f;
    private int ChangeFlags = 0;

    public bqf(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
        this.mfs = 4;
        this.MaxVelocity = 3.5f;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.etz().gvu()) {
            return;
        }
        if (!this.mfv && this.mfq == null) {
            nhv.aav(0, "SFBoatController", "doTick() Creating controller in engine");
            this.etd();
        } else {
            this.etg();
        }
        super.doTick(sFGameTime);
    }

    @Override
    public void setActive(boolean bl) {
        super.setActive(bl);
        if (this.mfv) {
            this.etf();
        }
    }

    private void etf() {
        assert (this.eto() != null);
        mkc mkc2 = (mkc)this.MessageDelegator.aae(3337);
        mkc2.bjk(false);
        mkc2.avf(false);
        mkc2.ahm(this.eto());
        mkc2.blu(this.getGUID());
        mkc2.blli = 4;
        mkc2.Active = this.Active;
        this.MessageDelegator.aaa(mkc2);
        if (this.Active) {
            this.etp();
        } else {
            this.etq();
        }
    }

    public void etd() {
        assert (null != this.MessageDelegator);
        nhv.aav(0, "SFBoatController", "createControllerInEngine() Creating BoatController in Engine!");
        mkc mkc2 = (mkc)this.MessageDelegator.aae(3337);
        mkc2.njs = true;
        mkc2.bjk(true);
        assert (this.etw() != null);
        mkc2.ahm(this.etw());
        mkc2.blu(this.getGUID());
        mkc2.blli = 59265;
        mkc2.hyw = this.hyw;
        mkc2.hyx = this.hyx;
        mkc2.blln = this.MaxVelocity;
        mkc2.bllo = this.hyy;
        mkc2.hyz = this.hyz;
        mkc2.mhu = this.hza;
        mkc2.hzb = this.hzb;
        this.MessageDelegator.aaa(mkc2);
        this.mfq = mkc2.getGUID();
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.isActive()) {
            assert (null != this.eto());
            mkc mkc2 = (mkc)this.MessageDelegator.aae(3337);
            mkc2.blu(this.getGUID());
            mkc2.ahm(this.eto());
            mkc2.bllj = false;
            mkc2.bllk = false;
            mkc2.bllm = false;
            mkc2.blll = false;
            float f = 0.5f;
            if (sFVector3.z > -f) {
                mkc2.bllj = true;
            }
            if (sFVector3.z < f) {
                mkc2.bllk = true;
            }
            if (sFVector3.x > -f) {
                mkc2.bllm = true;
            }
            if (sFVector3.x < f) {
                mkc2.blll = true;
            }
            mkc2.blli = 8 | 0x10 | 0x20 | 0x40;
            this.MessageDelegator.aaa(mkc2);
        } else {
            nhv.aav(0, "SFBoatController", "notifyDirectionVectorChanged() CONTROLLER NOT ACTIVE!");
        }
    }

    private void etg() {
        if (this.ChangeFlags == 0) {
            return;
        }
        if (this.isActive() && this.eto() != null) {
            mkc mkc2 = (mkc)this.MessageDelegator.aae(3337);
            mkc2.blu(this.getGUID());
            mkc2.ahm(this.eto());
            mkc2.blli = this.ChangeFlags;
            mkc2.hyw = this.hyw;
            mkc2.hyx = this.hyx;
            mkc2.blln = this.MaxVelocity;
            mkc2.bllo = this.hyy;
            mkc2.hyz = this.hyz;
            mkc2.mhu = this.hza;
            mkc2.hzb = this.hzb;
            this.MessageDelegator.aaa(mkc2);
            this.ChangeFlags = 0;
        }
    }

    public void ete() {
        if (!this.mfv || this.eto() == null) {
            return;
        }
        mkc mkc2 = (mkc)this.MessageDelegator.aae(3337);
        mkc2.blu(this.getGUID());
        mkc2.ahm(this.eto());
        mkc2.blli = 2;
        this.MessageDelegator.aaa(mkc2);
        nhv.aav(0, "SFBoatController", "removeControllerInEngine() Deleting BoatController in Engine!");
        this.mfv = false;
        this.aok(null);
        this.mfq = null;
        this.ajd(false);
    }

    public void eth() {
        this.ajd(false);
        this.etq();
    }

    public void eti() {
        nhv.aav(0, "SFBoatController", "notifyWorldObjectRemoved() BOATY BOATY SLINGSLING");
        this.ajd(false);
    }

    @Override
    protected void aaa(msm msm2) {
        if (msm2.qvs().equals(this.mfq)) {
            assert (msm2.kph() == 0);
            assert (!this.mfv);
            this.aok(msm2.gau());
            this.mfv = true;
            this.mfq = null;
            nhv.aav(0, "SFBoatController", "handlePhysicsResponse() Controller Created");
        } else {
            super.aaa(msm2);
        }
    }

    public float cph() {
        return this.hyw;
    }

    public void adr(float f) {
        this.hyw = f;
    }

    public float cpi() {
        return this.hyx;
    }

    public void ads(float f) {
        this.hyx = f;
    }

    public float cpj() {
        return this.hyz;
    }

    public void adt(float f) {
        this.hyz = f;
    }

    public float cpk() {
        return this.hza;
    }

    public void adu(float f) {
        this.hza = f;
    }

    public float cpl() {
        return this.hzb;
    }

    public void adv(float f) {
        this.hzb = f;
    }

    public float cpu() {
        return this.hyy;
    }

    public void aea(float f) {
        this.hyy = f;
        this.ChangeFlags |= 0x400;
    }

    @Override
    public void setMaxVelocity(float f) {
        super.setMaxVelocity(f);
        this.ChangeFlags |= 0x200;
    }
}

