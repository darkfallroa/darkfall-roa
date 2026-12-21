// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cbp
extends bzm {
    private Set ock = ner.rzl();

    public cbp() {
        super(true);
    }

    @Override
    protected void aaa(fun fun2) {
        if (fun2.nvw == null) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() PlayerInventoryGUID is null.");
            return;
        }
        if (fun2.yzq != 1 && fun2.yzq != 2) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Wrong TransactionType provided: " + fun2.yzq);
            return;
        }
        cbm cbm2 = ((ccb)this.nuz).bba(fun2.aej().getNodeID());
        if (cbm2 == null) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Could not find an InteractingClient with NodeID=" + fun2.aej().getNodeID());
            return;
        }
        if (this.ock.contains(cbm2.dcl)) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Logic on node " + cbm2.dcl + " already has a pending transaction.");
            this.ars(fun2.aej());
            return;
        }
        int n = fun2.yzx;
        int n2 = fun2.ork;
        String string = SFGamelogicInfo.sby().dww(n);
        if (!SFResourceConstants.buf(n)) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() ResourceType '" + string + "' is not a startingweapon. Transaction failed.");
            return;
        }
        if (n2 < 0 || n2 > 4) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Invalid slotnumber: " + n2 + ". Transaction failed.");
            return;
        }
        int n3 = net.dwk(fun2.nvw.getObjectSpaceGUID());
        fun2.nvw = net.acu(fun2.nvw, n3);
        cen cen2 = (cen)SFResourceConstants.vib.get(fun2.yzx);
        if (cen2 == null) {
            return;
        }
        float f = cen2.cbu();
        if (fun2.yzq == 1) {
            switch (n2) {
                case 2: {
                    f = 100.0f;
                    break;
                }
                case 3: {
                    f = 1000.0f;
                    break;
                }
                default: {
                    nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Invalid SlotNumber provided: " + n2);
                    return;
                }
            }
        }
        assert ((double)f > 0.0);
        fun2.aigq = f;
        this.ock.add(cbm2.dcl);
        fun2.blt(cbm2.dcl);
        drk drk2 = ((ccb)this.nuz).fkh();
        drk2.aaa(this.GUID, fun2);
    }

    @Override
    protected void aaa(fuo fuo2) {
        cbm cbm2;
        if (fuo2.hqo() == -1) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() MessageTag is invalid.");
            return;
        }
        Integer n = new Integer(fuo2.hqo());
        if (!this.ock.contains(n)) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() Transaction with messagetag " + fuo2.hqo() + " was not found.");
            return;
        }
        this.ock.remove(n);
        if (fuo2.aigr) {
            // empty if block
        }
        if ((cbm2 = ((ccb)this.nuz).bba(fuo2.hqo())) == null) {
            nhv.aav(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() Could not find an InteractingClient with NodeID=" + fuo2.hqo());
            return;
        }
        fuo2.aal(this.GUID);
        fuo2.bfa(net.acu(this.GUID, cbm2.dcl));
        this.MessageDelegator.abd(fuo2);
    }

    private void ars(SFGUID sFGUID) {
        assert (sFGUID != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, sFGUID);
        fuo2.aigr = false;
        fuo2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
        this.MessageDelegator.abd(fuo2);
    }
}

