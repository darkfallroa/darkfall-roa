// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.framework.webgate.Filters$SourceClanFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edp
extends ecb {
    protected Map abtx = ner.rzk();
    protected Map abty = ner.rzk();
    protected int abtz = 0;
    protected int abua = 0;
    protected static final int abub = 1;
    protected static final int abuc = 0;
    protected int aboi = Filters$PoliticFilters.ALLIED.ordinal();
    protected int aboh = Filters$SourceClanFilters.OurStanding.ordinal();

    public edp(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canSeeDiplomacy()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.aboi = this.kly().kmk();
        if (!Filters$PoliticFilters.isValidOrdinal(this.aboi)) {
            this.aboi = Filters$PoliticFilters.ALLIED.ordinal();
        }
        this.aboh = this.kly().kml();
        if (!Filters$SourceClanFilters.isValidOrdinal(this.aboh)) {
            this.aboh = Filters$SourceClanFilters.OurStanding.ordinal();
        }
        fch fch2 = (fch)this.MessageDelegator.aap(13843, this.getGUID(), this.klx().abny);
        fch2.dqd = this.klx().abob.kle();
        fch2.afxe = this.lfq;
        fch2.afxf = 20;
        fch2.agqw = this.aboh == Filters$SourceClanFilters.OurStanding.ordinal();
        fch2.aboi = this.aboi;
        this.MessageDelegator.abd(fch2);
    }

    protected void aab(fci fci2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[fci2.aglz];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                int[] nArray = fci2.agrb;
                int[] nArray2 = fci2.agrc;
                SFGUID[] sFGUIDArray = fci2.agra;
                int[] nArray3 = fci2.agrd;
                this.abtz = (int)fci2.agqz;
                this.abua = (int)fci2.agqy;
                if (sFGUIDArray != null && sFGUIDArray.length > 0) {
                    this.lfu = nArray.length;
                    this.lfv = fci2.agqx;
                    for (int i = 0; i < nArray.length; ++i) {
                        this.abtx.put(sFGUIDArray[i], new nlc(nArray[i], nArray2[i], nArray3[i]));
                    }
                    this.kna();
                    return;
                }
                this.kls();
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                return;
            }
            case INVALID_ACCESS_LEVEL: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                return;
            }
            case INVALID_OPERATION: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.kjz();
                return;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                return;
            }
        }
    }

    protected void kna() {
        Object object2;
        int n = 0;
        StringBuffer stringBuffer = new StringBuffer();
        for (Object object2 : this.abtx.keySet()) {
            stringBuffer.append(((SFGUID)object2).getGUID());
            if (n < this.abtx.size() - 1) {
                stringBuffer.append(",");
            }
            ++n;
        }
        String string = "SELECT ClanName,ClanGUID FROM clan_info WHERE ClanGUID IN(" + String.valueOf(stringBuffer) + ") AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        object2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        ((mam)object2).blg("Darkfall_Read");
        ((mam)object2).blh(string);
        this.MessageDelegator.aab((SFMiddlewareMessage)object2);
    }

    protected void abp(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            String string = null;
            SFGUID sFGUID = null;
            try {
                block8: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            string = nojArray[j].toString();
                            continue block8;
                        }
                        case 1: {
                            sFGUID = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            catch (NullPointerException nullPointerException) {
                continue;
            }
            this.abty.put(sFGUID, string);
        }
        if (this.abtx.size() != this.abty.size()) {
            // empty if block
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.DiplomacyHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.DiplomacyHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Clans", false);
        for (Object object : this.abtx.keySet()) {
            nlc nlc2 = (nlc)this.abtx.get(object);
            int n2 = (Integer)nlc2.bszv;
            int n3 = (Integer)nlc2.bszw;
            String string = (String)this.abty.get(object);
            if (string == null) {
                string = "System Error";
            }
            Element element2 = this.kka().aal("Clan", false);
            Element element3 = this.kka().aac(string, "ClanName", false);
            Element element4 = this.kka().abj((SFGUID)object, false);
            Element element5 = this.kka().aal("OurAffiliation", false);
            element5.appendChild(this.kka().aac(SFClanPoliticsTypes.getValueByOrdinal(n2).name().toLowerCase(), "AffiliationName", false));
            Element element6 = this.kka().aal("Affiliation", false);
            element6.appendChild(this.kka().aac(SFClanPoliticsTypes.getValueByOrdinal(n3).name().toLowerCase(), "AffiliationName", false));
            element2.appendChild(element3);
            element2.appendChild(element4);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element.appendChild(element2);
        }
        node.appendChild(element);
        if (this.abni) {
            Object object;
            Element element7 = this.kka().aal("StatsGridLiveFilters", false);
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$PoliticFilters.values().length; ++i) {
                Element element8 = this.kka().aal("PoliticFilter", false);
                element8.appendChild(this.kka().aac(String.valueOf(Filters$PoliticFilters.values()[i].ordinal()), "Index", false));
                element8.appendChild(this.kka().aac(Filters$PoliticFilters.values()[i].getName(), "Name", false));
                if (i == this.aboi) {
                    element8.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element8);
            }
            element7.appendChild((Node)object);
            Element element9 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$SourceClanFilters.values().length; ++i) {
                Element element10 = this.kka().aal("SourceClanFilter", false);
                element10.appendChild(this.kka().aac(String.valueOf(Filters$SourceClanFilters.values()[i].ordinal()), "Index", false));
                element10.appendChild(this.kka().aac(Filters$SourceClanFilters.values()[i].getName(), "Name", false));
                if (i == this.aboh) {
                    element10.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element9.appendChild(element10);
            }
            element7.appendChild(element9);
            node.appendChild(element7);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13844: {
                this.aab((fci)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.abp((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abtx = null;
        this.abty = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

