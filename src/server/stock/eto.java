// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eto
extends esw {
    private icm fAQ = null;
    private SFGUID fAR = null;
    private SFGUID dt = null;

    public eto(icm icm2) {
        this.fAQ = icm2;
    }

    public void go(SFGUID sFGUID) {
        assert (this.fAQ.bBm());
        assert (sFGUID != null);
        if (this.fAR != null) {
            return;
        }
        this.fAR = sFGUID;
        ixz ixz2 = (ixz)this.MessageDelegator.a(23839, this.getGUID(), this.fAR);
        this.MessageDelegator.w(ixz2);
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
        switch (sFMessageBase.caC()) {
            case 23840: {
                this.a((bik)sFMessageBase);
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
            case 23842: {
                this.a((fjq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bik bik2) {
        assert (this.fAR != null);
        if (!this.fAQ.bBm()) {
            this.fAR = null;
            return;
        }
        if (bik2.bso != null && !bik2.cui) {
            this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_HAS_A_HOUSE, new hbe[]{null});
            this.fAR = null;
            return;
        }
        this.b(bik2);
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void H(double d2) {
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void a(dzr dzr2) {
        assert (this.dt == null);
        if (dzr2.dt == null) {
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (this.dt != null);
        if (idt2.dt == null) {
            assert (false);
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            assert (false);
            return;
        }
        if (this.fAR == null) {
            return;
        }
        this.dt = null;
        this.fAR = null;
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        if (this.dt == null) {
            return;
        }
        if (this.fAR == null) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getHouseTransferButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.aIe();
                    return;
                }
                case DECLINE: {
                    this.fAR = null;
                    break;
                }
                default: {
                    this.fAR = null;
                    break;
                }
            }
        } else {
            this.fAR = sk2 instanceof klt ? null : null;
        }
    }

    private void b(bik bik2) {
        double d2 = this.MessageDelegator.yx().TotalTime + 60.0;
        String[] stringArray = hnm.irz;
        String string = "You are about to transfer your house to " + bik2.kV + " " + bik2.kW;
        aws aws2 = new aws(this.GUID, d2, string, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.fAQ.cE().uD(), this.fAQ.cE().getGUID().getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(60.0);
    }

    private void aIe() {
        ded ded2 = (ded)this.MessageDelegator.a(23841, this.getGUID(), this.fAR);
        ded2.eph = this.fAQ.cE().getGUID();
        ded2.bso = this.fAQ.bBq();
        this.MessageDelegator.w(ded2);
    }

    private void a(fjq fjq2) {
        assert (this.fAR != null);
        switch (fjq2.cW) {
            case 1: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_ALREADY_HAS_A_HOUSE, new hbe[]{null});
                break;
            }
            case 2: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_COULD_NOT_TRANSFER, new hbe[]{null});
                break;
            }
            case 3: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_NOT_CORRECT_OWNER, new hbe[]{null});
                break;
            }
            case 4: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_PLAYER_IS_A_TRIAL, new hbe[]{null});
                break;
            }
            case 5: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_SUCCESSFULLY_TRANSFERRED, new hbe[]{null});
                break;
            }
            default: {
                assert (false) : "Unknown result :" + fjq2.cW;
                break;
            }
        }
        this.fAR = null;
    }
}

