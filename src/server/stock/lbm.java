// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public class lbm
extends gye {
    private Set duH = kvs.cgA();

    public lbm() {
        super(true);
    }

    @Override
    protected void a(ggz ggz2) {
        if (ggz2.gce == null) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() PlayerInventoryGUID is null.");
            return;
        }
        if (ggz2.hnB != 1 && ggz2.hnB != 2) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Wrong TransactionType provided: " + ggz2.hnB);
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(ggz2.cC().getNodeID());
        if (cis2 == null) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Could not find an InteractingClient with NodeID=" + ggz2.cC().getNodeID());
            return;
        }
        if (this.duH.contains(cis2.ano)) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Logic on node " + cis2.ano + " already has a pending transaction.");
            this.mz(ggz2.cC());
            return;
        }
        int n2 = ggz2.cxE;
        int n3 = ggz2.GU;
        String string = hsj.bvJ().getName(n2);
        if (!lft.Kg(n2)) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() ResourceType '" + string + "' is not a startingweapon. Transaction failed.");
            return;
        }
        if (n3 < 0 || n3 > 3) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Invalid slotnumber: " + n3 + ". Transaction failed.");
            return;
        }
        int n4 = bvd.jE(ggz2.gce.getObjectSpaceGUID());
        ggz2.gce = bvd.i(ggz2.gce, n4);
        jzy jzy2 = (jzy)lft.lhu.get(ggz2.cxE);
        if (jzy2 == null) {
            return;
        }
        float f2 = jzy2.mV();
        if (ggz2.hnB == 1) {
            switch (n3) {
                case 2: {
                    f2 = 100.0f;
                    break;
                }
                case 3: {
                    f2 = 1000.0f;
                    break;
                }
                default: {
                    dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionRequest() Invalid SlotNumber provided: " + n3);
                    return;
                }
            }
        }
        assert ((double)f2 > 0.0);
        ggz2.hnE = f2;
        this.duH.add(cis2.ano);
        ggz2.j(cis2.ano);
        iop iop2 = ((inn)this.fZT).aLP();
        iop2.a(this.GUID, ggz2);
    }

    @Override
    protected void a(ard ard2) {
        cis cis2;
        if (ard2.ac() == -1) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() MessageTag is invalid.");
            return;
        }
        Integer n2 = new Integer(ard2.ac());
        if (!this.duH.contains(n2)) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() Transaction with messagetag " + ard2.ac() + " was not found.");
            return;
        }
        this.duH.remove(n2);
        if (ard2.aXH) {
            // empty if block
        }
        if ((cis2 = ((inn)this.fZT).Dy(ard2.ac())) == null) {
            dkh.c(5, "SFInteractionLogicChangeStartingWeaponsServer", "handleTransactionResponse() Could not find an InteractingClient with NodeID=" + ard2.ac());
            return;
        }
        ard2.l(this.GUID);
        ard2.hD(bvd.i(this.GUID, cis2.ano));
        this.MessageDelegator.w(ard2);
    }

    private void mz(SFGUID sFGUID) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = false;
        ard2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
        this.MessageDelegator.w(ard2);
    }
}

