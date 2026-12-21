// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ddg
extends yc {
    private SFGUID eoJ = null;
    private int dTC = 0;
    private int hQ = 0;
    private float SkillLevel = 0.0f;
    private SFVector3 SourcePosition = null;
    private SFGUID TargetObjectGUID = null;
    private SFGUID eoK = null;
    private SFGUID IU = null;
    private SFVector3 TargetPosition = null;
    private SFSkillConstants.HitLocationTypes IV = null;
    private int TargetResourceType = 0;

    public ddg() {
        super(true);
    }

    public void fj(SFGUID sFGUID) {
        this.eoJ = sFGUID;
    }

    public int aiP() {
        return this.dTC;
    }

    public void mg(int n) {
        this.dTC = n;
    }

    public void lR(int n) {
        this.hQ = n;
    }

    public void cq(float f) {
        this.SkillLevel = f;
    }

    public SFVector3 getTargetPosition() {
        return this.TargetPosition;
    }

    public void initialize() {
        super.initialize();
        assert (this.XF != null);
        if (this.XF.At()) {
            this.ax(null);
        } else {
            this.createVelocityAutoTimer(null);
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(apm apm2) {
        assert (apm2 != null);
        this.TargetObjectGUID = apm2.aau == null ? bvd.cZl : apm2.aau;
        this.nB(2);
        this.selfDestruct();
    }

    private void a(lpv lpv2) {
        dkh.c((int)5, (String)"SFMissileObjectServer", (String)"handleSystemMessageSendErrorMessage() A message was not received.");
        this.nB(3);
        this.selfDestruct();
    }

    protected void a(ecr ecr2) {
        assert (this.eoJ != null);
        assert (this.XF.At());
        if (ecr2.Ar()) {
            this.SourcePosition = ecr2.getSourcePosition();
            this.eoK = ecr2.aj();
            this.IU = ecr2.bR();
            this.TargetPosition = ecr2.getPosition();
            this.TargetResourceType = ecr2.br();
            this.IV = SFSkillConstants.HitLocationTypes.getHitLocationTypeForHitLocation((int)ecr2.Aq());
            if (hip.bqA() && this.IU != null && this.IU.getNodeID() != 3 && !this.IU.equals((Object)bvd.cVR)) {
                this.IU = bvd.i((SFGUID)this.IU, (int)3);
            }
            if (this.IU.equals((Object)bvd.cVR)) {
                this.TargetObjectGUID = bvd.cZl;
                this.IU = this.eoK;
                this.nB(2);
                this.cC(1);
                this.selfDestruct();
            } else {
                this.cC(1);
                this.fk(this.IU);
            }
            return;
        }
        if (ecr2.As()) {
            if (this.TargetPosition != null) {
                return;
            }
            this.nB(3);
            this.TargetPosition = ecr2.getPosition();
            this.cC(2);
        } else {
            dkh.c((int)5, (String)"SFMissileObjectServer", (String)"handlePhysicsVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
            this.nB(3);
        }
        this.selfDestruct();
    }

    protected void a(om om2) {
        if (om2.getResult() != 0) {
            dkh.c((int)5, (String)"SFMissileObjectServer", (String)("handleTimerResponse() AutoTimer could not be created: " + om2.getResult()));
            this.nB(1);
            this.selfDestruct();
            return;
        }
        this.XE = om2.Jr();
    }

    protected void a(anr anr2) {
        assert (this.eoJ != null);
        assert (!this.XF.At());
        if (anr2.Ar()) {
            this.SourcePosition = anr2.getSourcePosition();
            this.eoK = anr2.aj();
            this.IU = anr2.bR();
            this.TargetPosition = anr2.getPosition();
            this.TargetResourceType = anr2.br();
            this.IV = SFSkillConstants.HitLocationTypes.getHitLocationTypeForHitLocation((int)anr2.Aq());
            if (anr2.bR().equals((Object)bvd.cVR)) {
                // empty if block
            }
            if (hip.bqA() && this.IU != null && this.IU.getNodeID() != 3 && !this.IU.equals((Object)bvd.cVR)) {
                this.IU = bvd.i((SFGUID)this.IU, (int)3);
            }
            if (this.IU.equals((Object)bvd.cVR)) {
                this.TargetObjectGUID = bvd.cZl;
                this.IU = this.eoK;
                this.nB(2);
                this.cC(1);
                this.selfDestruct();
            } else {
                this.cC(1);
                this.fk(this.IU);
            }
            return;
        }
        if (anr2.As()) {
            if (this.TargetPosition != null) {
                return;
            }
            this.nB(3);
            this.TargetPosition = anr2.getPosition();
            this.cC(2);
        } else {
            dkh.c((int)5, (String)"SFMissileObjectServer", (String)"handleVelocityAutoTimerResponse() Wrong flags in request. HasHit=false && MaxDistanceTravelled=false.");
            this.nB(3);
        }
        this.selfDestruct();
    }

    private void nB(int n) {
        DfMasteryAbilities.projectileResult(this.eoJ, this.dTC, n, this.TargetResourceType);
        assert (this.eoJ != null);
        luz luz2 = (luz)this.MessageDelegator.a(14081, this.GUID, this.eoJ);
        luz2.aKM = n;
        luz2.Jb = this.qg();
        luz2.hQ = this.hQ;
        switch (n) {
            case 1: 
            case 3: {
                break;
            }
            case 2: {
                luz2.SourcePosition = this.SourcePosition;
                luz2.aau = this.TargetObjectGUID;
                luz2.bp = this.IU;
                luz2.ResourceType = this.TargetResourceType;
                luz2.TargetPosition = this.TargetPosition;
                luz2.SkillLevel = this.SkillLevel;
                luz2.a(this.IV);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFMissileObjectServer", (String)("sendMissileNotificationMessage() Invalid notificationtype provided: " + n));
                return;
            }
        }
        this.MessageDelegator.w((SFMessageBase)luz2);
    }

    private void fk(SFGUID sFGUID) {
        assert (sFGUID != null);
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, sFGUID);
        ggn2.aNN = 1;
        ggn2.jse = true;
        this.MessageDelegator.w((SFMessageBase)ggn2);
    }
}

