// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class mbk
extends mh {
    private SFClanBankAccessPolicy lGV = null;
    private int lGW = -1;

    public mbk(dzx dzx2) {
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
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeeBankPolicy()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        SFClanBankOperationType sFClanBankOperationType = SFClanBankOperationType.GetBankOperationPolicy;
        int n2 = this.bMO().VA();
        if (SFClanBankOperationType.isValidOrdinal(n2)) {
            sFClanBankOperationType = SFClanBankOperationType.getValueByOrdinal(n2);
        }
        switch (sFClanBankOperationType) {
            case GetBankOperationPolicy: {
                mbm mbm2 = (mbm)this.MessageDelegator.a(13939, this.getGUID(), this.bMN().eKK);
                this.MessageDelegator.w(mbm2);
                break;
            }
            case ChangeBankOperationPolicy: {
                this.lGW = this.bMO().bXb();
                if (SFClanBankAccessPolicy.isSafeOrdinal(this.lGW)) {
                    mbh mbh2 = (mbh)this.MessageDelegator.a(13941, this.getGUID(), this.bMN().eKK);
                    mbh2.lGD = this.lGW;
                    mbh2.kc = this.bMN().eNN.EC();
                    this.MessageDelegator.w(mbh2);
                    break;
                }
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(mbc mbc2) {
        SFClanBankOperationResultType sFClanBankOperationResultType = SFClanBankOperationResultType.getValueByOrdinal(mbc2.lGf);
        switch (sFClanBankOperationResultType) {
            case OPERATION_SUCCESSFULL: {
                String string = "Update clan_info Set BankPolicy=" + this.lGW + " Where GameID=" + bba + " And WorldID=" + bbb + " And ClanGUID=" + this.bMN().eKK.getGUID();
                bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
                bck2.dw("Darkfall");
                bck2.dx(string);
                this.MessageDelegator.b(bck2);
                break;
            }
            case REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                break;
            }
            case ERROR_IN_PROCESSING: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.Dt();
                break;
            }
            case UNKNOWN_RESULT: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.Dt();
                break;
            }
            case VALUE_ALREADY_SET: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_BANK_POLICY_STATE_ALREADY_SET, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
            }
        }
    }

    private void b(ekn ekn2) {
        int n2 = ekn2.getContext();
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.Dt();
            assert (false);
            return;
        }
        this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL, new String[0]));
        this.Dt();
    }

    private void a(mbf mbf2) {
        this.lGV = SFClanBankAccessPolicy.getValueByOrdinal(mbf2.lGp);
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.BankPolicyHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BankPolicyHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("CurrentClanBankPolicy", false);
        Element element2 = this.Dv().b(this.lGV.toString(), "ClanBankPolicyName", false);
        Element element3 = this.Dv().b(String.valueOf(this.lGV.ordinal()), "ClanBankPolicyIndex", false);
        Element element4 = this.Dv().b("Default", "ClanBankPolicyLabel", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        Element element5 = this.Dv().b("ClanBankPolicies", false);
        SFClanBankAccessPolicy[] sFClanBankAccessPolicyArray = SFClanBankAccessPolicy.values();
        for (SFClanBankAccessPolicy sFClanBankAccessPolicy : sFClanBankAccessPolicyArray) {
            Element element6 = this.Dv().b("ClanBankPolicy", false);
            Element element7 = this.Dv().b(sFClanBankAccessPolicy.toString(), "ClanBankPolicyName", false);
            Element element8 = this.Dv().b(String.valueOf(sFClanBankAccessPolicy.ordinal()), "ClanBankPolicyIndex", false);
            Element element9 = this.Dv().b("New", "ClanBankPolicyLabel", false);
            element6.appendChild(element7);
            element6.appendChild(element8);
            element6.appendChild(element9);
            element5.appendChild(element6);
        }
        node.appendChild(element);
        node.appendChild(element5);
        Element element10 = this.Dv().b("PostData", false);
        element10.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.BankPolicyHarvester.ordinal()), "PostSave", false));
        node.appendChild(element10);
        element10.appendChild(this.Dv().b(String.valueOf(SFClanBankOperationType.ChangeBankOperationPolicy.ordinal()), "PostOperation", false));
        node.appendChild(element10);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13940: {
                this.a((mbf)sFMessageBase);
                break;
            }
            case 13942: {
                this.a((mbc)sFMessageBase);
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
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.lGV = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

