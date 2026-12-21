// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aln
extends cgf {
    private final aiq etg;
    private boolean est = false;
    private ngg esu = null;
    private SFGUID esv = null;
    private boolean esw = true;
    private boolean eth = false;
    private int eti = 0;
    private SFGUID etj = null;
    private SFVector3 etk = null;
    private boolean etl = true;
    private int etm = -1;
    private ngg etn = null;
    private SFGUID eto = null;
    private fgl etp = null;
    private eon etq = null;
    private int ckkk = 0;
    private int ckma = 0;
    private double ckmt = 0.0;
    private SFGUID ckmu = null;
    private ngg ckmv = null;
    private static final SFVector3 etr = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float ets = 0.5f;
    private static final float ett = 0.2f;
    private static final float etu = 0.75f;
    private static final float etv = 0.25f;
    private static final float etw = 10.0f;
    private static final SFVector3 etx = new SFVector3(0.0f, 1.0f, 0.0f);
    private Set ety = null;
    private static Set etz = ner.rzl();
    private boolean clul = false;

    public aln(aiq aiq2) {
        this.etg = aiq2;
        if (etz.isEmpty()) {
            for (int i = 0; i < amj.ezy.length; ++i) {
                etz.add(amj.ezy[i].toLowerCase());
            }
        }
    }

    public boolean bir() {
        return this.est;
    }

    public void aii(int n) {
        if (this.etg.axi() == null) {
            return;
        }
        if (this.etg.axi().gdz() == null) {
            return;
        }
        if (!this.etg.axi().gdz().isReadyToRun()) {
            return;
        }
        if (this.est) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_CANT_PLACE_CONQUEST_BEING_SET_UP);
            return;
        }
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (this.eth) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_IN_THE_PROCESS_OF_CHECKING);
            return;
        }
        if (!this.etg.ayj().canPlaceSiegeStone()) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (this.etg.axi().hah().goy().gni() != 3) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        if (this.etg.axi().hah().goy().gnl() != 1) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        if (this.etg.axi().hah().goy().gnm() != 6) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MUST_STAND_STILL_TO_PLACE);
            return;
        }
        this.eth = true;
        this.eti = n;
        SFVector3 sFVector3 = this.etg.axi().gdz().gav();
        sFVector3.y += 0.5f;
        this.etl = true;
        this.aab(sFVector3, etr, 0.75f);
    }

    private void aaa(msb msb2) {
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (!this.etg.ayj().canPlaceSiegeStone()) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (!msb2.bndo) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        this.etk = msb2.bndm;
        this.etj = this.etg.auz();
        fhc fhc2 = (fhc)this.MessageDelegator.aap(19981, this.getGUID(), this.etg.auz());
        fhc2.mvx = this.etg.getGUID();
        fhc2.ahjm = this.eti;
        fhc2.ahjl = this.etk;
        this.MessageDelegator.abd(fhc2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
            return;
        }
        if (!this.etg.ayj().canPlaceSiegeStone()) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanAccessLevelType.getRequiredRankToPlaceSiegeStone().getAccessLevelNameUtterance());
            return;
        }
        if (mrn2.ResourceTypes == null) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        if (this.etl) {
            int n = -1;
            float f = Float.MAX_VALUE;
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk || !(mrn2.bldl[i] < f)) continue;
                f = mrn2.bldl[i];
                n = i;
            }
            if (n < 0) {
                this.eth = false;
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
                return;
            }
            if (this.aaz(this.etg.axi().gdz().gaw())) {
                this.eth = false;
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_PLAYER_IN_NEWBIE_PROTECTION_ZONE);
                return;
            }
            this.etk = mrn2.aghs[n];
            this.etl = false;
            SFVector3 sFVector3 = new SFVector3(this.etk);
            sFVector3.y += 0.25f;
            this.aab(sFVector3, etx, 10.0f);
            return;
        }
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.ucg) || SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[i], SFResourceConstants.vaq)) continue;
            n = i;
            break;
        }
        if (n >= 0) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NO_SUITABLE_PLACEMENT_FOUND);
            return;
        }
        if (this.aaz(this.etk)) {
            this.eth = false;
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_PLAYER_IN_NEWBIE_PROTECTION_ZONE);
            return;
        }
        this.etj = this.etg.auz();
        fhc fhc2 = (fhc)this.MessageDelegator.aap(19981, this.getGUID(), this.etg.auz());
        fhc2.mvx = this.etg.getGUID();
        fhc2.ahjm = this.eti;
        fhc2.ahjl = this.etk;
        this.MessageDelegator.abd(fhc2);
    }

    private boolean aaz(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            return true;
        }
        return etz.contains(string.toLowerCase());
    }

    private void aaa(fhd fhd2) {
        assert (fhd2.agn != 0);
        this.eth = false;
        switch (fhd2.agn) {
            case 1: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_MEMBER_OF_A_CLAN);
                return;
            }
            case 2: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_SUFFICIENT_RANK, SFClanRole.WARFARE_SPECIALIST.getUtteranceString());
                return;
            }
            case 3: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_IN_A_CONQUEST);
                return;
            }
            case 4: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_NOT_IN_CORRECT_CONQUEST_STAGE);
                return;
            }
            case 5: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_MAX_NUMBER_OF_SIEGE_STONES_REACHED);
                return;
            }
            case 6: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_CLOSE_TO_OTHER_SIEGE_STONE);
                return;
            }
            case 7: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_ANOTHER_CLAN_MEMBER_IS_IN_THE_PROCESS_OF_PLACING_ONE);
                return;
            }
            case 8: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_CLOSE_TO_CHALLENGED_CITY_LIMITS);
                return;
            }
            case 9: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_TOO_FAR_AWAY_FROM_CHALLENGED_CITY_LIMITS);
                return;
            }
            case 12: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_INSIDE_ANOTHER_HOLDING);
                return;
            }
            case 10: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SIEGE_STONE_WRONG_SIEGE_STONE_TYPE_FOR_THIS_CHALLENGE);
                return;
            }
        }
        this.eth = true;
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.etg.getGUID());
        fwz2.acom = true;
        fwz2.nhn = this.eti;
        fwz2.ResourceType = this.eti;
        fwz2.gjm = 1;
        this.etg.receiveMessage(fwz2);
    }

    private void aaa(fxa fxa2) {
        assert (this.etj != null);
        this.eth = false;
        fhf fhf2 = (fhf)this.MessageDelegator.aap(19983, this.getGUID(), this.etj);
        fhf2.mvx = this.etg.getGUID();
        fhf2.ahjm = this.eti;
        fhf2.etk = this.etk;
        fhf2.dqb = this.etg.awb();
        fhf2.ahkc = fxa2.aikt;
        this.MessageDelegator.abd(fhf2);
    }

    public void bis() {
    }

    public void bit() {
    }

    public void biu() {
    }

    public void aal(SFGUID sFGUID, SFGUID sFGUID2) {
    }

    private void biv() {
        this.est = false;
        this.esv = null;
        this.esu = null;
        this.esw = true;
        this.clul = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19975: {
                this.aaa((fgq)sFMessageBase);
                break;
            }
            case 20028: {
                this.aaa((qcl)sFMessageBase);
                break;
            }
            case 19970: {
                this.aaa((fgp)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 19982: {
                this.aaa((fhd)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 20025: {
                this.aaa((fgs)sFMessageBase);
                break;
            }
            case 20026: {
                this.aaa((fgr)sFMessageBase);
                break;
            }
            case 17416: {
                this.aaa((eon)sFMessageBase);
                break;
            }
            case 20019: {
                this.aaa((fgz)sFMessageBase);
                break;
            }
            case 20016: {
                this.aaa((ffg)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            case 1030: {
                this.aaa((msb)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(fgq fgq2) {
        boolean bl;
        if (fgq2.jmw == null) {
            return;
        }
        if (fgq2.esv == null) {
            return;
        }
        if (!fgq2.ahiq && this.bue(fgq2.esv)) {
            this.aab(fgq2);
            return;
        }
        boolean bl2 = bl = this.etg.auz() == null || net.boys.equals(this.etg.auz());
        if (bl && !fgq2.ahiq) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER);
            return;
        }
        if (fgq2.ahiq && this.etg.bas()) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Freemium accounts cannot initiate rune glyph captures."));
            return;
        }
        if (!fgq2.ahiq) {
            if (!this.etg.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, SFClanRole.WARFARE_SPECIALIST.getUtteranceString());
                return;
            }
            if (this.etg.bas()) {
                // empty if block
            }
            if (this.est) {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CONQUEST_INITIATION_REQUEST_QUEUED);
                return;
            }
            if (this.eth) {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING);
                return;
            }
        }
        if (this.est || this.esu != null) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You are already contesting a glyph. Wait for that capture to finish before contesting another."));
            return;
        }
        SFGUID sFGUID = net.abd(this.etg.getGUID().getNodeID(), fgq2.esv);
        assert (this.esu == null);
        this.esu = this.agk(sFGUID);
        if (this.esu == null) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
            return;
        }
        this.esv = sFGUID;
        this.est = true;
        this.esw = false;
        SFGUID sFGUID2 = net.abd(this.etg.getGUID().getNodeID(), fgq2.jmw);
        SFGUID sFGUID3 = bl ? sFGUID2 : this.etg.auz();
        fgo fgo2 = (fgo)this.MessageDelegator.aap(19969, this.etg.getGUID(), sFGUID3);
        fgo2.alr(sFGUID2);
        fgo2.aot(this.etg.getGUID());
        fgo2.aru(this.etg.aek());
        if (fgq2.ahiq) {
            if (this.etg.axi() == null) {
                return;
            }
            fgo2.auu(this.etg.axi().gwd());
            fgo2.akn(this.etg.awb());
            SFRaceAlliance sFRaceAlliance = this.etg.bbc();
            if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
                sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(this.etg.axu());
            }
            boolean bl3 = this.clul = !SFDarkfallAlignmentRules.aaz(this.etg.isLawful(), this.etg.ayv());
            if (this.clul) {
                sFRaceAlliance = SFRaceAlliance.UNKNOWN;
            }
            fgo2.egv(sFRaceAlliance.ordinal());
            fgo2.blt(bl ? 0x7FFFFFFC : 0x7FFFFFFD);
        } else {
            fgo2.blt(Integer.MAX_VALUE);
        }
        fgo2.avf(true);
        this.MessageDelegator.abd(fgo2);
    }

    private void aaa(qcl qcl2) {
        if (qcl2.jmw == null) {
            return;
        }
        if (this.etg.axi() == null) {
            return;
        }
        SFGUID sFGUID = net.abd(this.etg.getGUID().getNodeID(), qcl2.jmw);
        fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.getGUID(), sFGUID);
        fbq2.blt(bpb.cdhg);
        fbq2.bgu(this.etg.axi().gwd());
        fbq2.ahp(this.etg.axi().gwd());
        this.MessageDelegator.abd(fbq2);
    }

    private void aaa(fgp fgp2) {
        this.esw = true;
        if (fgp2.kzg() == SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()) {
            if (!this.biw()) assert (false);
            this.biv();
        } else {
            if (!this.biy()) assert (false);
            this.biv();
            SFClanConquestOperationsResult sFClanConquestOperationsResult = SFClanConquestOperationsResult.getValueByOrdinal(fgp2.kzg());
            this.aaa(sFClanConquestOperationsResult, fgp2);
        }
    }

    private boolean biw() {
        if (this.etg.axi() == null) {
            this.esu = null;
            return false;
        }
        cec cec2 = (cec)this.etg.axi().hag().fgb();
        boolean bl = cec2.aaa(this.esv, this.esu, 1);
        this.biy();
        this.esv = null;
        this.esu = null;
        return bl;
    }

    private boolean biy() {
        if (this.etg.axi() == null) {
            this.esu = null;
            return true;
        }
        if (this.etg.axi().hag() == null) {
            this.esu = null;
            return false;
        }
        if (this.etg.axi().hag().fgb() == null) {
            this.esu = null;
            return false;
        }
        if (this.etg.axi().hag().fgb().fmj() == null) {
            this.esu = null;
            return false;
        }
        boolean bl = this.etg.axi().hag().fgb().fmj().aaa(this.esv, this.esu);
        return bl;
    }

    private void aac(gxy gxy2) {
        if (gxy2.lpb() == 17416 && gxy2.lpc() == 3210330) {
            if (this.ckma != 0) {
                this.ckma = 0;
                this.wlj();
                this.amp(10, 0);
            }
            return;
        }
        if (this.esu != null) {
            assert (this.esv != null);
            cec cec2 = (cec)this.etg.axi().hag().fgb();
            cec2.fmj().aaa(this.esv, this.esu);
            this.esu = null;
            this.esv = null;
        }
        this.est = false;
    }

    private boolean bue(SFGUID sFGUID) {
        cec cec2 = this.wlk();
        if (cec2 == null || sFGUID == null) {
            return false;
        }
        cdi cdi2 = cec2.ase(net.abd(this.etg.getGUID().getNodeID(), sFGUID));
        return cdi2 != null && cdi2.getResourceType() == SFResourceConstants.cook;
    }

    private void aab(fgq fgq2) {
        SFGUID sFGUID;
        ngg ngg2;
        int n;
        if (this.etg.axi() == null) {
            return;
        }
        if (this.etg.bas()) {
            this.amp(11, 0);
            return;
        }
        SFRaceAlliance sFRaceAlliance = this.etg.bbc();
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(this.etg.axu());
        }
        int n2 = n = sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN ? -1 : sFRaceAlliance.ordinal();
        if (n < 0 || !SFDarkfallAlignmentRules.aaz(this.etg.isLawful(), this.etg.ayv())) {
            this.amp(3, 0);
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (this.ckma != 0) {
            if (!rhi.aal(this.ckmt, d, 60.0)) {
                this.amp(12, 0);
                return;
            }
            nhv.aav(4, "SFPlayerConquestManager", "handleFactionClanstoneDeclaration() " + this.etg.awb() + ": declaration " + this.ckma + " was never answered; releasing its Faction Clanstone");
            this.ckma = 0;
            this.wlj();
        }
        if ((ngg2 = this.agk(sFGUID = net.abd(this.etg.getGUID().getNodeID(), fgq2.esv))) == null) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
            return;
        }
        this.ckmu = sFGUID;
        this.ckmv = ngg2;
        this.ckma = this.ckkk = rhi.ewr(this.ckkk);
        this.ckmt = d;
        SFGUID sFGUID2 = net.abd(this.etg.getGUID().getNodeID(), fgq2.jmw);
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID2);
        rov.aaa(eon2, n, this.ckma, this.etg.awb());
        eon2.ahp(this.etg.getGUID());
        eon2.avf(true);
        this.MessageDelegator.abd(eon2);
        nhv.aav(2, "SFPlayerConquestManager", "handleFactionClanstoneDeclaration() " + this.etg.awb() + " declares (request " + this.ckma + ") at stone " + String.valueOf(sFGUID2));
    }

    private void aai(eon eon2) {
        int n = rhi.aal(this.ckma, rov.aav(eon2), rov.aay(eon2));
        if (n == 0) {
            nhv.aav(4, "SFPlayerConquestManager", "handleFactionSiegeDeclareResult() " + this.etg.awb() + ": ignoring the answer for declaration " + rov.aav(eon2) + " from " + String.valueOf(eon2.aej()) + " (in flight: " + this.ckma + ", accepted: " + rov.aay(eon2) + ")");
            return;
        }
        this.ckma = 0;
        if (n == 1) {
            if (!this.wli()) {
                nhv.aav(4, "SFPlayerConquestManager", "handleFactionSiegeDeclareResult() " + this.etg.awb() + ": siege declared on " + rov.aax(eon2) + " but the Faction Clanstone could not be consumed");
            }
            return;
        }
        this.wlj();
        this.amp(rov.aba(eon2), rov.abc(eon2));
    }

    private void amp(int n, int n2) {
        this.etg.aac(SFChatConstants$ChatNotificationType.FACTION_SIEGE_REFUSED, rhc.amx(n, n2));
    }

    private boolean wli() {
        boolean bl = false;
        cec cec2 = this.wlk();
        if (cec2 != null && this.ckmu != null && this.ckmv != null) {
            bl = cec2.aaa(this.ckmu, this.ckmv, 1);
        }
        this.wlj();
        return bl;
    }

    private void wlj() {
        cec cec2 = this.wlk();
        if (cec2 != null && cec2.fmj() != null && this.ckmu != null && this.ckmv != null) {
            cec2.fmj().aaa(this.ckmu, this.ckmv);
        }
        this.ckmu = null;
        this.ckmv = null;
    }

    private cec wlk() {
        if (this.etg.axi() == null) {
            return null;
        }
        if (this.etg.axi().hag() == null) {
            return null;
        }
        if (!(this.etg.axi().hag().fgb() instanceof cec)) {
            return null;
        }
        return (cec)this.etg.axi().hag().fgb();
    }

    private ngg agk(SFGUID sFGUID) {
        if (this.etg.axi() == null) {
            return null;
        }
        if (this.etg.axi().hag() == null) {
            return null;
        }
        if (this.etg.axi().hag().fgb() == null) {
            return null;
        }
        if (this.etg.axi().hag().fgb().fmj() == null) {
            return null;
        }
        return this.etg.axi().hag().fgb().fmj().ass(sFGUID);
    }

    private void aaa(SFClanConquestOperationsResult sFClanConquestOperationsResult, fgp fgp2) {
        assert (this.etg != null);
        if (sFClanConquestOperationsResult == null) {
            return;
        }
        if (this.etg == null) {
            return;
        }
        switch (sFClanConquestOperationsResult) {
            case NO_RESULT: 
            case GENERIC_ERROR: 
            case DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_GENERIC_ERROR);
                break;
            }
            case CLAN_NOT_AT_WAR: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_NOT_AT_WAR);
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED);
                break;
            }
            case CONQUEST_CHALLENGE_ALREADY_RUNNING: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CHALLENGE_ALREADY_RUNNING);
                break;
            }
            case OTHER_CLAN_ALREADY_IN_CHALLENGE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_IN_CHALLENGE);
                break;
            }
            case PLAYER_NOT_CLANMEMBER: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER);
                break;
            }
            case PLAYER_NOT_CLANMEMBER_GLYPH: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_GLYPH_CONQUEST_PLAYER_NOT_CLAN_MEMBER);
                break;
            }
            case MEMBER_RANK_NOT_SUFFICIENT: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT, SFClanRole.WARFARE_SPECIALIST.getUtteranceString());
                break;
            }
            case NEUTRAL_CITY_ALREADY_TAKEN_OVER: {
                nmc nmc2 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NEUTRAL_CITY_MUST_WAIT, nmc2);
                break;
            }
            case NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT: {
                nmc nmc3 = new nmc(Integer.toString(fgp2.kzj()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, nmc3);
                break;
            }
            case OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE: {
                nmc nmc4 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE, nmc4);
                break;
            }
            case CLAN_TOO_SMALL_TO_START_A_CHALLENGE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_SIZE_INSUFFICIENT_TO_START_A_CHALLENGE);
                break;
            }
            case CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES);
                break;
            }
            case MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED);
                break;
            }
            case CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CITY_IS_ALREADY_IN_ACTIVE_CHALLENGE_BY_CLAN);
                break;
            }
            case GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.cdvr);
                break;
            }
            case GLYPH_IMMUNE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.cdvq);
                break;
            }
            case GLYPH_CHALLENGE_RACE_UNKNOWN: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, this.clul ? nfb.clwk : nfb.cdvw);
                break;
            }
            case GLYPH_LOCKED_BY_SIEGE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.cdvy);
                break;
            }
            case GATEWAY_GLYPH_NOT_CONTROLLED: {
                break;
            }
            case ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_ACTIVE_DEFENSE_CHALLENGE_IN_PROGRESS);
                break;
            }
            case TOO_SOON_TO_START_ANOTHER_CHALLENGE: {
                nmc nmc5 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_TOO_SOON_TO_START_ANOTHER_CHALLENGE, nmc5);
                break;
            }
            case CLAN_ALREADY_OWNS_CITY: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_ALREADY_OWNS_THIS_CITY);
                break;
            }
            case CLAN_ALREADY_CONTROLS_GLYPH: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_GLYPH_CONQUEST_CLAN_ALREADY_OWNS_THIS_CITY);
                break;
            }
            case RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_GLYPH_CONQUEST_RACE_ALLIANCE_ALREADY_OWNS);
                break;
            }
            case GLYPH_OWNED_BY_ALLIED_CLAN: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot contest a glyph held by a clan allied with yours."));
                break;
            }
            case ATTACKER_CLAN_IS_PROTECTED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.cxyl);
                break;
            }
            case RUNE_BATTLE_ALREADY_RUNNING: 
            case RUNE_GLYPH_PROTECTED: 
            case RUNE_WINDOW_CLOSED: 
            case RUNE_NOT_ENOUGH_PLAYERS: 
            case RUNE_GLYPH_UNAVAILABLE: {
                break;
            }
            case RUNE_DECLARE_NO_ANSWER: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, rqx.cqbr);
                break;
            }
            case NOT_ENOUGH_GOLD_IN_CLANVAULT: {
                nmc nmc6 = new nmc(Integer.toString(fgp2.kzj()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_NOT_ENOUGH_GOLD_IN_CLANVAULT, nmc6);
                break;
            }
            case CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_IS_ATTACKING_IN_ANOTHER_CHALLENGE);
                break;
            }
            case MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED);
                break;
            }
            case MAX_ATTACKERS_PER_CITY_REACHED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MAX_ATTACKERS_PER_CITY_REACHED);
                break;
            }
            case CANNOT_JOIN_CHALLENGE_AT_THIS_TIME: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_TOO_LATE_TO_JOIN_ACTIVE_CHALLENGE);
                break;
            }
            case MAX_CITY_DEFENCE_CHALLENGES_REACHED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLAN_ALREADY_DEFENDING_MAXIMUM_NUMBER_OF_CITIES);
                break;
            }
            case ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_ATTACKERS_CANNOT_REJOIN_CHALLENGES_AFTER_BEING_REMOVED);
                break;
            }
            case CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW: {
                nmc nmc7 = new nmc(SFGameTime.getFormattedDateStringFromSeconds(fgp2.kzi()));
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CITY_IS_IMMUNE_TO_CHALLENGES_DUE_TO_GRACE_PERIOD, nmc7);
                break;
            }
            case CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CLIENT_DECLINED_CONFIRMATION_REQUEST);
                break;
            }
            case CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CONFIRMATION_REQUEST_TIMED_OUT);
                break;
            }
            case OPERATION_SUCCESSFULL: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_SUCCESS);
                break;
            }
            case CLAN_IS_INVULNERABLE: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVULNERABLE);
                break;
            }
            case GLYPH_CHALLENGE_STARTED_SUCCESSFULLY: {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_GLYPH_CONQUEST_SUCCESS);
                break;
            }
            case RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS: {
                this.etg.aac(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS);
                break;
            }
            case RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS: {
                this.etg.aac(SFChatConstants$ChatNotificationType.RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS);
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("faction_siege_hint_use_faction_clanstone"));
                break;
            }
        }
    }

    private void aab(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sFVector32);
        mhp2.setLength(f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void aba(SFVector3 sFVector3) {
        mjl mjl2 = (mjl)this.MessageDelegator.aae(1042);
        int[] nArray = new int[]{SFResourceConstants.ulk};
        mjl2.blcw = nArray;
        mjl2.Position = sFVector3;
        mjl2.bkoy = -4098;
        mjl2.blcx = 1.0f;
        mjl2.blda = 1.5707964f;
        this.MessageDelegator.aaa(mjl2);
    }

    private void aaa(fgs fgs2) {
        if (fgs2.ehs() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerProtectionShardMessage() : Message BindStoneGUID is null!!!");
            assert (false);
            return;
        }
        if (fgs2.kzm() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerProtectionShardMessage() : Message ProtectionShardGUID is null!!!");
            assert (false);
            return;
        }
        if (!SFGamelogicInfo.sby().adz(fgs2.kzn(), SFResourceConstants.vas)) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerProtectionShardMessage() : Message ProtectionShardResourceType is invalid!!!... ResourceType = " + fgs2.kzn());
            assert (false);
            return;
        }
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER_PROTECTION_SHARD);
            return;
        }
        if (!this.etg.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT_PROTECTION_SHARD);
            return;
        }
        if (this.etp != null) {
            return;
        }
        this.eto = net.abd(this.etg.getGUID().getNodeID(), fgs2.kzm());
        assert (this.etn == null);
        this.etn = this.bjc();
        if (this.etn == null) {
            return;
        }
        this.etp = fgs2;
        this.agl(net.abd(this.etg.getGUID().getNodeID(), fgs2.ehs()));
    }

    private void aaa(fgr fgr2) {
        if (fgr2.ehs() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerExtensionShardMessage() : Message BindStoneGUID is null!!!");
            assert (false);
            return;
        }
        if (fgr2.kzk() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerExtensionShardMessage() : Message ExtensionShardGUID is null!!!");
            assert (false);
            return;
        }
        if (!SFGamelogicInfo.sby().adz(fgr2.kzl(), SFResourceConstants.vav)) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestPlayerExtensionShardMessage() : Message ExtensionShardResourceType is invalid!!!... ResourceType = " + fgr2.kzl());
            assert (false);
            return;
        }
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER_EXTENSION_SHARD);
            return;
        }
        if (!this.etg.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT_EXTENSION_SHARD);
            return;
        }
        if (this.etp != null) {
            return;
        }
        this.eto = net.abd(this.etg.getGUID().getNodeID(), fgr2.kzk());
        assert (this.etn == null);
        this.etn = this.bjc();
        if (this.etn == null) {
            return;
        }
        this.etp = fgr2;
        this.agl(net.abd(this.etg.getGUID().getNodeID(), fgr2.ehs()));
    }

    private void agl(SFGUID sFGUID) {
        eom eom2 = (eom)this.MessageDelegator.aap(17415, this.GUID, sFGUID);
        this.MessageDelegator.abd(eom2);
    }

    private void aaa(eon eon2) {
        if (rov.aat(eon2)) {
            if (eon2.hqo() == 3210331) {
                this.aai(eon2);
            } else {
                nhv.aav(4, "SFPlayerConquestManager", "handleBindStoneClanOwnerResponseMessage() dropping siege tag " + eon2.hqo() + " from " + String.valueOf(eon2.aej()));
            }
            return;
        }
        if (eon2.dxi().isFaction()) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_CANNOT_USE_PROTECTION_SHARDS_ON_FACTION_CITIES);
            this.bjd();
            this.etp = null;
            return;
        }
        if (this.etg.auz() == null || net.boys.equals(this.etg.auz())) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER_PROTECTION_SHARD);
            this.bjd();
            this.etp = null;
            return;
        }
        if (!this.etg.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
            this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT_PROTECTION_SHARD);
            this.bjd();
            this.etp = null;
            return;
        }
        if (this.etp == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleBindStoneClanOwnerResponseMessage() : No Request Waiting for Recieved Response!!!... Response = " + String.valueOf(eon2));
            assert (false);
            this.bjd();
            this.etp = null;
        } else if (this.etp instanceof fgs) {
            if (!eon2.auz().equals(this.etg.auz())) {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_PROTECTION_SHARD_FOR_CITY_NOT_OWNED, new nmc(eon2.dxa()));
                this.bjd();
                this.etp = null;
                return;
            }
            double d = SFResourceConstants.bvi(((fgs)this.etp).kzn());
            if (d <= 0.0) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleBindStoneClanOwnerResponseMessage() : No grace period for protection shard resource type!!!... ResourceType = " + ((fgs)this.etp).kzn());
                assert (false);
                this.bjd();
                this.etp = null;
                return;
            }
            this.aaa(eon2.bod(), d);
            this.etq = eon2;
        } else if (this.etp instanceof fgr) {
            if (!eon2.auz().equals(this.etg.auz())) {
                this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_EXTENSION_SHARD_FOR_CITY_NOT_OWNED, new nmc(eon2.dxa()));
                this.bjd();
                this.etp = null;
                return;
            }
            double d = SFResourceConstants.bvj(((fgr)this.etp).kzl());
            if (d <= 0.0) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleBindStoneClanOwnerResponseMessage() : No timer adjust time for extension shard resource type!!!... ResourceType = " + ((fgr)this.etp).kzl());
                assert (false);
                this.bjd();
                this.etp = null;
                return;
            }
            this.aab(eon2.bod(), d);
            this.etq = eon2;
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleBindStoneClanOwnerResponseMessage() : Unrecognised message instance!!!... ShardActivationMessage = " + String.valueOf(this.etp));
            assert (false);
            this.bjd();
            this.etp = null;
        }
    }

    private void aaa(SFGUID sFGUID, double d) {
        fgy fgy2 = (fgy)this.MessageDelegator.aap(20018, this.GUID, this.etg.auz());
        fgy2.als(sFGUID);
        fgy2.bgx(this.etg.getGUID());
        fgy2.agp(d);
        this.MessageDelegator.abd(fgy2);
    }

    private void aaa(fgz fgz2) {
        if (fgz2.bsg()) {
            this.bje();
        } else {
            this.bjd();
            switch (fgz2.kph()) {
                case 2: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_PROTECTION_SHARD_FOR_CITY_IN_CONQUEST, new nmc(this.etq.dxa()));
                    break;
                }
                case 3: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_PROTECTION_SHARD_WHILE_INITIATION_IN_PROGRESS, new nmc(this.etq.dxa()));
                    break;
                }
                case 6: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_PROTECTION_SHARD_FOR_CITY_IN_GRACE_PERIOD, new nmc(this.etq.dxa()), new nmc(SFClanConquestConfig.adg(fgz2.kym())));
                    break;
                }
                case 4: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER_PROTECTION_SHARD);
                    break;
                }
                case 5: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT_PROTECTION_SHARD);
                    break;
                }
                case 7: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_MORE_PROTECTION_SHARDS_YET, new nmc(this.etq.dxa()), new nmc(SFClanConquestConfig.adg(fgz2.kym())));
                }
            }
        }
        this.eto = null;
        this.etn = null;
        this.etp = null;
        this.etq = null;
    }

    private void aab(SFGUID sFGUID, double d) {
        fff fff2 = (fff)this.MessageDelegator.aap(20015, this.GUID, this.etg.auz());
        fff2.als(sFGUID);
        fff2.bgx(this.etg.getGUID());
        fff2.agh(d);
        this.MessageDelegator.abd(fff2);
    }

    private void aaa(ffg ffg2) {
        if (ffg2.bsg()) {
            this.bje();
        } else {
            this.bjd();
            switch (ffg2.kph()) {
                case 1: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_EXTENSION_SHARD_FOR_CITY_NOT_IN_CONQUEST, new nmc(this.etq.dxa()));
                    break;
                }
                case 2: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_PLAYER_NOT_CLAN_MEMBER_EXTENSION_SHARD);
                    break;
                }
                case 3: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_MEMBER_RANK_NOT_SUFFICIENT_EXTENSION_SHARD);
                    break;
                }
                case 4: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_EXTENSION_SHARD_FOR_CHALLENGE_SO_FAR_PROGRESSED, new nmc(this.etq.dxa()));
                    break;
                }
                case 5: {
                    this.etg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_CONQUEST_CANNOT_ACTIVATE_MORE_EXTENSION_SHARDS_YET, new nmc(this.etq.dxa()), new nmc(SFClanConquestConfig.adg(ffg2.emm())));
                }
            }
        }
        this.eto = null;
        this.etn = null;
        this.etp = null;
    }

    private ngg bjc() {
        if (this.etg.axi() == null) {
            return null;
        }
        if (this.etg.axi().hag() == null) {
            return null;
        }
        if (this.etg.axi().hag().fgb() == null) {
            return null;
        }
        if (this.etg.axi().hag().fgb().fmj() == null) {
            return null;
        }
        if (this.eto == null) {
            return null;
        }
        return this.etg.axi().hag().fgb().fmj().ass(this.eto);
    }

    private void bjd() {
        if (this.eto == null) {
            this.etn = null;
            return;
        }
        if (this.etn == null) {
            return;
        }
        if (this.etg.axi() == null) {
            this.etn = null;
            return;
        }
        if (this.etg.axi().hag() == null) {
            this.etn = null;
            return;
        }
        if (this.etg.axi().hag().fgb() == null) {
            this.etn = null;
            return;
        }
        if (this.etg.axi().hag().fgb().fmj() == null) {
            this.etn = null;
            return;
        }
        if (!this.etg.axi().hag().fgb().fmj().aaa(this.eto, this.etn)) {
            nhv.aav(5, this.getClass().getSimpleName(), "unlockShard() : Failed to release item lock!!!");
            assert (false);
        }
        this.etn = null;
    }

    private void bje() {
        if (this.eto == null) {
            return;
        }
        if (this.etn == null) {
            return;
        }
        if (this.etg.axi() == null) {
            return;
        }
        if (this.etg.axi().hag() == null) {
            return;
        }
        if (this.etg.axi().hag().fgb() == null) {
            return;
        }
        if (this.etg.axi().hag().fgb().fmj() == null) {
            return;
        }
        ((cec)this.etg.axi().hag().fgb()).aaa(this.eto, this.etn, 1);
        if (!this.etg.axi().hag().fgb().fmj().aaa(this.eto, this.etn)) {
            nhv.aav(5, this.getClass().getSimpleName(), "removeShard() : Failed to release item lock!!!");
            assert (false);
        }
    }

    public void bjf() {
        if (this.etg.auz() != null && !this.etg.auz().equals(net.boys)) {
            this.agm(this.etg.auz());
        }
        if (this.ety != null) {
            for (SFGUID sFGUID : this.ety) {
                this.agm(sFGUID);
            }
        }
    }

    public void bjg() {
        if (this.etg.auz() != null && !this.etg.auz().equals(net.boys)) {
            this.agm(this.etg.auz());
        }
        if (this.ety != null) {
            for (SFGUID sFGUID : this.ety) {
                this.agm(sFGUID);
            }
        }
    }

    private void agm(SFGUID sFGUID) {
        fgv fgv2 = (fgv)this.MessageDelegator.aap(20027, this.GUID, sFGUID);
        fgv2.agk(this.etg.axt());
        fgv2.aot(this.etg.getGUID());
        this.MessageDelegator.abd(fgv2);
    }

    public void agn(SFGUID sFGUID) {
        if (this.ety == null) {
            this.ety = ner.rzl();
        }
        if (!this.ety.contains(sFGUID)) {
            this.ety.add(sFGUID);
        }
    }
}

