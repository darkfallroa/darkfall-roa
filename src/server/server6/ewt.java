



















import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ewt
extends epa
implements lct {
    private jfa fGd = null;
    private ayz dfReq = null;
    private beo aCY = null;
    private String fGe = null;
    private boolean fGf = false;
    private SFGUID cXc = null;
    private float dfSkill = 0.0f;
    private double dfStarted = -1.0;
    private boolean dfDone = false;
    private SFGUID dfTarget = null;

    public ewt() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.REVIVE_CREATURE;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        try {
            this.start(ayz2);
        } catch (Throwable t) {
            dkh.c(3, "DfRevive", "doFunction() failed: " + t);
            this.finish(false);
        }
    }

    private void start(ayz ayz2) {
        assert (ayz2 != null);
        this.dfReq = ayz2;
        this.dfStarted = this.now();
        if (ayz2 == null || ayz2.TargetObjectGUID == null) {
            dkh.c(3, "DfRevive", "doFunction() no request / no target");
            this.finish(false);
            return;
        }
        this.dfSkill = DfRevive.skillLevel(this, ayz2);
        dkh.c(3, "DfRevive", "revive request " + ayz2.getClass().getName() + " source " + ayz2.SourceObjectGUID + " reviver " + ayz2.IW + " target " + ayz2.TargetObjectGUID + " skill " + this.dfSkill);
        if (this.dfSkill <= 0.0f) {
            dkh.c(5, "SFReviveCreatureFO", "doFunction() SkillLevel is invalid.");
            this.finish(false);
            return;
        }
        if (!DfRevive.claim(ayz2.TargetObjectGUID, this)) {
            dkh.c(3, "DfRevive", "a revive of " + ayz2.TargetObjectGUID + " is already waiting for an answer - this request ends");
            this.finish(false);
            return;
        }
        this.dfTarget = ayz2.TargetObjectGUID;
        if (hip.bqA()) {
            if (!knm.kBK) {
                dkh.c(5, "SFReviveCreatureFO", "doFunction() Admin commands are currently disabled in standalone.");
                this.finish(false);
                return;
            }
            lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, this.GUID);
            lh2.rH = "testcharacter";
            this.MessageDelegator.w(lh2);
            return;
        }
        this.aJW();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dfDone) {
            return;
        }
        try {
            if (this.dfStarted >= 0.0 && this.now() - this.dfStarted > DfRevive.deadlineSeconds()) {
                dkh.c(3, "DfRevive", "revive of " + this.dfTarget + " timed out after " + DfRevive.deadlineSeconds() + " s (lookup " + (this.fGe != null) + ", dialog open " + this.fGf + ")");
                if (this.fGf) {
                    this.aJU();
                }
                this.finish(false);
                return;
            }
            if (this.aCY == null) {
                return;
            }
            if (this.aJT()) {
                return;
            }
            dkh.c(3, "DfRevive", "target " + this.dfTarget + " is no longer knocked down - revive ends");
            if (this.fGf) {
                this.aJU();
            }
            this.finish(false);
        } catch (Throwable t) {
            dkh.c(3, "DfRevive", "doTick() failed: " + t);
            this.finish(false);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        try {
            switch (sFMessageBase.caC()) {
                case 5639: {
                    if (!this.dfDone) {
                        this.a((lh)sFMessageBase);
                    }
                    break;
                }
                case 18180: {
                    if (!this.dfDone) {
                        this.b((hzt)sFMessageBase);
                    }
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        } catch (Throwable t) {
            dkh.c(3, "DfRevive", "receiveMessage(" + sFMessageBase.caC() + ") failed: " + t);
            this.finish(false);
        }
    }

    private boolean aJT() {
        Object object;
        if (this.aCY == null) {
            object = this.MessageDelegator.br(this.dfReq.TargetObjectGUID);
            if (object == null) {
                dkh.c(5, "SFReviveCreatureFO", "canReviveObject() Could not find object " + this.dfReq.TargetObjectGUID);
                return false;
            }
            if (!(object instanceof beo)) {
                dkh.c(5, "SFReviveCreatureFO", "canReviveObject() Object " + this.dfReq.TargetObjectGUID + " is not a playerobjectserver but: " + object.getClass().getName());
                return false;
            }
            this.aCY = (beo)object;
        }
        return ((keb)(object = this.aCY.cdd().LI())).bBF() == 2;
    }

    private void b(hzt hzt2) {
        if (this.aCY == null) {
            dkh.c(3, "DfRevive", "confirmation answer without a target - ignored");
            return;
        }
        if (hzt2.dAn == null) {
            dkh.c(5, "SFReviveCreatureFO", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        this.fGf = false;
        boolean bl2 = true;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getReviveButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                dkh.c(5, "SFReviveCreatureFO", "handleConfirmationResponse() Invalid button ordinal provided: " + n2);
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    if (this.aJT()) {
                        this.aJX();
                        bl2 = true;
                    } else {
                        dkh.c(3, "DfRevive", "accepted, but " + this.dfTarget + " is no longer knocked down");
                        bl2 = false;
                    }
                    break;
                }
                case DECLINE: {
                    bl2 = false;
                    break;
                }
                default: {
                    dkh.c(5, "SFReviveCreatureFO", "handleConfirmationResponse() Invalid buttontype provided: " + (Object)((Object)sFConfirmationDialogConstants$ButtonTypes));
                    bl2 = false;
                    break;
                }
            }
        } else {
            bl2 = false;
        }
        dkh.c(3, "DfRevive", "answer from " + this.dfTarget + ": " + (bl2 ? "ACCEPT -> revived" : "no revive (" + sk2.getClass().getName() + ")"));
        this.finish(bl2);
    }

    private void a(lh lh2) {
        if (this.fGe != null) {
            return;
        }
        if (lh2.rH == null) {
            dkh.c(5, "SFReviveCreatureFO", "handleObjectInfoNameLookupMessage() CharacterName is null.");
            this.finish(false);
            return;
        }
        this.fGe = lh2.rH;
        boolean bl2 = this.aJT();
        if (!bl2) {
            dkh.c(3, "DfRevive", "target " + this.dfTarget + " is not knocked down - no dialog");
            this.finish(false);
            return;
        }
        this.aJV();
    }

    private void aJU() {
        if (this.cXc == null) {
            return;
        }
        dvw dvw2 = (dvw)this.MessageDelegator.a(18182, this.GUID, this.cXc);
        this.MessageDelegator.w(dvw2);
        this.fGf = false;
    }

    private void aJV() {
        double d2 = this.MessageDelegator.yx().TotalTime + 20.0;
        String string = "Do you accept revival by '" + this.fGe + "'";
        String[] stringArray = hnm.irv;
        aws aws2 = new aws(this.GUID, d2, string, stringArray);
        aws2.Title = "";
        int n2 = this.aCY.Kw().kP().getNodeID();
        this.cXc = bvd.f(bvd.cXc, n2, this.GUID.getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, this.cXc);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.fGf = true;
        dkh.c(3, "DfRevive", "dialog '" + string + "' sent to " + this.cXc);
    }

    private void aJW() {
        SFGUID sFGUID = bvd.dO(this.dfReq.IW != null ? this.dfReq.IW : this.dfReq.SourceObjectGUID);
        lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, bvd.cWf);
        lh2.kT = sFGUID;
        this.MessageDelegator.w(lh2);
    }

    private void aJX() {
        sc sc2 = (sc)this.MessageDelegator.a(12806, this.GUID, this.dfReq.TargetObjectGUID);
        sc2.ND = 3;
        sc2.NF = 1;
        sc2.IW = this.dfReq.IW != null ? this.dfReq.IW : this.dfReq.SourceObjectGUID;
        sc2.NG = this.dfReq.NG;
        sc2.SkillLevel = this.dfSkill;
        this.MessageDelegator.x(sc2);
    }


    private void finish(boolean ok) {
        if (this.dfDone) {
            return;
        }
        this.dfDone = true;
        try {
            if (this.dfReq != null && this.dfReq.Cq()) {
                this.a(this.dfReq, ok);
            }
        } catch (Throwable t) {
            dkh.c(3, "DfRevive", "completion result failed: " + t);
        }
        if (this.dfTarget != null) {
            DfRevive.release(this.dfTarget, this);
        }
        this.aCY = null;
        this.fGf = false;
        try {
            this.aAC();
        } catch (Throwable t) {
            dkh.c(3, "DfRevive", "aAC() failed: " + t);
        }
    }

    private double now() {
        try {
            return this.MessageDelegator.yx().TotalTime;
        } catch (Throwable t) {
            return 0.0;
        }
    }
}
