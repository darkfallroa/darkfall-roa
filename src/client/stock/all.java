// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class all {
    private ekm MessageDelegator = null;
    private aiq egl = null;
    private boolean est = false;
    private ngg esu = null;
    private SFGUID esv = null;
    private boolean esw = true;
    private boolean esx = false;
    private int esy = 0;
    private SFGUID esz = null;
    private SFGUID eta = null;
    private boolean etb = false;
    private boolean etc = false;
    private List etd = ner.rzv();

    public boolean bir() {
        return this.est;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19975: {
                this.aaa((fgq)sFMessageBase);
                break;
            }
            case 19970: {
                this.aaa((fgp)sFMessageBase);
                break;
            }
            case 19974: {
                this.aaa((ffq)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 19978: {
                this.aaa((fgu)sFMessageBase);
                break;
            }
            case 20994: {
                this.aaa((fet)sFMessageBase);
                break;
            }
        }
    }

    public void bis() {
        this.aij(3);
    }

    public void bit() {
        this.aij(3);
    }

    public void biu() {
        this.aij(2);
    }

    public void aii(int n) {
    }

    private void aaa(ffq ffq2) {
        if (!this.est) {
            return;
        }
        if (this.eta != null) {
            this.bja();
        } else if (this.etb) {
            this.etc = true;
        }
        this.esz = null;
        this.biv();
    }

    private void biv() {
        this.est = false;
        this.esx = false;
        this.esv = null;
        this.esz = null;
        this.esu = null;
        this.esw = true;
        this.esy = 0;
        this.etd.clear();
    }

    public void aal(SFGUID sFGUID, SFGUID sFGUID2) {
        if (!this.est) {
            return;
        }
        if (SFGUID.equal(sFGUID, sFGUID2)) {
            return;
        }
        if (this.esw) {
            this.aik(1);
            this.est = false;
            this.esx = false;
            if (this.eta != null) {
                this.bja();
            }
            this.biv();
            return;
        }
        this.esx = true;
        this.esy = 1;
    }

    private void aij(int n) {
        if (!this.est) {
            return;
        }
        if (this.esw) {
            this.aik(n);
            if (this.eta != null) {
                this.bja();
            }
            this.biv();
            return;
        }
        this.esx = true;
        this.esy = n;
    }

    private void aik(int n) {
        fgn fgn2 = (fgn)this.MessageDelegator.aap(19976, this.egl.getGUID(), this.esz);
        fgn2.cmh(n);
        this.MessageDelegator.abd(fgn2);
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public aiq bes() {
        return this.egl;
    }

    public void aab(aiq aiq2) {
        this.egl = aiq2;
    }

    private void aaa(fgp fgp2) {
        this.esw = true;
        if (fgp2.kzg() == SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            if (fgp2.kzh()) {
                if (!this.biw()) assert (false);
                this.biv();
            } else if (this.esx) {
                this.aik(this.esy);
                if (!this.biw()) assert (false);
                this.biv();
            } else {
                if (!this.bix()) assert (false);
                this.biz();
            }
        } else {
            if (!this.biy()) assert (false);
            this.biv();
            SFClanConquestOperationsResult sFClanConquestOperationsResult = SFClanConquestOperationsResult.getValueByOrdinal(fgp2.kzg());
            this.aaa(sFClanConquestOperationsResult, fgp2);
        }
    }

    private void aaa(SFClanConquestOperationsResult sFClanConquestOperationsResult, fgp fgp2) {
        assert (this.egl != null);
        if (sFClanConquestOperationsResult == null) {
            return;
        }
        if (this.egl == null) {
            return;
        }
        switch (sFClanConquestOperationsResult) {
            case NO_RESULT: 
            case GENERIC_ERROR: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR, new nlg[]{null});
                break;
            }
            case CLAN_NOT_AT_WAR: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_NOT_AT_WAR, new nlg[]{null});
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED, new nlg[]{null});
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_RUNNING: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING, new nlg[]{null});
                break;
            }
            case OTHER_CLAN_ALREADY_IN_CHALLENGE: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_IN_CHALLENGE, new nlg[]{null});
                break;
            }
            case PLAYER_NOT_CLANMEMBER: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER, new nlg[]{null});
                break;
            }
            case MEMBER_RANK_NOT_SUFFICIENT: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, new nmc(SFClanRole.WARFARE_SPECIALIST.name()));
                break;
            }
            case NEUTRAL_CITY_ALREADY_TAKEN_OVER: {
                nmc nmc2 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NEUTRAL_CITY_MUST_WAIT, nmc2);
                break;
            }
            case NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT: {
                nmc nmc3 = new nmc(Integer.toString(fgp2.kzj()));
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, nmc3);
                break;
            }
            case OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE: {
                nmc nmc4 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE, nmc4);
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SUCCESS, new nlg[]{null});
                break;
            }
        }
    }

    private void aaa(fgq fgq2) {
        if (fgq2.jmw == null) {
            return;
        }
        if (fgq2.esv == null) {
            return;
        }
        if (this.egl.auz() == null || net.boys.equals(this.egl.auz())) {
            this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER, new nlg[]{null});
            return;
        }
        if (!this.egl.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, new nmc(SFClanRole.WARFARE_SPECIALIST.name()));
            return;
        }
        if (this.est) {
            this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING, new nlg[]{null});
            return;
        }
        SFGUID sFGUID = net.abd(this.egl.getGUID().getNodeID(), fgq2.esv);
        assert (this.esu == null);
        this.esu = this.agk(sFGUID);
        if (this.esu == null) {
            this.egl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
            return;
        }
        this.esv = sFGUID;
        this.est = true;
        this.esz = this.egl.auz();
        this.esw = false;
        SFGUID sFGUID2 = net.abd(this.egl.getGUID().getNodeID(), fgq2.jmw);
        fgo fgo2 = (fgo)this.MessageDelegator.aap(19969, this.egl.getGUID(), this.egl.auz());
        fgo2.alr(sFGUID2);
        fgo2.aot(this.egl.getGUID());
        fgo2.aru(this.egl.aek());
        fgo2.blt(Integer.MAX_VALUE);
        fgo2.avf(true);
        this.MessageDelegator.abd(fgo2);
    }

    private boolean biw() {
        if (this.egl.axi() == null) {
            this.esu = null;
            return false;
        }
        cec cec2 = (cec)this.egl.axi().hag().fgb();
        boolean bl = cec2.aaa(this.esv, this.esu, 1);
        this.biy();
        this.esv = null;
        this.esu = null;
        return bl;
    }

    private boolean bix() {
        if (!this.biw()) assert (false);
        return true;
    }

    private ngg agk(SFGUID sFGUID) {
        if (this.egl.axi() == null) {
            return null;
        }
        if (this.egl.axi().hag() == null) {
            return null;
        }
        if (this.egl.axi().hag().fgb() == null) {
            return null;
        }
        if (this.egl.axi().hag().fgb().fmj() == null) {
            return null;
        }
        return this.egl.axi().hag().fgb().fmj().ass(sFGUID);
    }

    private boolean biy() {
        if (this.egl.axi() == null) {
            this.esu = null;
            return true;
        }
        if (this.egl.axi().hag() == null) {
            this.esu = null;
            return false;
        }
        if (this.egl.axi().hag().fgb() == null) {
            this.esu = null;
            return false;
        }
        if (this.egl.axi().hag().fgb().fmj() == null) {
            this.esu = null;
            return false;
        }
        boolean bl = this.egl.axi().hag().fgb().fmj().aaa(this.esv, this.esu);
        return bl;
    }

    private void aac(gxy gxy2) {
        if (this.esu != null) {
            assert (this.esv != null);
            cec cec2 = (cec)this.egl.axi().hag().fgb();
            cec2.fmj().aaa(this.esv, this.esu);
            this.esu = null;
            this.esv = null;
        }
        this.esx = false;
        this.est = false;
    }

    private cdi aac(SFPhysicalObject sFPhysicalObject) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(sFPhysicalObject.getResourceType());
        assert (njb2 != null);
        afm afm2 = sFPhysicalObject.gvx().acx(1104);
        if (afm2 == null) {
            return null;
        }
        cdi cdi2 = new cdi();
        cdi2.ath(sFPhysicalObject.getGUID());
        cdi2.aai(sFPhysicalObject.getResourceType());
        cdi2.akx(sFPhysicalObject.gvv());
        cdi2.aac(njb2.fnn());
        cdi2.aag(afm2.ank());
        return cdi2;
    }

    private void aaa(fgu fgu2) {
        if (!this.est) {
            return;
        }
        if (this.esx) {
            return;
        }
        if (this.etb || this.eta == null) {
            this.etd.add(fgu2);
            return;
        }
        this.aab(fgu2);
    }

    private void aab(fgu fgu2) {
        assert (this.eta != null);
        fex fex2 = (fex)this.MessageDelegator.aap(20996, this.egl.getGUID(), net.boyy);
        fex2.qsr = this.eta;
        fex2.afnn = fgu2.ahiv ? 2 : 4;
        fex2.ahck = fgu2.ahiw;
        this.MessageDelegator.abd(fex2);
    }

    private void aaa(fet fet2) {
        this.etb = false;
        if (this.etc) {
            this.bja();
            this.etc = false;
            this.etd.clear();
            return;
        }
        if (fet2.qsr == null) {
            this.biz();
            return;
        }
        this.eta = fet2.qsr;
        for (fgu fgu2 : this.etd) {
            this.aab(fgu2);
        }
        this.etd.clear();
        this.egl.ayw().aqn();
    }

    private void biz() {
        if (this.eta != null) {
            this.bja();
        }
        if (this.etb) {
            this.etc = false;
            return;
        }
        fes fes2 = (fes)this.MessageDelegator.aap(20993, this.egl.getGUID(), net.boyy);
        fes2.blt(Integer.MAX_VALUE);
        assert (this.egl.axi() != null);
        assert (this.egl.axi().gdz() != null);
        fes2.aaa(SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO);
        fes2.dho = this.egl.axi().gdz().getGUID();
        fes2.eiy = this.egl.axi().getGUID();
        fes2.drz = this.egl.ayt();
        this.MessageDelegator.abd(fes2);
        this.etb = true;
    }

    private void bja() {
        if (this.etb) {
            this.etc = true;
            return;
        }
        if (this.eta == null) {
            return;
        }
        few few2 = (few)this.MessageDelegator.aap(20995, this.egl.getGUID(), net.boyy);
        few2.qsr = this.eta;
        this.MessageDelegator.abd(few2);
        this.eta = null;
        this.egl.ayw().aqo();
    }

    public boolean bjb() {
        return this.est && this.eta != null && !this.etc;
    }
}

