// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cad
extends lgl {
    private Set duH = kvs.cgA();
    private Map duI = kvs.cgz();

    public cad() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 12831: {
                this.a((bdn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void dr(float f2) {
        if (f2 <= 0.0f) {
            dkh.c(5, "SFInteractionLogicBarberServer", "changeCurrencyItemQuantity() TotalItemPrice is invalid.");
            return;
        }
        this.fZT.ceg().Bz((int)f2);
    }

    private void a(bdn bdn2) {
        if (bdn2.ac() == -1) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() MessageTag is invalid.");
            return;
        }
        if (!this.duH.remove(bdn2.ac())) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() Transaction with messagetag " + bdn2.ac() + " was not found.");
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(bdn2.ac());
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() Could not find an InteractingClient with NodeID=" + bdn2.ac());
            return;
        }
        assert (cis2.dGl != null);
        if (bdn2.clD && (float)bdn2.clE <= 0.0f) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() TotalPrice is invalid.");
            bdn2.clD = false;
        }
        if (bdn2.clD) {
            ggz ggz2 = cis2.dGl;
            this.dr(bdn2.clE);
            this.a(bvd.i(this.GUID, cis2.ano), true, null);
        } else {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_VISUAL_FEATURES_NOT_CHANGED);
        }
        cis2.dGl = null;
    }

    @Override
    public void a(cis cis2) {
        super.a(cis2);
        this.duI.remove(cis2.ano);
    }

    private void a(ggz ggz2) {
        if (ggz2.hnH == null) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() LayerTypeOrdinals array is null.");
            return;
        }
        if (ggz2.hnI == null) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() ExtraTypes array is null.");
            return;
        }
        if (ggz2.hnH.length != ggz2.hnI.length) {
            dkh.c(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(ggz2.cC().getNodeID());
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Could not find an InteractingClient with NodeID=" + ggz2.cC().getNodeID());
            return;
        }
        if (this.duH.contains(cis2.ano)) {
            dkh.c(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Logic on node " + cis2.ano + " already has a pending transaction.");
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
            return;
        }
        Double d2 = (Double)this.duI.get(cis2.ano);
        if (d2 != null && this.MessageDelegator.yx().TotalTime < d2 + 10.0) {
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_TOO_FAST);
            return;
        }
        this.duI.put(cis2.ano, this.MessageDelegator.yx().TotalTime);
        cis2.dGl = ggz2;
        this.duH.add(cis2.ano);
        int n2 = bvd.jE(ggz2.Uk.getObjectSpaceGUID());
        ggz2.Uk = bvd.i(ggz2.Uk, n2);
        ghj ghj2 = (ghj)this.MessageDelegator.a(12830, this.GUID, ggz2.Uk);
        ghj2.bu = cis2.ano;
        ghj2.hnH = ggz2.hnH;
        ghj2.hnI = ggz2.hnI;
        this.MessageDelegator.w(ghj2);
    }

    private void a(SFGUID sFGUID, boolean bl2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = bl2;
        ard2.b(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.w(ard2);
    }
}

