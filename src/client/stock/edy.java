// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class edy
extends ecb {
    private SFGuardTowerKOSPolicy abvi = null;

    public edy(ecf ecf2) {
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

    private void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeGuardPolicy()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFClanKOSOperationType sFClanKOSOperationType = SFClanKOSOperationType.GetGuardOperationPolicy;
        int n = this.kly().kkn();
        if (SFClanKOSOperationType.isValidOrdinal(n)) {
            sFClanKOSOperationType = SFClanKOSOperationType.getValueByOrdinal(n);
        }
        switch (sFClanKOSOperationType) {
            case GetGuardOperationPolicy: {
                fae fae2 = (fae)this.MessageDelegator.aap(13873, this.getGUID(), this.klx().abny);
                this.MessageDelegator.abd(fae2);
                break;
            }
            case ChangeGuardOperationPolicy: {
                fac fac2 = (fac)this.MessageDelegator.aap(13871, this.getGUID(), this.klx().abny);
                fac2.abor = this.kly().kma();
                fac2.aglw = this.klx().abob.kle();
                this.MessageDelegator.abd(fac2);
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
        }
    }

    private void aaa(fad fad2) {
        SFClanKOSOperationResultType sFClanKOSOperationResultType = SFClanKOSOperationResultType.getValueByOrdinal(fad2.agnx);
        switch (sFClanKOSOperationResultType) {
            case OPERATION_SUCCESSFULL: 
            case GUARD_KOS_POLICY_CHANGED: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL, new String[0]));
                this.kjz();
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
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_GUARD_POLICY_STATE_ALREADY_SET, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.kjz();
            }
        }
    }

    private void aaa(faf faf2) {
        this.abvi = SFGuardTowerKOSPolicy.getValueByOrdinal(faf2.agfu);
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.GuardPolicyHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GuardPolicyHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        Element element = this.kka().aal("CurrentGuardPolicy", false);
        Element element2 = this.kka().aac(this.abvi.toString(), "GuardPolicyName", false);
        Element element3 = this.kka().aac(String.valueOf(this.abvi.ordinal()), "GuardPolicyIndex", false);
        Element element4 = this.kka().aac("Default", "GuardPolicyLabel", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        Element element5 = this.kka().aal("GuardPolicies", false);
        SFGuardTowerKOSPolicy[] sFGuardTowerKOSPolicyArray = SFGuardTowerKOSPolicy.values();
        for (SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy : sFGuardTowerKOSPolicyArray) {
            Element element6 = this.kka().aal("GuardPolicy", false);
            Element element7 = this.kka().aac(sFGuardTowerKOSPolicy.toString(), "GuardPolicyName", false);
            Element element8 = this.kka().aac(String.valueOf(sFGuardTowerKOSPolicy.ordinal()), "GuardPolicyIndex", false);
            Element element9 = this.kka().aac("New", "GuardPolicyLabel", false);
            element6.appendChild(element7);
            element6.appendChild(element8);
            element6.appendChild(element9);
            element5.appendChild(element6);
        }
        node.appendChild(element);
        node.appendChild(element5);
        Element element10 = this.kka().aal("PostData", false);
        element10.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.GuardPolicyHarvester.ordinal()), "PostSave", false));
        node.appendChild(element10);
        element10.appendChild(this.kka().aac(String.valueOf(SFClanKOSOperationType.ChangeGuardOperationPolicy.ordinal()), "PostOperation", false));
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
            case 13874: {
                this.aaa((faf)sFMessageBase);
                break;
            }
            case 13872: {
                this.aaa((fad)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abvi = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

