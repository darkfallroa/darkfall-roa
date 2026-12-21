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

public class iiq
extends mh {
    private SFGuardTowerKOSPolicy iTc = null;

    public iiq(dzx dzx2) {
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

    private void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeGuardPolicy()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        SFClanKOSOperationType sFClanKOSOperationType = SFClanKOSOperationType.GetGuardOperationPolicy;
        int n2 = this.bMO().VA();
        if (SFClanKOSOperationType.isValidOrdinal(n2)) {
            sFClanKOSOperationType = SFClanKOSOperationType.getValueByOrdinal(n2);
        }
        switch (sFClanKOSOperationType) {
            case GetGuardOperationPolicy: {
                ewf ewf2 = (ewf)this.MessageDelegator.a(13873, this.getGUID(), this.bMN().eKK);
                this.MessageDelegator.w(ewf2);
                break;
            }
            case ChangeGuardOperationPolicy: {
                jvd jvd2 = (jvd)this.MessageDelegator.a(13871, this.getGUID(), this.bMN().eKK);
                jvd2.jhl = this.bMO().aEk();
                jvd2.kc = this.bMN().eNN.EC();
                this.MessageDelegator.w(jvd2);
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(ept ept2) {
        SFClanKOSOperationResultType sFClanKOSOperationResultType = SFClanKOSOperationResultType.getValueByOrdinal(ept2.fvo);
        switch (sFClanKOSOperationResultType) {
            case OPERATION_SUCCESSFULL: 
            case GUARD_KOS_POLICY_CHANGED: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL, new String[0]));
                this.Dt();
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
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_GUARD_POLICY_STATE_ALREADY_SET, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(elk elk2) {
        this.iTc = SFGuardTowerKOSPolicy.getValueByOrdinal(elk2.fqU);
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.GuardPolicyHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GuardPolicyHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("CurrentGuardPolicy", false);
        Element element2 = this.Dv().b(this.iTc.toString(), "GuardPolicyName", false);
        Element element3 = this.Dv().b(String.valueOf(this.iTc.ordinal()), "GuardPolicyIndex", false);
        Element element4 = this.Dv().b("Default", "GuardPolicyLabel", false);
        element.appendChild(element2);
        element.appendChild(element3);
        element.appendChild(element4);
        Element element5 = this.Dv().b("GuardPolicies", false);
        SFGuardTowerKOSPolicy[] sFGuardTowerKOSPolicyArray = SFGuardTowerKOSPolicy.values();
        for (SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy : sFGuardTowerKOSPolicyArray) {
            Element element6 = this.Dv().b("GuardPolicy", false);
            Element element7 = this.Dv().b(sFGuardTowerKOSPolicy.toString(), "GuardPolicyName", false);
            Element element8 = this.Dv().b(String.valueOf(sFGuardTowerKOSPolicy.ordinal()), "GuardPolicyIndex", false);
            Element element9 = this.Dv().b("New", "GuardPolicyLabel", false);
            element6.appendChild(element7);
            element6.appendChild(element8);
            element6.appendChild(element9);
            element5.appendChild(element6);
        }
        node.appendChild(element);
        node.appendChild(element5);
        Element element10 = this.Dv().b("PostData", false);
        element10.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.GuardPolicyHarvester.ordinal()), "PostSave", false));
        node.appendChild(element10);
        element10.appendChild(this.Dv().b(String.valueOf(SFClanKOSOperationType.ChangeGuardOperationPolicy.ordinal()), "PostOperation", false));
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
            case 13874: {
                this.a((elk)sFMessageBase);
                break;
            }
            case 13872: {
                this.a((ept)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.iTc = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

