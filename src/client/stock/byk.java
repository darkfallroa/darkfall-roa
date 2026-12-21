// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class byk
extends bvy {
    private fnt nso = null;
    private cux nsp = null;
    private SFGUID dgi = null;
    private int dcl = 0;
    private SFGUID evk = null;

    public byk() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nso = (fnt)foo2;
        this.nsp = (cux)this.apq(foo2.TargetObjectGUID);
        if (this.nsp == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        if (SFDarkfallConfig.sah()) {
            if (!ddt.txa) {
                nhv.aav(5, "SFRecallOfPlayerFO", "doFunction() Admin commands are currently disabled in standalone.");
                this.fdb();
                return;
            }
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, this.GUID);
            gdz2.dbz = this.nsp.bes().getGUID();
            this.MessageDelegator.abd(gdz2);
            return;
        }
        gdz gdz3 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz3.aai = this.nso.dqb;
        this.MessageDelegator.abd(gdz3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.aaa((hbt)sFMessageBase);
                break;
            }
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(ffd ffd2) {
        if (this.evk == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() TimerGUID is null.");
            return;
        }
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() ConfirmationRespose is null.");
            this.fdb();
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getRecallButtonType(n);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    this.bfm();
                    break;
                }
                case Decline: {
                    break;
                }
                default: {
                    nhv.aav(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (!(bpz2 instanceof bqb)) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleConfirmationResponse() Invalid response received: " + String.valueOf(bpz2));
        }
        this.fdb();
    }

    private void aab(gdw gdw2) {
        if (gdw2.aiws == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleObjectInfoGUIDResponseMessage() ClientPhysicalObjectGUID is null.");
            this.fdb();
            return;
        }
        this.dcl = gdw2.aiws.getNodeID();
        double d = this.MessageDelegator.fcs().TotalTime + 15.0;
        String string = "Would you like to be recalled by a game master.";
        String[] stringArray = SFConfirmationDialogConstants.meh;
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.dcl, this.dgi.getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(15.0);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.dbz == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleObjectInfoNameLookupMessage() PSOGUID is null.");
            this.fdb();
            return;
        }
        this.dgi = net.bmr(gdz2.dbz);
        if (this.nso.ahve) {
            this.bfm();
        } else {
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, gdz2.dbz);
            gdv2.aiwq = 64;
            this.MessageDelegator.abd(gdv2);
        }
    }

    private void aaa(hbn hbn2) {
        assert (this.evk == null);
        if (hbn2.evk == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            this.fdb();
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (this.evk != null);
        if (hbt2.evk == null) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID is null.");
            this.fdb();
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            nhv.aav(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            nhv.aav(5, "SFRecallOfPlayerFO", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(this.evk) + " Message.TimerGUID=" + String.valueOf(hbt2.evk));
            this.fdb();
            return;
        }
        this.evk = null;
        this.fdb();
    }

    private void bfm() {
        SFVector3 sFVector3 = this.nsp.gdz().gav();
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, this.dgi);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = sFVector3;
        this.MessageDelegator.abd(gxm2);
    }

    private void aao(double d) {
        assert (d > 0.0);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }
}

