// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class alv
extends cgf {
    private als dtn = null;
    private SFGUID evo = null;
    private SFGUID evk = null;

    public alv(als als2) {
        this.dtn = als2;
    }

    public void agq(SFGUID sFGUID) {
        assert (this.dtn.bjh());
        assert (sFGUID != null);
        if (this.evo != null) {
            return;
        }
        this.evo = sFGUID;
        frc frc2 = (frc)this.MessageDelegator.aap(23839, this.getGUID(), this.evo);
        this.MessageDelegator.abd(frc2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23840: {
                this.aaa((frd)sFMessageBase);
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
            case 23842: {
                this.aaa((frj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(frd frd2) {
        assert (this.evo != null);
        if (!this.dtn.bjh()) {
            this.evo = null;
            return;
        }
        if (frd2.acko != null && !frd2.eux) {
            this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_HAS_A_HOUSE, new nlg[]{null});
            this.evo = null;
            return;
        }
        this.aab(frd2);
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    private void aao(double d) {
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void aaa(hbn hbn2) {
        assert (this.evk == null);
        if (hbn2.evk == null) {
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (this.evk != null);
        if (hbt2.evk == null) {
            assert (false);
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            assert (false);
            return;
        }
        if (this.evo == null) {
            return;
        }
        this.evk = null;
        this.evo = null;
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        if (this.evk == null) {
            return;
        }
        if (this.evo == null) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getHouseTransferButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    this.bjv();
                    return;
                }
                case Decline: {
                    this.evo = null;
                    break;
                }
                default: {
                    this.evo = null;
                    break;
                }
            }
        } else {
            this.evo = bpz2 instanceof bqb ? null : null;
        }
    }

    private void aab(frd frd2) {
        double d = this.MessageDelegator.fcs().TotalTime + 60.0;
        String[] stringArray = SFConfirmationDialogConstants.mem;
        String string = "You are about to transfer your house to " + frd2.dqz + " " + frd2.dra;
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.dtn.bte().axt(), this.dtn.bte().getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(60.0);
    }

    private void bjv() {
        fri fri2 = (fri)this.MessageDelegator.aap(23841, this.getGUID(), this.evo);
        fri2.ahzr = this.dtn.bte().getGUID();
        fri2.acko = this.dtn.bjm();
        this.MessageDelegator.abd(fri2);
    }

    private void aaa(frj frj2) {
        assert (this.evo != null);
        switch (frj2.agn) {
            case 1: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_HAS_A_HOUSE, new nlg[]{null});
                break;
            }
            case 2: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_COULD_NOT_TRANSFER, new nlg[]{null});
                break;
            }
            case 3: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_CORRECT_OWNER, new nlg[]{null});
                break;
            }
            case 4: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_IS_A_TRIAL, new nlg[]{null});
                break;
            }
            case 5: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFULLY_TRANSFERRED, new nlg[]{null});
                break;
            }
            default: {
                assert (false) : "Unknown result :" + frj2.agn;
                break;
            }
        }
        this.evo = null;
    }
}

