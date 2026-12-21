// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cgs
extends cgf
implements cgj {
    private Map ozd = ner.rzk();
    private cuv oxy = null;
    private double cbd = -1.0;
    private cgr oze = null;
    private double ozf = -1.0;
    private static final double ozg = 0.1;

    public cuv fvk() {
        return this.oxy;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.oxy == null) {
            return;
        }
        if (this.oxy.gdz() == null) {
            return;
        }
        if (sFGameTime.TotalTime < this.cbd) {
            return;
        }
        this.cbd = sFGameTime.TotalTime + 0.1;
        cgr cgr2 = this.fvn();
        if (this.oze == null) {
            if (cgr2 != null) {
                this.oze = cgr2;
                this.ozf = this.oze.ozc.gxs();
                this.fvo();
            }
        } else if (cgr2 == null) {
            this.fvp();
            this.oze = null;
            this.ozf = -1.0;
        } else if (cgr2 != this.oze) {
            this.oze = cgr2;
            this.ozf = this.oze.ozc.gxs();
            this.fvo();
        } else if (this.ozf != this.oze.ozc.gxs()) {
            this.ozf = this.oze.ozc.gxs();
            this.fvq();
        }
    }

    public void aaa(crg crg2) {
        assert (crg2 != null);
        cgr cgr2 = (cgr)this.ozd.get(crg2.getGUID());
        if (cgr2 != null) {
            nhv.aav(5, "SFClanStoneManagement", "notifyClanStoneCreated() ClanStoneInfo for clanstone " + String.valueOf(crg2.getGUID()) + " already exists.");
            return;
        }
        cgr2 = new cgr();
        cgr2.ozc = crg2;
        this.ozd.put(cgr2.ozc.getGUID(), cgr2);
        nhv.aav(0, "SFClanStoneManagement", "notifyClanStoneCreated() Created " + String.valueOf(cgr2));
    }

    public void aui(SFGUID sFGUID) {
        assert (sFGUID != null);
        cgr cgr2 = (cgr)this.ozd.remove(sFGUID);
        if (cgr2 == null) {
            nhv.aav(5, "SFClanStoneManagement", "notifyClanStoneRemoved() Could not find clanstoneinfo for clanstone " + String.valueOf(sFGUID));
            return;
        }
        if (cgr2 == this.oze) {
            this.oze = null;
        }
        nhv.aav(0, "SFClanStoneManagement", "notifyClanStoneRemoved() Removed " + String.valueOf(cgr2));
    }

    public void abr(cdi cdi2) {
        Object object;
        SFGUID sFGUID = null;
        cgr cgr2 = this.fvn();
        if (cgr2 != null) {
            sFGUID = cgr2.ozc.getGUID();
        } else {
            object = (cgk)this.MessageDelegator.kbw().kbs().aad(net.bpbq);
            if (object != null) {
                sFGUID = ((cgk)object).wwk();
            }
        }
        if (sFGUID == null) {
            this.aad(SFChatConstants$ChatNotificationType.FACTION_SIEGE_REFUSED, rhc.amx(5, 0));
            return;
        }
        object = (fgq)this.MessageDelegator.aap(19975, this.getGUID(), net.dgh);
        ((fgq)object).jmw = sFGUID;
        ((fgq)object).esv = cdi2.getGUID();
        this.MessageDelegator.abc((SFMessageBase)object);
    }

    private cgr fvn() {
        float f = Float.MAX_VALUE;
        cgr cgr2 = null;
        Collection collection = this.ozd.values();
        for (cgr cgr3 : collection) {
            if (cgr3.ozc.dxc() == null) continue;
            SFVector3 sFVector3 = this.oxy.gdz().gav();
            sFVector3.subtract(cgr3.ozc.dxc());
            float f2 = sFVector3.length();
            if (!(f2 <= cgr3.ozc.dxb()) || !(f2 < f)) continue;
            f = f2;
            cgr2 = cgr3;
        }
        return cgr2;
    }

    private void fvo() {
        nmc nmc2 = new nmc(this.oze.ozc.dxa());
        if (this.oze.ozc.gxr() == null || this.oze.ozc.gxr().equals("")) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_ENTERED_FREE_CITY;
            this.aad(sFChatConstants$ChatNotificationType, nmc2);
        }
    }

    private void fvp() {
        nmc nmc2 = new nmc(this.oze.ozc.dxa());
        if (this.oze.ozc.gxr() == null || this.oze.ozc.gxr().equals("")) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_LEFT_FREE_CITY;
            this.aad(sFChatConstants$ChatNotificationType, nmc2);
        }
    }

    private void aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void fvq() {
        nmc nmc2 = new nmc(this.oze.ozc.dxa());
        if (this.oze.ozc.gxr() != null && this.oze.ozc.gxr() != "") {
            nmc nmc3 = new nmc(this.oze.ozc.gxr());
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OWNER_NEW_CLAN;
            this.aad(sFChatConstants$ChatNotificationType, nmc2, nmc3);
        } else {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_OWNER_NO_CLAN;
            this.aad(sFChatConstants$ChatNotificationType, nmc2);
        }
    }

    public void abs(cdi cdi2) {
        if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vas)) {
            nhv.aav(5, this.getClass().getSimpleName(), "activateProtectionShard() : Invalid Item ResourceType!!!... ResourceType = " + cdi2.getResourceType() + "... ResourceName = " + cdi2.getResourceName());
            assert (false);
            return;
        }
        cgr cgr2 = this.fvn();
        if (cgr2 == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_TOO_FAR_FROM_CITY_TO_ACTIVATE_PROTECTION_SHARD, new nlg[0]);
            return;
        }
        fgs fgs2 = (fgs)this.MessageDelegator.aap(20025, this.GUID, net.dgh);
        fgs2.alr(cgr2.ozc.getGUID());
        fgs2.bhd(cdi2.getGUID());
        fgs2.cmx(cdi2.getResourceType());
        this.MessageDelegator.abd(fgs2);
    }

    public void abt(cdi cdi2) {
        if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vav)) {
            nhv.aav(5, this.getClass().getSimpleName(), "activateExtensionShard() : Invalid Item ResourceType!!!... ResourceType = " + cdi2.getResourceType() + "... ResourceName = " + cdi2.getResourceName());
            assert (false);
            return;
        }
        cgr cgr2 = this.fvn();
        if (cgr2 == null) {
            this.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_TOO_FAR_FROM_CITY_TO_ACTIVATE_EXTENSION_SHARD, new nlg[0]);
            return;
        }
        fgr fgr2 = (fgr)this.MessageDelegator.aap(20026, this.GUID, net.dgh);
        fgr2.alr(cgr2.ozc.getGUID());
        fgr2.bhc(cdi2.getGUID());
        fgr2.cmw(cdi2.getResourceType());
        this.MessageDelegator.abd(fgr2);
    }
}

