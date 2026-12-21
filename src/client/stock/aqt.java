// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aqt
extends cgf {
    private final aqv fya;
    private fcv fyb = null;
    private gsv fyc = null;
    private fah fyd = null;
    private double fye = 0.0;
    private static final double fyf = 1.0;
    private SFGUID evk = null;

    public aqt(aqv aqv2) {
        this.fya = aqv2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13917: {
                this.aaa((fcv)sFMessageBase);
                break;
            }
            case 13826: {
                this.aaa((fah)sFMessageBase);
                break;
            }
            case 25093: {
                this.aaa((gsv)sFMessageBase);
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
            case 13920: {
                this.aaa((eyn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fcv fcv2) {
        if (this.fya.auz() != null) {
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        if (this.fya.bte().uyx()) {
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_JOIN_REFUSED_ON_TUTORIAL_ISLAND);
            return;
        }
        if (this.MessageDelegator.fcs().TotalTime <= this.fye + 1.0) {
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLICATION_TOO_SOON);
            return;
        }
        if (this.fyb != null) {
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_ALREADY_PROCESSING_APPLICATION);
            return;
        }
        this.fyb = fcv2;
        if (fcv2.agsd != null) {
            this.fye = this.MessageDelegator.fcs().TotalTime;
            gsu gsu2 = (gsu)this.MessageDelegator.aap(25092, this.getGUID(), fcv2.agsd);
            this.MessageDelegator.abd(gsu2);
        } else if (fcv2.esz != null) {
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), fcv2.esz);
            this.MessageDelegator.abd(fag2);
        }
    }

    private void aaa(fah fah2) {
        if (fah2.auz() == null) {
            this.fyb = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_NO_OWNER);
            return;
        }
        if (this.fya.auz() != null) {
            this.fyb = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        aiq aiq2 = this.fya.fxz;
        boolean bl = SFDarkfallAlignmentRules.eka(aiq2.ayu());
        if (fah2.isLawful()) {
            if (!bl) {
                this.fyb = null;
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_LOW, new nmc(fah2.awc()));
                return;
            }
            if (!SFRaceAlliance.getRaceAllianceFromOrdinal(fah2.ktn()).containsRaceType(aiq2.axu())) {
                this.fyb = null;
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_WRONG_RACE, new nmc(fah2.awc()));
                return;
            }
        } else if (bl) {
            this.fyb = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_HIGH, new nmc(fah2.awc()));
            return;
        }
        this.fyd = fah2;
        this.fyc = (gsv)this.MessageDelegator.aap(25093, this.getGUID(), this.getGUID());
        this.fyc.fjk = fah2.awc();
        this.fyc.esz = fah2.auz();
        this.ael(fah2.awc());
    }

    private void aaa(gsv gsv2) {
        if (gsv2.esz == null) {
            this.fyb = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_NO_OWNER);
            return;
        }
        if (this.fya.auz() != null) {
            this.fyb = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        this.fyc = gsv2;
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), gsv2.esz);
        this.MessageDelegator.abd(fag2);
    }

    private void vdb() {
        fcw fcw2 = (fcw)this.MessageDelegator.aap(13918, this.getGUID(), this.fya.bte().getGUID());
        this.MessageDelegator.abd(fcw2);
    }

    private void ael(String string) {
        double d = this.MessageDelegator.fcs().TotalTime + 60.0;
        String[] stringArray = SFConfirmationDialogConstants.men;
        String string2 = "Do you want to apply for membership in the Clan " + string;
        bpy bpy2 = new bpy(this.GUID, d, string2, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, this.fya.bte().axt(), this.fya.bte().getGUID().getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(60.0);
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
        if (this.fyb == null) {
            return;
        }
        this.fyb = null;
        this.fyd = null;
        this.evk = null;
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        if (this.evk == null) {
            return;
        }
        if (this.fyb == null) {
            return;
        }
        if (this.fyc == null && this.fyd == null) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getClanApplicationButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    if (this.fyc != null) {
                        this.aho(this.fyc.esz);
                    } else {
                        this.aho(this.fyd.auz());
                    }
                    return;
                }
                case Decline: {
                    this.fyb = null;
                    break;
                }
            }
        } else {
            this.fyb = bpz2 instanceof bqb ? null : null;
        }
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    private void aho(SFGUID sFGUID) {
        if (this.fya.auz() != null) {
            this.fyb = null;
            this.fyc = null;
            this.fyd = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
            return;
        }
        if (this.fya.bte().uyx()) {
            this.fyb = null;
            this.fyc = null;
            this.fyd = null;
            this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_JOIN_REFUSED_ON_TUTORIAL_ISLAND);
            return;
        }
        if (sFGUID == null) {
            return;
        }
        eym eym2 = (eym)this.MessageDelegator.aap(13919, this.getGUID(), sFGUID);
        eym2.dak = this.fya.bte().aqf();
        eym2.lgd = this.fya.bte().ayu();
        eym2.pye = this.fya.bte().axu();
        eym2.aglh = this.fya.bte().axw();
        eym2.dbz = this.fya.bte().getGUID();
        this.MessageDelegator.abd(eym2);
    }

    private void aaa(eyn eyn2) {
        if (this.fyb == null) {
            return;
        }
        switch (eyn2.agn) {
            case 10: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_SYSTEM_NOT_READY, new nmc(this.fyc.fjk));
                break;
            }
            case 7: {
                assert (false) : "Can not happen due to previous check";
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_ALREADY_PROCESSING_APPLICATION, new nmc(this.fyc.fjk));
                break;
            }
            case 8: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_CLAN_CLOSED, new nmc(this.fyc.fjk));
                break;
            }
            case 6: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_PLAYER_BANNED, new nmc(this.fyc.fjk));
                break;
            }
            case 12: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_IN_KOS);
                break;
            }
            case 3: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_WRONG_RACE, new nmc(this.fyc.fjk));
                break;
            }
            case 5: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_LOW, new nmc(this.fyc.fjk));
                break;
            }
            case 4: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_ALIGNMENT_TOO_HIGH, new nmc(this.fyc.fjk));
                break;
            }
            case 11: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_PLAYER_ALREADY_HAS_CLAN);
                break;
            }
            case 9: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLCIATION_FAILED_PLAYER_ALREADY_APPLIED, new nmc(this.fyc.fjk));
                this.vdb();
                break;
            }
            case 2: {
                this.fya.bte().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_STATION_APPLICATION_SUCCESSFULL, new nmc(this.fyc.fjk));
                this.vdb();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        this.fyb = null;
        this.fyc = null;
        this.fyd = null;
    }
}

