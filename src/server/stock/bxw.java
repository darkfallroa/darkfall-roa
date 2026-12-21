// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class bxw {
    private final jis gT;
    hph[] deX = null;

    bxw(jis jis2) {
        this.gT = jis2;
    }

    public hph[] Zb() {
        return this.deX;
    }

    public void a(hph[] hphArray) {
        this.deX = hphArray;
    }

    void d(ecm ecm2) {
        switch (ecm2.caC()) {
            case 2323: {
                this.a((jdi)ecm2);
                break;
            }
            case 2334: {
                this.a((gkt)ecm2);
                break;
            }
            default: {
                if (!this.gT.bQJ()) break;
                if (ecm2.caC() == 2315) {
                    // empty if block
                }
                SFGUID sFGUID = bvd.i(bvd.cXO, this.gT.uD());
                ecm2.hD(sFGUID);
                this.gT.getMessageDelegator().w(ecm2);
            }
        }
    }

    private void a(gkt gkt2, jaz jaz2) {
        jaz2.dNi = gkt2.dNi;
        jaz2.kT = gkt2.kT;
        jaz2.gcy = gkt2.gcy;
        jaz2.dNj = gkt2.dNj;
        jaz2.dNk = gkt2.dNk;
        jaz2.dNl = gkt2.dNl;
        jaz2.dNm = gkt2.dNm;
        jaz2.dNn = gkt2.dNn;
    }

    private void a(gkt gkt2) {
        if (gkt2.hqI == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal()) {
            if (this.gT.bRx().bfI()) {
                jaz jaz2 = (jaz)this.gT.getMessageDelegator().a(2315, this.gT.getGUID(), this.gT.uz());
                this.a(gkt2, jaz2);
                this.gT.getMessageDelegator().w(jaz2);
            } else {
                SFGUID sFGUID = bvd.i(bvd.cXO, this.gT.uD());
                heu heu2 = (heu)this.gT.getMessageDelegator().a(2305, this.gT.getGUID(), sFGUID);
                heu2.aKN = 0;
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_NO_PARTY);
                heu2.aKO = null;
                this.gT.getMessageDelegator().d(heu2);
            }
        } else if (gkt2.hqI == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal() || gkt2.hqI == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS.ordinal() || gkt2.hqI == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE.ordinal()) {
            if (this.gT.nu() == null || this.gT.nu().equals(SFGUID.RESERVED_GUID)) {
                SFGUID sFGUID = bvd.i(bvd.cXO, this.gT.uD());
                heu heu3 = (heu)this.gT.getMessageDelegator().a(2305, this.gT.getGUID(), sFGUID);
                heu3.aKN = 0;
                heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_NO_CLAN);
                heu3.aKO = null;
                this.gT.getMessageDelegator().d(heu3);
            } else {
                jaz jaz3 = (jaz)this.gT.getMessageDelegator().a(2315, this.gT.getGUID(), this.gT.nu());
                this.a(gkt2, jaz3);
                this.gT.getMessageDelegator().w(jaz3);
            }
        }
    }

    private void a(jdi jdi2) {
        if (jdi2.cC().getNodeID() < 0 || jdi2.cC().getNodeID() > 1023) {
            dkh.c(4, this.getClass().getSimpleName(), "handleChatIgnoreRequestMessage(): Ignoring " + jdi2 + " - not from a server");
            assert (false);
            return;
        }
        switch (jdi2.ia) {
            case 0: {
                pr pr2 = (pr)this.gT.getMessageDelegator().a(2324, this.gT.getGUID(), jdi2.cC());
                pr2.KK = jdi2.ia;
                pr2.KL = this.deX;
                this.gT.getMessageDelegator().w(pr2);
                break;
            }
            case 1: {
                this.deX = jdi2.KL;
                break;
            }
            default: {
                assert (false) : "Unhandled SFChatIgnoreRequestMessage.RequestType";
                break;
            }
        }
    }
}

