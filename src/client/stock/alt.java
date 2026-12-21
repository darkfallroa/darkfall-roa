// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class alt
extends cgf {
    private SFGUID evj = null;
    private als dtn = null;
    private SFGUID evk = null;
    private fre evl = null;

    public alt(als als2) {
        this.dtn = als2;
    }

    public void agp(SFGUID sFGUID) {
        if (this.evj != null) {
            this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREADY_INVITING_OTHER_PLAYER, new nlg[]{null});
            return;
        }
        this.evj = sFGUID;
        frt frt2 = (frt)this.MessageDelegator.aap(23837, this.getGUID(), this.dtn.bjm());
        this.MessageDelegator.abd(frt2);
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
            case 23838: {
                this.aaa((fru)sFMessageBase);
                break;
            }
            case 23834: {
                this.aaa((frf)sFMessageBase);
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

    private void aaa(fru fru2) {
        assert (this.evj != null);
        if (fru2.aiaq >= fru2.aiar) {
            this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_HOUSE_FULL, new nlg[]{null});
            this.evj = null;
            return;
        }
        if (!this.dtn.bjh()) {
            this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_NO_LONGER_OWN_HOUSE, new nlg[]{null});
            this.evj = null;
            return;
        }
        fre fre2 = (fre)this.MessageDelegator.aap(23833, this.getGUID(), this.evj);
        fre2.acko = this.dtn.bjm();
        fre2.euu = this.dtn.bjo();
        fre2.dqz = this.dtn.bte().avw();
        fre2.dra = this.dtn.bte().avy();
        this.MessageDelegator.abd(fre2);
    }

    private void aaa(frf frf2) {
        assert (this.evj != null);
        switch (frf2.agn) {
            case 1: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_ALREADY_BOUND, new nlg[]{null});
                break;
            }
            case 4: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_ACCEPTED, new nlg[]{null});
                break;
            }
            case 3: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_DECLINED, new nlg[]{null});
                break;
            }
            case 2: {
                this.dtn.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_NOT_LOGGED_IN, new nlg[]{null});
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.evj = null;
    }

    protected void aaa(fre fre2) {
        if (this.evl != null) {
            frf frf2 = (frf)this.MessageDelegator.aap(23834, this.getGUID(), fre2.aej());
            this.MessageDelegator.aab(fre2, frf2);
            frf2.agn = 3;
            this.MessageDelegator.abd(frf2);
            return;
        }
        this.evl = fre2;
        this.aab(fre2);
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
        if (this.evl == null) {
            return;
        }
        this.aaa(this.evl, 3);
        this.evk = null;
    }

    private void aaa(fre fre2, int n) {
        frf frf2 = (frf)this.MessageDelegator.aap(23834, this.dtn.getGUID(), fre2.aej());
        this.MessageDelegator.aab(fre2, frf2);
        frf2.agn = n;
        this.MessageDelegator.abd(frf2);
        this.evl = null;
    }

    private void aab(fre fre2) {
        double d = this.MessageDelegator.fcs().TotalTime + 60.0;
        String[] stringArray = SFConfirmationDialogConstants.mel;
        String string = fre2.dqz + " " + fre2.dra + " invites you to live in his house located in " + fre2.euu;
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.dtn.bte().axt(), this.dtn.bte().getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(60.0);
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        if (this.evk == null) {
            return;
        }
        if (this.evl == null) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getTenantAcceptanceButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    this.dtn.agr(this.evl.acko);
                    this.aaa(this.evl, 4);
                    return;
                }
                case Decline: {
                    this.aaa(this.evl, 3);
                    break;
                }
                default: {
                    this.aaa(this.evl, 3);
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            this.aaa(this.evl, 3);
        } else {
            this.aaa(this.evl, 3);
        }
    }
}

