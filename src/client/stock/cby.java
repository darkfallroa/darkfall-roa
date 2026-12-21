// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cby
extends bzp {
    private Set ock = ner.rzl();

    public cby() {
        super(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 12830: {
                this.aaa((eqy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ahb(float f) {
        if (f <= 0.0f) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "changeCurrencyItemQuantity() TotalItemPrice is invalid.");
            return;
        }
        this.nuz.fgc().bcq((int)f);
    }

    private void aaa(eqy eqy2) {
        if (eqy2.hqo() == -1) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() MessageTag is invalid.");
            return;
        }
        if (!this.ock.remove(eqy2.hqo())) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() Transaction with messagetag " + eqy2.hqo() + " was not found.");
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(eqy2.hqo());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "handleCharacterBuySkillExtensionResponse() Could not find an InteractingClient with NodeID=" + eqy2.hqo());
            return;
        }
        assert (cbm2.ocj != null);
        if (eqy2.afve) {
            fun fun2 = cbm2.ocj;
            if (fun2.yzq == 4) {
                this.ahb(eqy2.afvf);
            }
            this.aaa(net.acu(this.GUID, cbm2.dcl), true, null);
        } else if (eqy2.drr) {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_SKILL_EXTENSION_NOT_PERMITTED);
        } else {
            this.aaa(net.acu(this.GUID, cbm2.dcl), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_BOUGHT);
        }
        cbm2.ocj = null;
    }

    private void aaa(fun fun2) {
        if (fun2.SkillType <= 0) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "handleTransactionRequest() SkillType is invalid.");
            return;
        }
        if (fun2.afvc < 0) {
            nhv.aav(5, "SFInteractionLogicSkillExtensionServer", "handleTransactionRequest() ExtensionTypeOrdinal is invalid.");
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
        SFSkillExtension sFSkillExtension = dho.byo(fun2.SkillType);
        if (sFSkillExtension == null) {
            nhv.aav(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() Skill '" + SFGamelogicInfo.sbz().dww(fun2.SkillType) + "' has no skillextension.");
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_FOUND);
            return;
        }
        if (!sFSkillExtension.cbj(fun2.afvc)) {
            nhv.aav(5, "SFInteractionLogicBuyFromPlayerServer", "handleTransactionRequest() ExtensionTypeOrdinal is invalid for skill '" + SFGamelogicInfo.sbz().dww(fun2.SkillType) + "'");
            this.aaa(fun2.aej(), false, SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_EXTENSION_NOT_FOUND);
            return;
        }
        cbm2.ocj = fun2;
        this.ock.add(cbm2.dcl);
        int n = net.dwk(fun2.dqd.getObjectSpaceGUID());
        fun2.dqd = net.acu(fun2.dqd, n);
        eqx eqx2 = (eqx)this.MessageDelegator.aap(12829, this.GUID, fun2.dqd);
        eqx2.nhn = cbm2.dcl;
        eqx2.SkillType = fun2.SkillType;
        eqx2.afvc = fun2.afvc;
        eqx2.asm = 0;
        if (fun2.yzq == 5) {
            eqx2.afvd = true;
        } else {
            int n2 = sFSkillExtension.xqw.length;
            for (int i = 0; i < n2; ++i) {
                if (fun2.afvc != sFSkillExtension.xqw[i].ordinal()) continue;
                eqx2.asm = sFSkillExtension.xqx[i];
            }
        }
        this.MessageDelegator.abd(eqx2);
    }

    private void aaa(SFGUID sFGUID, boolean bl, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = bl;
        fuo2.aak(sFChatConstants$ChatNotificationType);
        this.MessageDelegator.abd(fuo2);
    }
}

