// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class kqh
extends esw {
    private exc kGG = null;
    private boolean kGH = false;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24582: {
                this.a((bgg)sFMessageBase);
                break;
            }
            case 24583: {
                this.a((iou)sFMessageBase);
                break;
            }
            case 11106: {
                this.a((exc)sFMessageBase);
                break;
            }
            case 2578: {
                this.a((ni)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, "SFClanTeleportChamberClientManager", "receiveMessage() Unhandled message :" + sFMessageBase.getClass().getName());
                assert (false);
                break;
            }
        }
    }

    private void a(bgg bgg2) {
        if (this.kGH) {
            this.bX(8, -1);
            return;
        }
        if (this.kGG != null) {
            this.bX(8, -1);
            return;
        }
        this.kGH = true;
        bgg2.l(this.getGUID());
        bgg2.hD(bgg2.cpO);
        this.MessageDelegator.w(bgg2);
    }

    private void a(iou iou2) {
        this.bX(iou2.cW, iou2.jaT);
        this.kGH = false;
    }

    private void bX(int n2, int n3) {
        switch (n2) {
            case 1: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_INACTIVE, new hbe[0]);
                break;
            }
            case 7: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_PROCESS_CANCELED, new hbe[0]);
                break;
            }
            case 3: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_RECHARGING, new hbe[0]);
                break;
            }
            case 5: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NO_EXIT, new hbe[0]);
                break;
            }
            case 4: {
                lns lns2 = new lns(lft.Jn(lft.lds));
                lns lns3 = new lns(String.valueOf(n3));
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NOT_ENOUGH_PORTAL_SHARDS, lns2, lns3);
                break;
            }
            case 0: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_NO_OWNER, new hbe[0]);
                break;
            }
            case 2: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_IN_USE, new hbe[0]);
                break;
            }
            case 8: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_PLAYER_HAS_ALREADY_STARTED_A_SESSION, new hbe[0]);
                break;
            }
            case 10: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_PLAYER_FAR_FROM_CHAMBER, new hbe[0]);
                break;
            }
            case 11: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PORTAL_CHAMBER_RESTORING, new hbe[0]);
                break;
            }
            default: {
                this.j(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, new lns("Teleportation request failed."));
            }
        }
    }

    protected final void j(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray != null && hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void a(exc exc2) {
        assert (exc2.fGE != null);
        assert (exc2.fGF != null);
        assert (exc2.fGG != null);
        assert (exc2.fGH != null);
        assert (exc2.fGE.length == exc2.fGF.length && exc2.fGF.length == exc2.fGG.length && exc2.fGG.length == exc2.fGH.length);
        this.kGG = exc2;
        this.kGH = false;
        gfl gfl2 = (gfl)this.MessageDelegator.a(2577, this.getGUID(), bvd.cXH);
        gfl2.fGE = exc2.fGE;
        gfl2.fGF = exc2.fGF;
        gfl2.fGG = exc2.fGG;
        gfl2.fGH = exc2.fGH;
        this.MessageDelegator.w(gfl2);
    }

    private void a(ni ni2) {
        if (this.kGG == null) {
            dkh.c(5, "SFClanTeleportChamberClientManager", "handleGuiTeleportationChamberSelectResponseMessage(): Got unexpected message, PortalViewMessage is null");
            return;
        }
        dqg dqg2 = (dqg)this.MessageDelegator.a(11107, this.getGUID(), this.kGG.cC());
        dqg2.kb = ni2.Ha;
        this.MessageDelegator.a(this.kGG, dqg2);
        this.MessageDelegator.w(dqg2);
        this.kGG = null;
    }
}

