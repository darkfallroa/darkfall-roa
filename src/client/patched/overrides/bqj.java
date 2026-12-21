// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bqj
extends bqm {
    private SFGUID mfq = null;
    private float cnaw = 1.0f;

    public bqj(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
        this.mfs = 2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.etz().gvu()) {
            return;
        }
        if (!this.mfv && this.mfq == null) {
            this.etd();
        }
        super.doTick(sFGameTime);
    }

    public void setActive(boolean bl) {
        super.setActive(bl);
        if (this.mfv) {
            this.etf();
        }
    }

    public void etd() {
        int n;
        assert (null != this.MessageDelegator);
        mkg mkg2 = (mkg)this.MessageDelegator.aae(3334);
        mkg2.bjk(true);
        mkg2.njs = true;
        mkg2.ahm(this.etw());
        mkg2.blu(this.getGUID());
        mkg2.blof = n = 1 | 0x100 | 0x200 | 0x400 | 0x800 | 0x1000 | 0x2000 | 0x4000 | 0x8000 | 0x10000 | 0x20000 | 0x40000 | 0x80000 | 0x100000 | 0x200000 | 0x400000;
        mkg2.mhj = 2.25f;
        mkg2.mhk = 0.0f;
        mkg2.bloh = 0.15f;
        mkg2.bloi = 2.0f;
        mkg2.bloj = 1.0f;
        mkg2.blok = 1.0f;
        mkg2.blol = 0.3f;
        mkg2.blom = 0.6f;
        mkg2.blon = 1.2f;
        mkg2.bloo = 0.6f;
        mkg2.blop = 0.4f;
        mkg2.bloq = 0.3f;
        mkg2.blor = 0.523599f;
        mkg2.mhv = 0.3f;
        mkg2.cnaw = this.cnaw;
        this.MessageDelegator.aaa((mfr)mkg2);
        this.mfq = mkg2.getGUID();
    }

    private void etf() {
        assert (this.eto() != null);
        mkg mkg2 = (mkg)this.MessageDelegator.aae(3334);
        mkg2.bjk(false);
        mkg2.avf(false);
        mkg2.ahm(this.eto());
        mkg2.blu(this.getGUID());
        mkg2.blof = 4;
        mkg2.Active = this.Active;
        this.MessageDelegator.aaa((mfr)mkg2);
        if (this.Active) {
            this.etp();
        } else {
            this.etq();
        }
    }

    public void bfi(float f) {
        this.cnaw = f;
        if (!this.mfv || this.eto() == null) {
            return;
        }
        mkg mkg2 = (mkg)this.MessageDelegator.aae(3334);
        mkg2.bjk(false);
        mkg2.avf(false);
        mkg2.ahm(this.eto());
        mkg2.blu(this.getGUID());
        mkg2.blof = 0x400000;
        mkg2.cnaw = f;
        this.MessageDelegator.aaa((mfr)mkg2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 5388) {
            smm smm2 = (smm)sFResponseBase;
            if (this.etz() instanceof cyq) {
                ((cyq)this.etz()).bwz(smm2.cxhh);
            }
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    protected void aaa(msm msm2) {
        if (msm2.qvs().equals((Object)this.mfq)) {
            assert (msm2.kph() == 0);
            assert (!this.mfv);
            this.aok(msm2.gau());
            this.mfv = true;
            this.bfi(this.cnaw);
            this.mfq = null;
        } else {
            super.aaa(msm2);
        }
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.cqx() && this.isActive()) {
            assert (null != this.eto());
            mkg mkg2 = (mkg)this.MessageDelegator.aae(3334);
            mkg2.blu(this.getGUID());
            mkg2.ahm(this.eto());
            mkg2.bllj = false;
            mkg2.bllk = false;
            mkg2.bllm = false;
            mkg2.blll = false;
            float f = 0.5f;
            if (sFVector3.z < -f) {
                mkg2.bllj = true;
            }
            if (sFVector3.z > f) {
                mkg2.bllk = true;
            }
            if (sFVector3.x < -f) {
                mkg2.bllm = true;
            }
            if (sFVector3.x > f) {
                mkg2.blll = true;
            }
            mkg2.blof = 8 | 0x10 | 0x40 | 0x20;
            this.MessageDelegator.aaa((mfr)mkg2);
        } else {
            nhv.aav((int)0, (String)"notifyDirectionVectorChanged", (String)"controller not ready!");
        }
    }

    public void etv() {
        if (this.cqx() && this.isActive()) {
            mkg mkg2 = (mkg)this.MessageDelegator.aae(3334);
            mkg2.blof = 128;
            mkg2.blu(this.getGUID());
            mkg2.ahm(this.eto());
            mkg2.blog = true;
            this.MessageDelegator.aaa((mfr)mkg2);
        } else {
            nhv.aav((int)0, (String)"notifyJumpSkillTriggered : ", (String)"controller not ready!");
        }
    }
}

