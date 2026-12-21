// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ewt
extends epa
implements lct {
    private jfa fGd = null;
    private beo aCY = null;
    private String fGe = null;
    private boolean fGf = false;
    private SFGUID cXc = null;

    public ewt() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.REVIVE_CREATURE;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        this.fGd = (jfa)ayz2;
        if (this.fGd.SkillLevel <= 0.0f) {
            dkh.c(5, "SFReviveCreatureFO", "doFunction() SkillLevel is invalid.");
            if (this.fGd.Cq()) {
                this.a(this.fGd, false);
            }
            this.aAC();
            return;
        }
        if (hip.bqA()) {
            if (!knm.kBK) {
                dkh.c(5, "SFReviveCreatureFO", "doFunction() Admin commands are currently disabled in standalone.");
                if (this.fGd.Cq()) {
                    this.a(this.fGd, false);
                }
                this.aAC();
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
        if (this.aCY == null) {
            return;
        }
        if (this.aJT()) {
            return;
        }
        if (this.fGf) {
            this.aJU();
        }
        if (this.fGd.Cq()) {
            this.a(this.fGd, false);
        }
        this.aCY = null;
        this.aAC();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            case 18180: {
                this.b((hzt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aJT() {
        Object object;
        assert (this.fGd != null);
        if (this.aCY == null) {
            object = this.MessageDelegator.br(this.fGd.TargetObjectGUID);
            if (object == null) {
                dkh.c(5, "SFReviveCreatureFO", "canReviveObject() Could not find object " + this.fGd.TargetObjectGUID);
                return false;
            }
            if (!(object instanceof beo)) {
                dkh.c(5, "SFReviveCreatureFO", "canReviveObject() Object " + this.fGd.TargetObjectGUID + " is not a playerobjectserver but: " + object.getClass().getName());
                return false;
            }
            this.aCY = (beo)object;
        }
        return ((keb)(object = this.aCY.cdd().LI())).bBF() == 2;
    }

    private void b(hzt hzt2) {
        assert (this.fGd != null);
        assert (this.aCY != null);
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
                    this.aJX();
                    bl2 = true;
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
            bl2 = sk2 instanceof klt ? false : false;
        }
        if (this.fGd.Cq()) {
            this.a(this.fGd, bl2);
        }
        this.aCY = null;
        this.aAC();
    }

    private void a(lh lh2) {
        assert (this.fGe == null);
        if (lh2.rH == null) {
            dkh.c(5, "SFReviveCreatureFO", "handleObjectInfoNameLookupMessage() CharacterName is null.");
            if (this.fGd.Cq()) {
                this.a(this.fGd, false);
            }
            this.aAC();
            return;
        }
        this.fGe = lh2.rH;
        boolean bl2 = this.aJT();
        if (!bl2) {
            if (this.fGd.Cq()) {
                this.a(this.fGd, false);
            }
            this.aAC();
            return;
        }
        this.aJV();
    }

    private void aJU() {
        assert (this.aCY != null);
        assert (this.fGe != null);
        assert (this.cXc != null);
        assert (this.fGf);
        dvw dvw2 = (dvw)this.MessageDelegator.a(18182, this.GUID, this.cXc);
        this.MessageDelegator.w(dvw2);
    }

    private void aJV() {
        assert (this.aCY != null);
        assert (this.fGe != null);
        assert (this.cXc == null);
        assert (!this.fGf);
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
    }

    private void aJW() {
        assert (this.fGd != null);
        SFGUID sFGUID = bvd.dO(this.fGd.IW);
        lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, bvd.cWf);
        lh2.kT = sFGUID;
        this.MessageDelegator.w(lh2);
    }

    private void aJX() {
        assert (this.fGd != null);
        sc sc2 = (sc)this.MessageDelegator.a(12806, this.GUID, this.fGd.TargetObjectGUID);
        sc2.ND = 3;
        sc2.NF = 1;
        sc2.IW = this.fGd.IW;
        sc2.NG = this.fGd.NG;
        sc2.SkillLevel = this.fGd.SkillLevel;
        this.MessageDelegator.x(sc2);
    }
}

