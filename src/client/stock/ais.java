// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class ais {
    private final aiq dwi;
    bil[] dwj = null;

    ais(aiq aiq2) {
        this.dwi = aiq2;
    }

    public bil[] bbk() {
        return this.dwj;
    }

    public void aaa(bil[] bilArray) {
        this.dwj = bilArray;
    }

    void aae(eun eun2) {
        switch (eun2.kor()) {
            case 2323: {
                this.aaa((ety)eun2);
                break;
            }
            case 2334: {
                this.aaa((eul)eun2);
                break;
            }
            default: {
                if (!this.dwi.awu()) break;
                if (eun2.kor() == 2315) {
                    // empty if block
                }
                SFGUID sFGUID = net.acu(net.bpdb, this.dwi.axt());
                eun2.bfa(sFGUID);
                this.dwi.getMessageDelegator().abd(eun2);
            }
        }
    }

    private void aaa(eul eul2, euk euk2) {
        euk2.agbo = eul2.agbo;
        euk2.dbz = eul2.dbz;
        euk2.agbp = eul2.agbp;
        euk2.agbq = eul2.agbq;
        euk2.agbr = eul2.agbr;
        euk2.agbs = eul2.agbs;
        euk2.agbt = eul2.agbt;
        euk2.agbu = eul2.agbu;
    }

    private void aaa(eul eul2) {
        if (eul2.agbv == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal()) {
            if (this.dwi.azz().bdd()) {
                euk euk2 = (euk)this.dwi.getMessageDelegator().aap(2315, this.dwi.getGUID(), this.dwi.azj());
                this.aaa(eul2, euk2);
                this.dwi.getMessageDelegator().abd(euk2);
            } else {
                SFGUID sFGUID = net.acu(net.bpdb, this.dwi.axt());
                euj euj2 = (euj)this.dwi.getMessageDelegator().aap(2305, this.dwi.getGUID(), sFGUID);
                euj2.jth = 0;
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_NO_PARTY);
                euj2.agbe = null;
                this.dwi.getMessageDelegator().abc(euj2);
            }
        } else if (eul2.agbv == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal() || eul2.agbv == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS.ordinal() || eul2.agbv == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE.ordinal()) {
            if (this.dwi.auz() == null || this.dwi.auz().equals(SFGUID.RESERVED_GUID)) {
                SFGUID sFGUID = net.acu(net.bpdb, this.dwi.axt());
                euj euj3 = (euj)this.dwi.getMessageDelegator().aap(2305, this.dwi.getGUID(), sFGUID);
                euj3.jth = 0;
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_NO_CLAN);
                euj3.agbe = null;
                this.dwi.getMessageDelegator().abc(euj3);
            } else {
                euk euk3 = (euk)this.dwi.getMessageDelegator().aap(2315, this.dwi.getGUID(), this.dwi.auz());
                this.aaa(eul2, euk3);
                this.dwi.getMessageDelegator().abd(euk3);
            }
        }
    }

    private void aac(bil[] bilArray) {
        if (bilArray == null) {
            return;
        }
        for (bil bil2 : bilArray) {
            if (bil2 == null || bil2.dbz == null || (bil2.jrc & 0xFFFFFFEF) == 0 || this.dwi.ado(bil2.dbz)) continue;
            this.dwi.aaa(bil2.dbz, bil2.deo == null ? "" : bil2.deo, false, false);
        }
    }

    private void aaa(ety ety2) {
        if (ety2.aej().getNodeID() < 0 || ety2.aej().getNodeID() > 1023) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleChatIgnoreRequestMessage(): Ignoring " + String.valueOf(ety2) + " - not from a server");
            assert (false);
            return;
        }
        switch (ety2.aft) {
            case 0: {
                etz etz2 = (etz)this.dwi.getMessageDelegator().aap(2324, this.dwi.getGUID(), ety2.aej());
                etz2.agbi = ety2.aft;
                etz2.agbh = this.dwj;
                this.dwi.getMessageDelegator().abd(etz2);
                break;
            }
            case 1: {
                if (SFGamelogicServerStatus.atr().ats()) {
                    this.dwi.dqj.aaa(ety2.agbh);
                }
                this.dwj = ety2.agbh;
                this.dwi.avt();
                this.aac(ety2.agbh);
                break;
            }
            default: {
                assert (false) : "Unhandled SFChatIgnoreRequestMessage.RequestType";
                break;
            }
        }
    }
}

