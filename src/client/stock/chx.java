// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class chx
extends cgf {
    private gwn pek = null;
    private gwd pel = null;
    private boolean pem = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24582: {
                this.aaa((hbb)sFMessageBase);
                break;
            }
            case 24583: {
                this.aaa((hbc)sFMessageBase);
                break;
            }
            case 11106: {
                this.aaa((gwd)sFMessageBase);
                break;
            }
            case 11120: {
                this.aaa((gwn)sFMessageBase);
                break;
            }
            case 2578: {
                this.aaa((fqc)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, "SFClanTeleportChamberClientManager", "receiveMessage() Unhandled message :" + sFMessageBase.getClass().getName());
                assert (false);
                break;
            }
        }
    }

    private void aaa(hbb hbb2) {
        if (this.pem) {
            this.acy(8, -1);
            return;
        }
        if (this.pel != null) {
            this.acy(8, -1);
            return;
        }
        this.pem = true;
        hbb2.aal(this.getGUID());
        hbb2.bfa(hbb2.akfn);
        this.MessageDelegator.abd(hbb2);
    }

    private void aaa(hbc hbc2) {
        this.acy(hbc2.agn, hbc2.akfo);
        this.pem = false;
    }

    private void acy(int n, int n2) {
        switch (n) {
            case 1: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_INACTIVE, new nlg[0]);
                break;
            }
            case 7: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_PROCESS_CANCELED, new nlg[0]);
                break;
            }
            case 3: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_RECHARGING, new nlg[0]);
                break;
            }
            case 5: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NO_EXIT, new nlg[0]);
                break;
            }
            case 4: {
                nly nly2 = new nly(SFResourceConstants.brt(SFResourceConstants.uun));
                nly nly3 = new nly(String.valueOf(n2));
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NOT_ENOUGH_PORTAL_SHARDS, nly2, nly3);
                break;
            }
            case 0: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NO_OWNER, new nlg[0]);
                break;
            }
            case 2: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_IN_USE, new nlg[0]);
                break;
            }
            case 8: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_PLAYER_HAS_ALREADY_STARTED_A_SESSION, new nlg[0]);
                break;
            }
            case 10: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_PLAYER_FAR_FROM_CHAMBER, new nlg[0]);
                break;
            }
            case 11: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_RESTORING, new nlg[0]);
                break;
            }
            case 12: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CARRYING_OBELISK, new nlg[0]);
                break;
            }
            default: {
                this.aaq(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new nly("Teleportation request failed."));
            }
        }
    }

    protected final void aaq(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(gwn gwn2) {
        fqe fqe2 = (fqe)this.MessageDelegator.aap(2584, this.getGUID(), net.bpct);
        fqe2.ahye = gwn2.ahye;
        fqe2.aghr = gwn2.aghr;
        fqe2.aghs = gwn2.aghs;
        fqe2.aghj = gwn2.aghj;
        this.MessageDelegator.abd(fqe2);
        this.pek = gwn2;
    }

    private void aaa(gwd gwd2) {
        assert (gwd2.aghe != null);
        assert (gwd2.aghc != null);
        assert (gwd2.aghk != null);
        assert (gwd2.ahyd != null);
        assert (gwd2.aghe.length == gwd2.aghc.length && gwd2.aghc.length == gwd2.aghk.length && gwd2.aghk.length == gwd2.ahyd.length);
        this.pel = gwd2;
        this.pem = false;
        fqb fqb2 = (fqb)this.MessageDelegator.aap(2577, this.getGUID(), net.bpct);
        fqb2.aghe = gwd2.aghe;
        fqb2.aghc = gwd2.aghc;
        fqb2.aghk = gwd2.aghk;
        fqb2.ahyd = gwd2.ahyd;
        this.MessageDelegator.abd(fqb2);
    }

    private void aaa(fqc fqc2) {
        if (this.pel != null) {
            gwc gwc2 = (gwc)this.MessageDelegator.aap(11107, this.getGUID(), this.pel.aej());
            gwc2.lms = fqc2.yuo;
            this.MessageDelegator.aab(this.pel, gwc2);
            this.MessageDelegator.abd(gwc2);
            this.pel = null;
            return;
        }
        if (this.pek != null) {
            gwc gwc3 = (gwc)this.MessageDelegator.aap(11107, this.getGUID(), this.pek.aej());
            gwc3.lms = fqc2.yuo;
            this.MessageDelegator.abd(gwc3);
            this.pek = null;
            return;
        }
        nhv.aav(5, "SFClanTeleportChamberClientManager", "handleGuiTeleportationChamberSelectResponseMessage(): Got unexpected message, PortalViewMessage is null");
    }
}

