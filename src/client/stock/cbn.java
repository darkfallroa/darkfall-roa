// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cbn
extends bzk {
    private Set ock = ner.rzl();
    private Map ocl = ner.rzk();

    public cbn() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 12832: {
                this.aaa((era)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ahb(float f) {
        if (f <= 0.0f) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "changeCurrencyItemQuantity() TotalItemPrice is invalid.");
            return;
        }
        this.nuz.fgc().bcq((int)f);
    }

    private void aaa(era era2) {
        if (era2.hqo() == -1) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() MessageTag is invalid.");
            return;
        }
        if (!this.ock.remove(era2.hqo())) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() Transaction with messagetag " + era2.hqo() + " was not found.");
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(era2.hqo());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() Could not find an InteractingClient with NodeID=" + era2.hqo());
            return;
        }
        assert (cbm2.ocj != null);
        if (era2.afvi && (float)era2.afvj <= 0.0f) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleCharacterChangeVisualFeaturesResponse() TotalPrice is invalid.");
            era2.afvi = false;
        }
        if (era2.afvi) {
            fun fun2 = cbm2.ocj;
            this.ahb(era2.afvj);
            this.aaa(net.acu(this.GUID, cbm2.dcl), true, null);
        } else {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_VISUAL_FEATURES_NOT_CHANGED);
        }
        cbm2.ocj = null;
    }

    @Override
    public void aab(cbm cbm2) {
        super.aab(cbm2);
        this.ocl.remove(cbm2.dcl);
    }

    private void aaa(fun fun2) {
        if (fun2.afvg == null) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() LayerTypeOrdinals array is null.");
            return;
        }
        if (fun2.afvh == null) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() ExtraTypes array is null.");
            return;
        }
        if (fun2.afvg.length != fun2.afvh.length) {
            nhv.aav(5, "SFInteractionLogicBarberServer", "handleTransactionRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(fun2.aej().getNodeID());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Could not find an InteractingClient with NodeID=" + fun2.aej().getNodeID());
            return;
        }
        if (this.ock.contains(cbm2.dcl)) {
            nhv.aav(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Logic on node " + cbm2.dcl + " already has a pending transaction.");
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
            return;
        }
        Double d = (Double)this.ocl.get(cbm2.dcl);
        if (d != null && this.MessageDelegator.fcs().TotalTime < d + 10.0) {
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_TOO_FAST);
            return;
        }
        this.ocl.put(cbm2.dcl, this.MessageDelegator.fcs().TotalTime);
        cbm2.ocj = fun2;
        this.ock.add(cbm2.dcl);
        int n = net.dwk(fun2.dqd.getObjectSpaceGUID());
        fun2.dqd = net.acu(fun2.dqd, n);
        eqz eqz2 = (eqz)this.MessageDelegator.aap(12831, this.GUID, fun2.dqd);
        eqz2.nhn = cbm2.dcl;
        eqz2.afvg = fun2.afvg;
        eqz2.afvh = fun2.afvh;
        this.MessageDelegator.abd(eqz2);
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = bl;
        fuo2.aak(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.abd(fuo2);
    }
}

