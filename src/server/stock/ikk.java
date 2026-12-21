// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ikk
extends esw {
    private SFGUID iUE = null;
    private icm fAQ = null;
    private SFGUID dt = null;
    private ioj iUF = null;

    public ikk(icm icm2) {
        this.fAQ = icm2;
    }

    public void jJ(SFGUID sFGUID) {
        if (this.iUE != null) {
            this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_ALREADY_INVITING_OTHER_PLAYER, new hbe[]{null});
            return;
        }
        this.iUE = sFGUID;
        aib aib2 = (aib)this.MessageDelegator.a(23837, this.getGUID(), this.fAQ.bBq());
        this.MessageDelegator.w(aib2);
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
            case 23838: {
                this.a((bgz)sFMessageBase);
                break;
            }
            case 23834: {
                this.a((kwz)sFMessageBase);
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

    private void a(bgz bgz2) {
        assert (this.iUE != null);
        if (bgz2.cse >= bgz2.csf) {
            this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_HOUSE_FULL, new hbe[]{null});
            this.iUE = null;
            return;
        }
        if (!this.fAQ.bBm()) {
            this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_NO_LONGER_OWN_HOUSE, new hbe[]{null});
            this.iUE = null;
            return;
        }
        ioj ioj2 = (ioj)this.MessageDelegator.a(23833, this.getGUID(), this.iUE);
        ioj2.bso = this.fAQ.bBq();
        ioj2.cug = this.fAQ.bBs();
        ioj2.kV = this.fAQ.cE().us();
        ioj2.kW = this.fAQ.cE().ut();
        this.MessageDelegator.w(ioj2);
    }

    private void a(kwz kwz2) {
        assert (this.iUE != null);
        switch (kwz2.cW) {
            case 1: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_ALREADY_BOUND, new hbe[]{null});
                break;
            }
            case 4: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_ACCEPTED, new hbe[]{null});
                break;
            }
            case 3: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_DECLINED, new hbe[]{null});
                break;
            }
            case 2: {
                this.fAQ.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_INVITE_OTHER_PLAYER_NOT_LOGGED_IN, new hbe[]{null});
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.iUE = null;
    }

    protected void a(ioj ioj2) {
        if (this.iUF != null) {
            kwz kwz2 = (kwz)this.MessageDelegator.a(23834, this.getGUID(), ioj2.cC());
            this.MessageDelegator.a(ioj2, kwz2);
            kwz2.cW = 3;
            this.MessageDelegator.w(kwz2);
            return;
        }
        this.iUF = ioj2;
        this.b(ioj2);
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
        if (this.iUF == null) {
            return;
        }
        this.a(this.iUF, 3);
        this.dt = null;
    }

    private void a(ioj ioj2, int n2) {
        kwz kwz2 = (kwz)this.MessageDelegator.a(23834, this.fAQ.getGUID(), ioj2.cC());
        this.MessageDelegator.a(ioj2, kwz2);
        kwz2.cW = n2;
        this.MessageDelegator.w(kwz2);
        this.iUF = null;
    }

    private void b(ioj ioj2) {
        double d2 = this.MessageDelegator.yx().TotalTime + 60.0;
        String[] stringArray = hnm.iry;
        String string = ioj2.kV + " " + ioj2.kW + " invites you to live in his house located in " + ioj2.cug;
        aws aws2 = new aws(this.GUID, d2, string, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.fAQ.cE().uD(), this.fAQ.cE().getGUID().getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(60.0);
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        if (this.dt == null) {
            return;
        }
        if (this.iUF == null) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getTenantAcceptanceButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.fAQ.jK(this.iUF.bso);
                    this.a(this.iUF, 4);
                    return;
                }
                case DECLINE: {
                    this.a(this.iUF, 3);
                    break;
                }
                default: {
                    this.a(this.iUF, 3);
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.a(this.iUF, 3);
        } else {
            this.a(this.iUF, 3);
        }
    }
}

