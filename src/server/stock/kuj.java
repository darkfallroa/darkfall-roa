// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kuj
extends epa {
    private avg aFf = null;
    private beo aFg = null;
    private SFGUID acH = null;
    private int ano = 0;
    private SFGUID dt = null;

    public kuj() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        this.aFf = (avg)ayz2;
        this.aFg = (beo)this.br(ayz2.TargetObjectGUID);
        if (this.aFg == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
            this.aAC();
            return;
        }
        if (hip.bqA()) {
            if (!knm.kBK) {
                dkh.c(5, "SFRecallOfPlayerFO", "doFunction() Admin commands are currently disabled in standalone.");
                this.aAC();
                return;
            }
            lh lh2 = (lh)this.MessageDelegator.a(5639, this.GUID, this.GUID);
            lh2.kT = this.aFg.Kw().getGUID();
            this.MessageDelegator.w(lh2);
            return;
        }
        lh lh3 = (lh)this.MessageDelegator.a(5639, this.GUID, bvd.cWf);
        lh3.rH = this.aFf.cV;
        this.MessageDelegator.w(lh3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 5639: {
                this.a((lh)sFMessageBase);
                break;
            }
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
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

    private void b(hzt hzt2) {
        if (this.dt == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() TimerGUID is null.");
            return;
        }
        if (hzt2.dAn == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() ConfirmationRespose is null.");
            this.aAC();
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getRecallButtonType(n2);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.aHA();
                    break;
                }
                case DECLINE: {
                    break;
                }
                default: {
                    dkh.c(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() Invalid buttontype provided: " + (Object)((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (!(sk2 instanceof klt)) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() Invalid response received: " + sk2);
        }
        this.aAC();
    }

    private void a(apm apm2) {
        if (apm2.aNP == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleObjectInfoGUIDResponseMessage() ClientPhysicalObjectGUID is null.");
            this.aAC();
            return;
        }
        this.ano = apm2.aNP.getNodeID();
        double d2 = this.MessageDelegator.yx().TotalTime + 15.0;
        String string = "Would you like to be recalled by a game master.";
        String[] stringArray = hnm.iru;
        aws aws2 = new aws(this.GUID, d2, string, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.ano, this.acH.getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(15.0);
    }

    private void a(lh lh2) {
        if (lh2.kT == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleObjectInfoNameLookupMessage() PSOGUID is null.");
            this.aAC();
            return;
        }
        this.acH = bvd.dN(lh2.kT);
        if (this.aFf.bkt) {
            this.aHA();
        } else {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, lh2.kT);
            ggn2.aNN = 64;
            this.MessageDelegator.w(ggn2);
        }
    }

    private void a(dzr dzr2) {
        assert (this.dt == null);
        if (dzr2.dt == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            this.aAC();
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (this.dt != null);
        if (idt2.dt == null) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID is null.");
            this.aAC();
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            dkh.c(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            dkh.c(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID=" + this.dt + " Message.TimerGUID=" + idt2.dt);
            this.aAC();
            return;
        }
        this.dt = null;
        this.aAC();
    }

    private void aHA() {
        SFVector3 sFVector3 = this.aFg.bu().getPosition();
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, this.acH);
        bts2.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        bts2.Position = sFVector3;
        this.MessageDelegator.w(bts2);
    }

    private void H(double d2) {
        assert (d2 > 0.0);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }
}

