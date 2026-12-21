// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hhb
extends esw {
    private final euk hXp;
    private hvh hXq = null;
    private epu hXr = null;
    private double hXs = 0.0;
    private static final double hXt = 1.0;
    private SFGUID dt = null;

    public hhb(euk euk2) {
        this.hXp = euk2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13917: {
                this.a((hvh)sFMessageBase);
                break;
            }
            case 25093: {
                this.a((epu)sFMessageBase);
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
            case 13920: {
                this.a((dpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hvh hvh2) {
        if (this.hXp.nu() != null) {
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        if (this.MessageDelegator.yx().TotalTime <= this.hXs + 1.0) {
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLICATION_TOO_SOON);
            return;
        }
        if (this.hXq != null) {
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_ALREADY_PROCESSING_APPLICATION);
            return;
        }
        this.hXq = hvh2;
        this.hXs = this.MessageDelegator.yx().TotalTime;
        jzk jzk2 = (jzk)this.MessageDelegator.a(25092, this.getGUID(), hvh2.iBA);
        this.MessageDelegator.w(jzk2);
    }

    private void a(epu epu2) {
        if (epu2.L == null) {
            this.hXq = null;
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_NO_OWNER);
            return;
        }
        if (this.hXp.nu() != null) {
            this.hXq = null;
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        this.hXr = epu2;
        this.lD(epu2.K);
    }

    private void lD(String string) {
        double d2 = this.MessageDelegator.yx().TotalTime + 60.0;
        String[] stringArray = hnm.irA;
        String string2 = "Do you want to apply for membership in the Clan " + string;
        aws aws2 = new aws(this.GUID, d2, string2, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, this.hXp.cE().uD(), this.hXp.cE().getGUID().getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(60.0);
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
        if (this.hXq == null) {
            return;
        }
        this.hXq = null;
        this.dt = null;
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        if (this.dt == null) {
            return;
        }
        if (this.hXq == null) {
            return;
        }
        if (this.hXr == null) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getClanApplicationButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.iR(this.hXr.L);
                    return;
                }
                case DECLINE: {
                    this.hXq = null;
                    break;
                }
            }
        } else {
            this.hXq = sk2 instanceof klt ? null : null;
        }
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void iR(SFGUID sFGUID) {
        if (this.hXp.nu() != null) {
            this.hXq = null;
            this.hXr = null;
            this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        gmh gmh2 = (gmh)this.MessageDelegator.a(13919, this.getGUID(), sFGUID);
        gmh2.kS = this.hXp.cE().getAlignment();
        gmh2.dCD = this.hXp.cE().uw();
        gmh2.dCE = this.hXp.cE().uy();
        gmh2.kT = this.hXp.cE().getGUID();
        this.MessageDelegator.w(gmh2);
    }

    private void a(dpv dpv2) {
        if (this.hXq == null) {
            return;
        }
        switch (dpv2.cW) {
            case 10: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_SYSTEM_NOT_READY, new fsj(this.hXr.K));
                break;
            }
            case 7: {
                assert (false) : "Can not happen due to previous check";
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_ALREADY_PROCESSING_APPLICATION, new fsj(this.hXr.K));
                break;
            }
            case 8: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_CLAN_CLOSED, new fsj(this.hXr.K));
                break;
            }
            case 6: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_PLAYER_BANNED, new fsj(this.hXr.K));
                break;
            }
            case 12: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_IN_KOS);
                break;
            }
            case 3: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_WRONG_RACE, new fsj(this.hXr.K));
                break;
            }
            case 5: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_LOW, new fsj(this.hXr.K));
                break;
            }
            case 4: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_HIGH, new fsj(this.hXr.K));
                break;
            }
            case 11: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
                break;
            }
            case 9: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_PLAYER_ALREADY_APPLIED, new fsj(this.hXr.K));
                break;
            }
            case 2: {
                this.hXp.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLICATION_SUCCESSFULL, new fsj(this.hXr.K));
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.hXq = null;
        this.hXr = null;
    }
}

