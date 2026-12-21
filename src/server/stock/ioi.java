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
import spenefett.util.SFGUID;

public class ioi
extends mh {
    protected Map jar = kvs.cgz();
    protected Map jas = kvs.cgz();
    protected int jat = 0;
    protected int jau = 0;
    protected static final int jav = 1;
    protected static final int jaw = 0;
    protected int hJS = Filters$PoliticFilters.ALLIED.ordinal();
    protected int jax = Filters$SourceClanFilters.OurStanding.ordinal();

    public ioi(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeeDiplomacy()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.hJS = this.bMO().bJT();
        if (!Filters$PoliticFilters.isValidOrdinal(this.hJS)) {
            this.hJS = Filters$PoliticFilters.ALLIED.ordinal();
        }
        this.jax = this.bMO().bJU();
        if (!Filters$SourceClanFilters.isValidOrdinal(this.jax)) {
            this.jax = Filters$SourceClanFilters.OurStanding.ordinal();
        }
        gvd gvd2 = (gvd)this.MessageDelegator.a(13843, this.getGUID(), this.bMN().eKK);
        gvd2.Uk = this.bMN().eNN.EC();
        gvd2.SU = this.tK;
        gvd2.SV = 20;
        gvd2.hJT = this.jax == Filters$SourceClanFilters.OurStanding.ordinal();
        gvd2.hJS = this.hJS;
        this.MessageDelegator.w(gvd2);
    }

    protected void b(ktm ktm2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[ktm2.cvJ];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                int[] nArray = ktm2.kKt;
                int[] nArray2 = ktm2.kKu;
                SFGUID[] sFGUIDArray = ktm2.kKs;
                int[] nArray3 = ktm2.kKv;
                this.jat = (int)ktm2.kKr;
                this.jau = (int)ktm2.kKq;
                if (sFGUIDArray != null && sFGUIDArray.length > 0) {
                    this.tP = nArray.length;
                    this.tQ = ktm2.kKp;
                    for (int i2 = 0; i2 < nArray.length; ++i2) {
                        this.jar.put(sFGUIDArray[i2], new hir(nArray[i2], nArray2[i2], nArray3[i2]));
                    }
                    this.bHU();
                    return;
                }
                this.d();
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                return;
            }
            case INVALID_ACCESS_LEVEL: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                return;
            }
            case INVALID_OPERATION: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]));
                this.Dt();
                return;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                return;
            }
        }
    }

    protected void bHU() {
        Object object2;
        int n2 = 0;
        StringBuffer stringBuffer = new StringBuffer();
        for (Object object2 : this.jar.keySet()) {
            stringBuffer.append(((SFGUID)object2).getGUID());
            if (n2 < this.jar.size() - 1) {
                stringBuffer.append(",");
            }
            ++n2;
        }
        String string = "SELECT ClanName,ClanGUID FROM clan_info WHERE ClanGUID IN(" + stringBuffer + ")" + " AND WorldID=" + hip.bbb + " AND GameID=" + hip.bba;
        object2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        ((bck)object2).dw("Darkfall_Read");
        ((bck)object2).dx(string);
        this.MessageDelegator.b((SFMiddlewareMessage)object2);
    }

    protected void t(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            String string = null;
            SFGUID sFGUID = null;
            try {
                block8: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            string = cznArray[i3].toString();
                            continue block8;
                        }
                        case 1: {
                            sFGUID = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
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
            this.jas.put(sFGUID, string);
        }
        if (this.jar.size() != this.jas.size()) {
            // empty if block
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.DiplomacyHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.DiplomacyHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Clans", false);
        for (Object object : this.jar.keySet()) {
            hir hir2 = (hir)this.jar.get(object);
            int n3 = (Integer)hir2.fGI;
            int n4 = (Integer)hir2.fGJ;
            String string = (String)this.jas.get(object);
            if (string == null) {
                string = "System Error";
            }
            Element element2 = this.Dv().b("Clan", false);
            Element element3 = this.Dv().b(string, "ClanName", false);
            Element element4 = this.Dv().b((SFGUID)object, false);
            Element element5 = this.Dv().b("OurAffiliation", false);
            element5.appendChild(this.Dv().b(SFClanPoliticsTypes.getValueByOrdinal(n3).name().toLowerCase(), "AffiliationName", false));
            Element element6 = this.Dv().b("Affiliation", false);
            element6.appendChild(this.Dv().b(SFClanPoliticsTypes.getValueByOrdinal(n4).name().toLowerCase(), "AffiliationName", false));
            element2.appendChild(element3);
            element2.appendChild(element4);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element.appendChild(element2);
        }
        node.appendChild(element);
        if (this.tR) {
            Object object;
            Element element7 = this.Dv().b("StatsGridLiveFilters", false);
            object = this.Dv().b("StatsGridLiveFilter", false);
            for (int i2 = 0; i2 < Filters$PoliticFilters.values().length; ++i2) {
                Element element8 = this.Dv().b("PoliticFilter", false);
                element8.appendChild(this.Dv().b(String.valueOf(Filters$PoliticFilters.values()[i2].ordinal()), "Index", false));
                element8.appendChild(this.Dv().b(Filters$PoliticFilters.values()[i2].getName(), "Name", false));
                if (i2 == this.hJS) {
                    element8.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element8);
            }
            element7.appendChild((Node)object);
            Element element9 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$SourceClanFilters.values().length; ++i3) {
                Element element10 = this.Dv().b("SourceClanFilter", false);
                element10.appendChild(this.Dv().b(String.valueOf(Filters$SourceClanFilters.values()[i3].ordinal()), "Index", false));
                element10.appendChild(this.Dv().b(Filters$SourceClanFilters.values()[i3].getName(), "Name", false));
                if (i3 == this.jax) {
                    element10.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element9.appendChild(element10);
            }
            element7.appendChild(element9);
            node.appendChild(element7);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13844: {
                this.b((ktm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.t((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.jar = null;
        this.jas = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

