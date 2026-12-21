// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bqo
extends bqm {
    private SFGUID mfq = null;
    private float mhj = 10.0f;
    private float mhk = (float)Math.PI;
    private float mhl = 2.0f;
    private float mhm = 3.0f;
    private float mhn = 3.0f;
    private float mho = 0.75f;
    private float mhp = 0.4f;
    private float mhq = 0.3f;
    private float mhr = 0.2f;
    private float mhs = 0.1f;
    private float mht = 4.0f;
    private float hyz = 0.95f;
    private float mhu = 0.55f;
    private float mhv = 0.0f;

    public bqo(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
        this.mfs = 11;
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
        if (!bl && this.mfv && this.eto() != null) {
            mkt mkt2 = (mkt)this.MessageDelegator.aae(3344);
            mkt2.blu(this.getGUID());
            mkt2.ahm(this.eto());
            mkt2.blvg = 2;
            this.MessageDelegator.aaa(mkt2);
            this.mfv = false;
            this.aok(null);
            this.mfq = null;
        } else if (this.mfv) {
            this.etf();
        }
    }

    private void etf() {
        assert (this.eto() != null);
        mkt mkt2 = (mkt)this.MessageDelegator.aae(3344);
        mkt2.bjk(false);
        mkt2.avf(false);
        mkt2.ahm(this.eto());
        mkt2.blu(this.getGUID());
        mkt2.blvg = 4;
        mkt2.Active = this.Active;
        this.MessageDelegator.aaa(mkt2);
        if (this.Active) {
            this.etp();
        } else {
            this.etq();
        }
    }

    public void etd() {
        assert (null != this.MessageDelegator);
        mkt mkt2 = (mkt)this.MessageDelegator.aae(3344);
        mkt2.njs = true;
        mkt2.bjk(true);
        assert (this.etw() != null);
        mkt2.ahm(this.etw());
        mkt2.blu(this.getGUID());
        mkt2.blvg = 0x1FFF81;
        mkt2.mhj = this.mhj;
        mkt2.mhk = this.mhk;
        mkt2.bloo = this.mhl;
        mkt2.blop = this.mhm;
        mkt2.mhn = this.mhn;
        mkt2.mho = this.mho;
        mkt2.mhp = this.mhp;
        mkt2.mhq = this.mhq;
        mkt2.mhr = this.mhr;
        mkt2.mhs = this.mhs;
        mkt2.mht = this.mht;
        mkt2.blvh = this.hyz;
        mkt2.blvi = this.mhu;
        mkt2.mhv = this.mhv;
        this.MessageDelegator.aaa(mkt2);
        this.mfq = mkt2.getGUID();
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.isActive()) {
            assert (null != this.eto());
            mkt mkt2 = (mkt)this.MessageDelegator.aae(3344);
            mkt2.blu(this.getGUID());
            mkt2.ahm(this.eto());
            mkt2.bllj = false;
            mkt2.bllk = false;
            mkt2.bllm = false;
            mkt2.blll = false;
            float f = 0.5f;
            if (sFVector3.z < -f) {
                mkt2.bllj = true;
            }
            if (sFVector3.z > f) {
                mkt2.bllk = true;
            }
            if (sFVector3.x < -f) {
                mkt2.bllm = true;
            }
            if (sFVector3.x > f) {
                mkt2.blll = true;
            }
            mkt2.blvg = 8 | 0x10 | 0x40 | 0x20;
            this.MessageDelegator.aaa(mkt2);
        }
    }

    public void eth() {
        this.ajd(false);
        this.etq();
    }

    public void eti() {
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
            if (this.Active) {
                this.etf();
            }
        } else {
            super.aaa(msm2);
        }
    }

    public void agd(float f) {
        this.mhk = f;
    }

    public float eub() {
        return this.mhk;
    }

    public void age(float f) {
        this.mhj = f;
    }

    public float euc() {
        return this.mhj;
    }

    public void agf(float f) {
        this.mhl = f;
    }

    public float eud() {
        return this.mhl;
    }

    public void agg(float f) {
        this.mhm = f;
    }

    public float eue() {
        return this.mhm;
    }

    public void agh(float f) {
        this.mhn = f;
    }

    public float euf() {
        return this.mhn;
    }

    public void agi(float f) {
        this.mho = f;
    }

    public float eug() {
        return this.mho;
    }

    public void agj(float f) {
        this.mhp = f;
    }

    public float euh() {
        return this.mhp;
    }

    public void agk(float f) {
        this.mhq = f;
    }

    public float eui() {
        return this.mhq;
    }

    public void agl(float f) {
        this.mhr = f;
    }

    public float euj() {
        return this.mhr;
    }

    public void agm(float f) {
        this.mhs = f;
    }

    public float euk() {
        return this.mhs;
    }

    public void agn(float f) {
        this.mht = f;
    }

    public float eul() {
        return this.mht;
    }

    public void adt(float f) {
        this.hyz = f;
    }

    public float cpj() {
        return this.hyz;
    }

    public void ago(float f) {
        this.mhu = f;
    }

    public float eum() {
        return this.mhu;
    }

    public void agp(float f) {
        this.mhv = f;
    }

    public float eun() {
        return this.mhv;
    }
}

