// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cky
extends ckw {
    private SFGUID pwq = null;
    private int gsk = 0;
    private int hjo = 0;
    private float SkillLevel = 0.0f;
    private SFVector3 SourcePosition = null;
    private SFGUID TargetObjectGUID = null;
    private SFGUID pwr = null;
    private SFGUID njt = null;
    private SFVector3 TargetPosition = null;
    private SFSkillConstants$HitLocationTypes njz = null;
    private int TargetResourceType = 0;
    private boolean cnmx = true;

    public cky() {
        super(true);
    }

    public void avl(SFGUID sFGUID) {
        this.pwq = sFGUID;
    }

    public int cby() {
        return this.gsk;
    }

    public void amm(int n) {
        this.gsk = n;
    }

    public void apa(int n) {
        this.hjo = n;
    }

    public void abx(float f) {
        this.SkillLevel = f;
    }

    public SFVector3 fuw() {
        return this.TargetPosition;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.pwj != null);
        if (this.pwj.ghi()) {
            this.avk(null);
        } else {
            this.createVelocityAutoTimer(null);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gdw gdw2) {
        assert (gdw2 != null);
        this.TargetObjectGUID = gdw2.nla == null ? net.bpgj : gdw2.nla;
        this.bex(2);
        this.selfDestruct();
    }

    private void aac(gxy gxy2) {
        nhv.aav(5, "SFMissileObjectServer", "handleSystemMessageSendErrorMessage() A message was not received.");
        this.bex(3);
        this.selfDestruct();
    }

    private boolean wxf() {
        SFVector3 sFVector3;
        if (this.cnmv == null || this.TargetPosition == null) {
            return false;
        }
        SFVector3 sFVector32 = sFVector3 = this.cnmu ? rmz.abc(this.cnmv, this.TargetPosition) : rmz.abd(this.cnmv, this.TargetPosition);
        if (sFVector3 == null) {
            return false;
        }
        this.TargetPosition = sFVector3;
        rmz.aac(this.MessageDelegator, this.GUID, sFVector3);
        this.bex(3);
        this.bew(2);
        this.selfDestruct();
        return true;
    }

    @Override
    protected void aaa(mty mty2) {
        assert (this.pwq != null);
        assert (this.pwj.ghi());
        if (mty2.rqa()) {
            this.SourcePosition = mty2.fuv();
            this.pwr = mty2.bsf();
            this.njt = mty2.hlg();
            this.TargetPosition = mty2.getPosition();
            this.TargetResourceType = mty2.getResourceType();
            this.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(mty2.rpz());
            if (this.wxf()) {
                return;
            }
            if (SFDarkfallConfig.sah() && this.njt != null && this.njt.getNodeID() != 3 && !this.njt.equals(net.boys)) {
                this.njt = net.acu(this.njt, 3);
            }
            if (this.njt.equals(net.boys)) {
                this.TargetObjectGUID = net.bpgj;
                this.njt = this.pwr;
                this.bex(2);
                this.bew(1);
                this.selfDestruct();
            } else {
                this.bew(1);
                if (!this.cnmx) {
                    this.bex(2);
                    this.selfDestruct();
                    return;
                }
                this.avm(this.njt);
            }
            return;
        }
        if (mty2.rqb()) {
            if (this.TargetPosition != null) {
                return;
            }
            this.TargetPosition = mty2.getPosition();
            this.bex(3);
            this.bew(2);
            if (this.cnmw != null) {
                rmz.aac(this.MessageDelegator, this.GUID, this.cnmw);
            }
        } else {
            nhv.aav(5, "SFMissileObjectServer", "handlePhysicsVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
            this.bex(3);
        }
        this.selfDestruct();
    }

    @Override
    protected void aaa(mtz mtz2) {
        if (mtz2.kph() != 0) {
            nhv.aav(5, "SFMissileObjectServer", "handleTimerResponse() AutoTimer could not be created: " + mtz2.kph());
            this.bex(1);
            this.selfDestruct();
            return;
        }
        this.pwi = mtz2.gau();
    }

    @Override
    protected void aaa(mua mua2) {
        assert (this.pwq != null);
        assert (!this.pwj.ghi());
        if (mua2.rqa()) {
            this.SourcePosition = mua2.fuv();
            this.pwr = mua2.bsf();
            this.njt = mua2.hlg();
            this.TargetPosition = mua2.getPosition();
            this.TargetResourceType = mua2.getResourceType();
            this.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(mua2.rpz());
            if (this.wxf()) {
                return;
            }
            if (mua2.hlg().equals(net.boys)) {
                // empty if block
            }
            if (SFDarkfallConfig.sah() && this.njt != null && this.njt.getNodeID() != 3 && !this.njt.equals(net.boys)) {
                this.njt = net.acu(this.njt, 3);
            }
            if (this.njt.equals(net.boys)) {
                this.TargetObjectGUID = net.bpgj;
                this.njt = this.pwr;
                this.bex(2);
                this.bew(1);
                this.selfDestruct();
            } else {
                this.bew(1);
                if (!this.cnmx) {
                    this.bex(2);
                    this.selfDestruct();
                    return;
                }
                this.avm(this.njt);
            }
            return;
        }
        if (mua2.rqb()) {
            if (this.TargetPosition != null) {
                return;
            }
            this.TargetPosition = mua2.getPosition();
            this.bex(3);
            this.bew(2);
            if (this.cnmw != null) {
                rmz.aac(this.MessageDelegator, this.GUID, this.cnmw);
            }
        } else {
            nhv.aav(5, "SFMissileObjectServer", "handleVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
            this.bex(3);
        }
        this.selfDestruct();
    }

    public void bwt(boolean bl) {
        this.cnmx = bl;
    }

    private void bex(int n) {
        assert (this.pwq != null);
        gbc gbc2 = (gbc)this.MessageDelegator.aap(14081, this.GUID, this.pwq);
        gbc2.agbd = n;
        gbc2.gsl = this.ghu();
        gbc2.hjo = this.hjo;
        switch (n) {
            case 1: 
            case 3: {
                break;
            }
            case 2: {
                gbc2.SourcePosition = this.SourcePosition;
                gbc2.nla = this.TargetObjectGUID;
                gbc2.dho = this.njt;
                gbc2.ResourceType = this.TargetResourceType;
                gbc2.TargetPosition = this.TargetPosition;
                gbc2.SkillLevel = this.SkillLevel;
                gbc2.aaa(this.njz);
                break;
            }
            default: {
                nhv.aav(5, "SFMissileObjectServer", "sendMissileNotificationMessage() Invalid notificationtype provided: " + n);
                return;
            }
        }
        this.MessageDelegator.abd(gbc2);
    }

    private void avm(SFGUID sFGUID) {
        assert (sFGUID != null);
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, sFGUID);
        gdv2.aiwq = 1;
        gdv2.acom = true;
        this.MessageDelegator.abd(gdv2);
    }
}

