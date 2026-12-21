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

public class ecm
extends ecb {
    private SFClanBankAccessPolicy abpe = null;
    private int abpf = -1;

    public ecm(ecf ecf2) {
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
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canSeeBankPolicy()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFClanBankOperationType sFClanBankOperationType = SFClanBankOperationType.GetBankOperationPolicy;
        int n = this.kly().kkn();
        if (SFClanBankOperationType.isValidOrdinal(n)) {
            sFClanBankOperationType = SFClanBankOperationType.getValueByOrdinal(n);
        }
        switch (sFClanBankOperationType) {
            case GetBankOperationPolicy: {
                eyt eyt2 = (eyt)this.MessageDelegator.aap(13939, this.getGUID(), this.klx().abny);
                this.MessageDelegator.abd(eyt2);
                break;
            }
            case ChangeBankOperationPolicy: {
                this.abpf = this.kly().kmb();
                if (SFClanBankAccessPolicy.isSafeOrdinal(this.abpf)) {
                    eyp eyp2 = (eyp)this.MessageDelegator.aap(13941, this.getGUID(), this.klx().abny);
                    eyp2.aglv = this.abpf;
                    eyp2.aglw = this.klx().abob.kle();
                    this.MessageDelegator.abd(eyp2);
                    break;
                }
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
        }
    }

    private void aaa(eyq eyq2) {
        SFClanBankOperationResultType sFClanBankOperationResultType = SFClanBankOperationResultType.getValueByOrdinal(eyq2.aglx);
        switch (sFClanBankOperationResultType) {
            case OPERATION_SUCCESSFULL: {
                String string = "Update clan_info Set BankPolicy=" + this.abpf + " Where GameID=" + abkw + " And WorldID=" + abkx + " And ClanGUID=" + this.klx().abny.getGUID();
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Darkfall");
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                break;
            }
            case REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                break;
            }
            case ERROR_IN_PROCESSING: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
                this.kjz();
                break;
            }
            case UNKNOWN_RESULT: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
                this.kjz();
                break;
            }
            case VALUE_ALREADY_SET: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_BANK_POLICY_STATE_ALREADY_SET, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
            }
        }
    }

    private void aax(man man2) {
        int n = man2.qqw();
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.kjz();
            assert (false);
            return;
        }
        this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL, new String[0]));
        this.kjz();
    }

    private void aaa(eyu eyu2) {
        this.abpe = SFClanBankAccessPolicy.getValueByOrdinal(eyu2.abou);
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.BankPolicyHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BankPolicyHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("CurrentClanBankPolicy", false);
        Element element2 = this.kka().aac(this.abpe.toString(), "ClanBankPolicyName", false);
        Element element3 = this.kka().aac(String.valueOf(this.abpe.ordinal()), "ClanBankPolicyIndex", false);
        Element element4 = this.kka().aac("Default", "ClanBankPolicyLabel", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        Element element5 = this.kka().aal("ClanBankPolicies", false);
        SFClanBankAccessPolicy[] sFClanBankAccessPolicyArray = SFClanBankAccessPolicy.values();
        for (SFClanBankAccessPolicy sFClanBankAccessPolicy : sFClanBankAccessPolicyArray) {
            Element element6 = this.kka().aal("ClanBankPolicy", false);
            Element element7 = this.kka().aac(sFClanBankAccessPolicy.toString(), "ClanBankPolicyName", false);
            Element element8 = this.kka().aac(String.valueOf(sFClanBankAccessPolicy.ordinal()), "ClanBankPolicyIndex", false);
            Element element9 = this.kka().aac("New", "ClanBankPolicyLabel", false);
            element6.appendChild(element7);
            element6.appendChild(element8);
            element6.appendChild(element9);
            element5.appendChild(element6);
        }
        node.appendChild(element);
        node.appendChild(element5);
        Element element10 = this.kka().aal("PostData", false);
        element10.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.BankPolicyHarvester.ordinal()), "PostSave", false));
        node.appendChild(element10);
        element10.appendChild(this.kka().aac(String.valueOf(SFClanBankOperationType.ChangeBankOperationPolicy.ordinal()), "PostOperation", false));
        node.appendChild(element10);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13940: {
                this.aaa((eyu)sFMessageBase);
                break;
            }
            case 13942: {
                this.aaa((eyq)sFMessageBase);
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
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abpe = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

