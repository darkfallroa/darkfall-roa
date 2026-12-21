// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bqm
extends cgf {
    protected int mfs = 0;
    private boolean mhc = false;
    private SFPhysicalObject mhd = null;
    private SFGUID mfz = null;
    private boolean mfu = false;
    private SFGUID mhe = null;
    protected boolean mfv = false;
    protected float MaxVelocity = 0.0f;

    public bqm(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        this.mhd = sFPhysicalObject;
        this.Active = false;
    }

    public void aaj(SFVector3 sFVector3, nir nir2) {
    }

    public SFGUID etw() {
        assert (null != this.mhd);
        if (null == this.mhd.gdz()) {
            return null;
        }
        return this.mhd.gdz().gau();
    }

    protected boolean etm() {
        return this.mfv;
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5376: {
                this.aaa((msm)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void acx(SFVector3 sFVector3) {
        assert (false);
    }

    public void acw(SFVector3 sFVector3) {
    }

    public void etp() {
        assert (!this.mhd.gvu());
        assert (this.etw() != null);
        assert (this.eto() != null);
        mkj mkj2 = (mkj)this.mhd.getMessageDelegator().aae(3329);
        mkj2.drg(8);
        mkj2.bjk(true);
        mkj2.blu(this.getGUID());
        mkj2.ahm(this.etw());
        mkj2.bmh(this.eto());
        this.mhd.getMessageDelegator().aaa((mfr)mkj2);
        this.mhe = mkj2.getGUID();
    }

    public void etq() {
        assert (!this.mhd.gvu());
        assert (this.etw() != null);
        assert (this.eto() != null);
    }

    protected void aaa(msm msm2) {
        if (msm2.qvs().equals((Object)this.mhe)) {
            assert (msm2.kph() == 0);
            this.mhe = null;
            this.mfu = true;
            this.mhc = true;
        } else {
            nhv.aav((int)5, (String)"SFObjectController", (String)("handlePhysicsResponse() Unknown requestGUID received. This is probably because it was done in several steps: " + String.valueOf(msm2.qvs())));
            nhv.aav((int)5, (String)"SFObjectController", (String)("handlePhysicsResponse() " + ((Object)((Object)this)).getClass().getSimpleName()));
        }
    }

    public void agb(float f) {
        this.MaxVelocity = f;
        if (this.cqx()) {
            assert (null != this.etw());
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.drg(2);
            mkj2.blu(this.getGUID());
            mkj2.ahm(this.etw());
            mkj2.awy(this.MaxVelocity);
            this.MessageDelegator.aaa((mfr)mkj2);
        } else {
            nhv.aav((int)0, (String)"notifyMaxVelocityChanged", (String)"controller not ready!");
        }
    }

    public final int etx() {
        return this.mfs;
    }

    public final String ety() {
        return bqh.axe((int)this.mfs);
    }

    public void doTick(SFGameTime sFGameTime) {
    }

    public boolean cqx() {
        return this.mhc;
    }

    public void ajd(boolean bl) {
        this.mhc = bl;
    }

    public SFPhysicalObject etz() {
        return this.mhd;
    }

    public void aaf(SFPhysicalObject sFPhysicalObject) {
        this.mhd = sFPhysicalObject;
    }

    public boolean etl() {
        return this.mfu;
    }

    public void aje(boolean bl) {
        this.mfu = bl;
    }

    public SFGUID eto() {
        return this.mfz;
    }

    public void aok(SFGUID sFGUID) {
        this.mfz = sFGUID;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }
}

