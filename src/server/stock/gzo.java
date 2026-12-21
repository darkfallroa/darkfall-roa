// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gzo
extends ye {
    private Set duH = kvs.cgA();

    public gzo() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 12829: {
                this.a((ezo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void dr(float f2) {
        if (f2 <= 0.0f) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "changeCurrencyItemQuantity() TotalItemPrice is invalid.");
            return;
        }
        this.fZT.ceg().Bz((int)f2);
    }

    private void a(ezo ezo2) {
        if (ezo2.ac() == -1) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() MessageTag is invalid.");
            return;
        }
        if (!this.duH.remove(ezo2.ac())) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() Transaction with messagetag " + ezo2.ac() + " was not found.");
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(ezo2.ac());
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() Could not find an InteractingClient with NodeID=" + ezo2.ac());
            return;
        }
        assert (cis2.dGl != null);
        if (ezo2.fSQ) {
            ggz ggz2 = cis2.dGl;
            if (ggz2.hnB == 4) {
                this.dr(ezo2.fSR);
            }
            this.a(bvd.i(this.GUID, cis2.ano), true, null);
        } else if (ezo2.cJz) {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_SKILL_EXTENSION_NOT_PERMITTED);
        } else {
            this.a(bvd.i(this.GUID, cis2.ano), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_BOUGHT);
        }
        cis2.dGl = null;
    }

    private void a(ggz ggz2) {
        if (ggz2.SkillType <= 0) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "handleTransactionRequest() SkillType is invalid.");
            return;
        }
        if (ggz2.hnG < 0) {
            dkh.c(5, "SFInteractionLogicSkillExtensionServer", "handleTransactionRequest() ExtensionTypeOrdinal is invalid.");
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
        efc efc2 = lji.Lc(ggz2.SkillType);
        if (efc2 == null) {
            dkh.c(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Skill '" + hsj.bvK().getName(ggz2.SkillType) + "' has no skillextension.");
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_FOUND);
            return;
        }
        if (!efc2.qc(ggz2.hnG)) {
            dkh.c(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() ExtensionTypeOrdinal is invalid for skill '" + hsj.bvK().getName(ggz2.SkillType) + "'");
            this.a(ggz2.cC(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_FOUND);
            return;
        }
        cis2.dGl = ggz2;
        this.duH.add(cis2.ano);
        int n2 = bvd.jE(ggz2.Uk.getObjectSpaceGUID());
        ggz2.Uk = bvd.i(ggz2.Uk, n2);
        jde jde2 = (jde)this.MessageDelegator.a(12828, this.GUID, ggz2.Uk);
        jde2.bu = cis2.ano;
        jde2.SkillType = ggz2.SkillType;
        jde2.hnG = ggz2.hnG;
        jde2.fVV = 0;
        if (ggz2.hnB == 5) {
            jde2.jwu = true;
        } else {
            int n3 = efc2.fil.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (ggz2.hnG != efc2.fil[i2].ordinal()) continue;
                jde2.fVV = efc2.fim[i2];
            }
        }
        this.MessageDelegator.w(jde2);
    }

    private void a(SFGUID sFGUID, boolean bl2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = bl2;
        ard2.b(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.w(ard2);
    }
}

