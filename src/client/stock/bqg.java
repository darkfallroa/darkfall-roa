// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class bqg
extends cgf {
    private final int mfs;
    private final css mft;
    private boolean mfu = false;
    private boolean mfv = false;
    private boolean mfw = false;
    protected boolean ilc = false;
    private SFGUID mfx = null;
    private SFGUID mfy = null;
    private SFGUID mfz = null;
    protected SFVector3 cyx = null;
    protected float MaxVelocity = 0.0f;

    public bqg(int n, css css2) {
        assert (n > 0);
        assert (css2 != null);
        this.mfs = n;
        this.mft = css2;
    }

    public final int etj() {
        return this.mfs;
    }

    public final css etk() {
        return this.mft;
    }

    public final boolean etl() {
        return this.mfu;
    }

    public final boolean etm() {
        return this.mfv;
    }

    public final boolean etn() {
        return this.ilc;
    }

    public final void aoj(SFGUID sFGUID) {
        this.mfy = sFGUID;
    }

    public final SFGUID eto() {
        return this.mfz;
    }

    public final void aok(SFGUID sFGUID) {
        this.mfz = sFGUID;
    }

    public final void etp() {
        assert (!this.mft.gvu());
        assert (this.mfx == null);
        assert (this.mfz != null);
        SFGUID sFGUID = this.ets();
        assert (sFGUID != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(8);
        mkj2.bjk(true);
        mkj2.blu(this.GUID);
        mkj2.ahm(sFGUID);
        mkj2.bmh(this.eto());
        this.MessageDelegator.aaa(mkj2);
        this.mfx = mkj2.getGUID();
    }

    public abstract void etd();

    public final void etq() {
        assert (!this.mft.gvu());
    }

    public final String etr() {
        return bqh.axe(this.mfs);
    }

    public final SFGUID ets() {
        assert (this.mft != null);
        if (this.mft.gdz() == null) {
            return null;
        }
        return this.mft.gdz().gau();
    }

    public final boolean ett() {
        if (this.ets() == null) {
            return false;
        }
        if (this.mfz == null) {
            return false;
        }
        return this.mft.gdz().isReadyToRun();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5376: {
                this.aab((msm)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public abstract void ete();

    protected final void aab(msm msm2) {
        if (msm2.qvs().equals(this.mfx)) {
            if (msm2.kph() != 0) {
                nhv.aav(5, "SFController", "handlePhysicsResponse() Attaching controller failed: " + msm2.kph());
                nhv.aav(5, "SFController", "handlePhysicsResponse() Controller='" + this.etr() + "'");
                this.mfx = null;
                return;
            }
            if (this.mfw) {
                this.mfx = null;
                this.mfw = false;
                return;
            }
            this.mfx = null;
            this.mfu = true;
            this.ilc = true;
            float f = this.mft.hah().gow();
            boolean bl = this.mft.hah().goy().gof();
            this.aab(f, bl);
            if (this.mft instanceof cuv) {
                ((cuv)this.mft).hgg();
            }
        } else if (msm2.qvs().equals(this.mfy)) {
            assert (!this.mfv);
            assert (msm2.kph() == 0);
            this.mfz = msm2.gau();
            this.mfy = null;
            this.mfv = true;
        } else {
            nhv.aav(5, "SFController", "handlePhysicsResponse() Unknown requestGUID received: " + String.valueOf(msm2.qvs()));
            nhv.aav(5, "SFController", "handlePhysicsResponse() '" + this.etr() + "'");
            nhv.aav(0, "SFController", "handlePhysicsResponse() GUID=" + String.valueOf(this.GUID) + " EngineControllerGUID=" + String.valueOf(this.mfz));
        }
    }

    public void acx(SFVector3 sFVector3) {
        nhv.aav(5, "SFController", "notifyDirectionVectorChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void etu() {
        nhv.aav(5, "SFController", "notifyDoubleJumpTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void aaa(nfj[] nfjArray) {
        nhv.aav(5, "SFController", "notifyFlyingStatesChanged() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void acw(SFVector3 sFVector3) {
        nhv.aav(5, "SFController", "notifyImpulse() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public void etv() {
        nhv.aav(5, "SFController", "notifyJumpSkillTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public final void aab(float f, boolean bl) {
        this.MaxVelocity = f;
        if (!this.ilc) {
            return;
        }
        SFGUID sFGUID = this.ets();
        assert (sFGUID != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blqk = 2;
        mkj2.afs = this.GUID;
        mkj2.eer = sFGUID;
        mkj2.blql = this.MaxVelocity;
        this.MessageDelegator.aaa(mkj2);
    }

    public void axd(int n) {
        nhv.aav(5, "SFController", "notifySideStepTriggered() Nothing done in superclass of " + this.getClass().getName());
        assert (false);
    }

    public final void acy(SFVector3 sFVector3) {
        this.cyx = sFVector3;
    }
}

