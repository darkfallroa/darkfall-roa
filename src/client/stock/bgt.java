// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bgt
extends cgf
implements bgq {
    adi jjt;
    private SFGUID evk = null;
    int jjx = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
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
            }
        }
    }

    @Override
    public void aaj(adi adi2) {
        this.jjt = adi2;
        if (adi2.adq()) {
            nhv.acz("SFAlignmentLossResolver", "consumeAlignmentContext: Error in alignment context, exiting");
            this.bkz();
            return;
        }
        if (rjc.aab(adi2.adp())) {
            rjc.aaa(this.MessageDelegator, adi2);
        }
        this.jjx = add.aaf(adi2);
        if (this.jjx == 0) {
            nhv.acv("SFAlignmentLossResolver", "consumeAlignmentContext: 0 change, exiting");
            this.bkz();
            return;
        }
        if (this.jjx < 0 && adi2.adp() == SFAlignmentInteractionType.ALIGNMENT_MODIFICATION_KILL) {
            this.dqq();
            return;
        }
        this.dqp();
    }

    private void dqp() {
        emj emj2 = (emj)this.MessageDelegator.aap(23298, this.GUID, this.jjt.adi());
        emj2.jjx = this.jjx;
        this.MessageDelegator.abd(emj2);
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
        this.MessageDelegator.bel(this.GUID);
    }

    private void dqq() {
        double d = this.MessageDelegator.fcs().TotalTime + 45.0;
        String[] stringArray = SFConfirmationDialogConstants.mec;
        bpy bpy2 = new bpy(this.GUID, d, "Do you want to forgive " + this.jjt.adv() + "?", stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.jjt.ads(), this.jjt.adj().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(45.0);
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            nhv.acz("SFAlignmentDataHarvester", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        if (this.evk == null) {
            this.bkz();
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getForgivenessButtonType(n);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Forgive: {
                    break;
                }
                case Punish: {
                    this.dqp();
                    break;
                }
                default: {
                    nhv.acz("SFAlignmentDataHarvester", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            this.dqp();
        } else {
            nhv.acz("SFAlignmentDataHarvester", "handleConfirmationResponse() Invalid response received: " + String.valueOf(bpz2));
        }
        this.bkz();
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            nhv.acz("SFAlignmentDataHarvester", "handleTimerCreateResponse() TimerGUID is null. Timer could not be created.");
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        if (hbt2.evk == null) {
            nhv.acz("SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            nhv.acz("SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID is not equal to Message.TimerGUID.");
            nhv.acz("SFAlignmentDataHarvester", "handleTimerTimeoutMessage() TimerGUID=" + String.valueOf(this.evk) + " Message.TimerGUID=" + String.valueOf(hbt2.evk));
            return;
        }
        this.evk = null;
        this.dqp();
    }

    private void aao(double d) {
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void ags(SFGUID sFGUID) {
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }
}

