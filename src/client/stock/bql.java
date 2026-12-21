// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bql
extends bqm {
    private SFGUID mfq = null;

    public bql(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
        this.mfs = 10;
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

    @Override
    public void setActive(boolean bl) {
        super.setActive(bl);
        if (this.mfv) {
            this.etf();
        }
    }

    public void etd() {
        assert (null != this.MessageDelegator);
        mkl mkl2 = (mkl)this.MessageDelegator.aae(3342);
        mkl2.bjk(true);
        mkl2.njs = true;
        mkl2.ahm(this.etw());
        mkl2.blu(this.getGUID());
        mkl2.blrn = 1 | 0x200 | 0x400 | 0x800 | 0x1000 | 0x2000 | 0x4000 | 0x8000 | 0x10000 | 0x20000 | 0x40000;
        mkl2.blrs = 1.0995574f;
        mkl2.blrt = 10.0f;
        mkl2.blru = 1.0f;
        mkl2.blrv = 1.0f;
        mkl2.blrw = 3.0f;
        mkl2.blrx = 8.0f;
        mkl2.hyw = 1.0471976f;
        mkl2.blry = 4.0f;
        mkl2.blrz = 15.0f;
        mkl2.blsa = this.etz() != null ? SFSkillConstants.bxo(this.etz().getResourceType()) : 3.0f;
        this.MessageDelegator.aaa(mkl2);
        this.mfq = mkl2.getGUID();
    }

    private void etf() {
        assert (this.eto() != null);
        mkl mkl2 = (mkl)this.MessageDelegator.aae(3342);
        mkl2.bjk(false);
        mkl2.avf(false);
        mkl2.ahm(this.eto());
        mkl2.blu(this.getGUID());
        mkl2.blrn = 4;
        mkl2.Active = this.Active;
        this.MessageDelegator.aaa(mkl2);
        if (this.Active) {
            this.etp();
        } else {
            this.etq();
        }
    }

    @Override
    protected void aaa(msm msm2) {
        if (msm2.qvs().equals(this.mfq)) {
            assert (msm2.kph() == 0);
            assert (!this.mfv);
            this.aok(msm2.gau());
            this.mfv = true;
            this.mfq = null;
        } else {
            super.aaa(msm2);
        }
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.cqx() && this.isActive()) {
            assert (null != this.eto());
            mkl mkl2 = (mkl)this.MessageDelegator.aae(3342);
            mkl2.blu(this.getGUID());
            mkl2.ahm(this.eto());
            mkl2.blrp = false;
            mkl2.blro = false;
            mkl2.blrq = false;
            mkl2.blrr = false;
            mkl2.blog = false;
            float f = 0.5f;
            if (sFVector3.x < -f) {
                mkl2.blrr = true;
            }
            if (sFVector3.x > f) {
                mkl2.blrq = true;
            }
            if (sFVector3.y > f) {
                mkl2.blog = true;
            }
            if (sFVector3.z < f) {
                mkl2.blro = true;
            }
            if (sFVector3.z > -f) {
                mkl2.blrp = true;
            }
            mkl2.blrn = 0x10 | 0x20 | 0x40 | 0x80 | 0x100;
            this.MessageDelegator.aaa(mkl2);
        } else {
            nhv.aav(0, "SFMountSwimObjectController", "notifyDirectionVectorChanged() Controller not ready!");
        }
    }

    public void etv() {
        nhv.aav(0, "SFMountSwimObjectController", "notifyJumpSkillTriggered() DUDE! You can't jump while swimming");
    }
}

