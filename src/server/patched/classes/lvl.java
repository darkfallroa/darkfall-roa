// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lvl
extends jpg {
    private Set duH = kvs.cgA();

    public lvl() {
        super(true);
    }

    protected void a(ggz ggz2) {
        if (DfSlayerLogic.buy(this, ggz2)) {
            return;
        }
        if (ggz2.gce == null) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)"handleTransactionRequest() PlayerInventoryGUID is null.");
            return;
        }
        if (ggz2.Mb == null) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)"handleTransactionRequest() ItemGUID is null.");
            return;
        }
        if (ggz2.hnD <= 0) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)"handleTransactionRequest() ItemQuantity is invalid.");
            return;
        }
        cis cis2 = ((inn)this.fZT).Dy(ggz2.cC().getNodeID());
        if (cis2 == null) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)("handleTransactionRequest() Could not find an InteractingClient with NodeID=" + ggz2.cC().getNodeID()));
            return;
        }
        if (this.duH.contains(cis2.ano)) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)("handleTransactionRequest() Logic on node " + cis2.ano + " already has a pending transaction."));
            this.mz(ggz2.cC());
            return;
        }
        int n = bvd.jE((int)ggz2.gce.getObjectSpaceGUID());
        ggz2.gce = bvd.i((SFGUID)ggz2.gce, (int)n);
        ggz2.Mb = bvd.i((SFGUID)ggz2.Mb, (int)this.GUID.getNodeID());
        jzy jzy2 = this.fZT.ceg().jx(ggz2.Mb);
        if (jzy2 == null) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)("handleTransactionRequest() ItemRep " + ggz2.Mb + " was not found."));
            return;
        }
        ggz2.ahJ = jzy2.br();
        assert ((double)jzy2.mV() > 0.0);
        ggz2.hnE = jzy2.mV();
        this.duH.add(cis2.ano);
        ggz2.j(cis2.ano);
        ggz2.hnB = 3;
        iop iop2 = ((inn)this.fZT).aLP();
        iop2.a(this.GUID, ggz2);
    }

    protected void a(ard ard2) {
        cis cis2;
        if (ard2.ac() == -1) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)"handleTransactionResponse() MessageTag is invalid.");
            return;
        }
        Integer n = new Integer(ard2.ac());
        if (!this.duH.contains(n)) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)("handleTransactionResponse() Transaction with messagetag " + ard2.ac() + " was not found."));
            return;
        }
        this.duH.remove(n);
        if (ard2.aXH) {
            // empty if block
        }
        if ((cis2 = ((inn)this.fZT).Dy(ard2.ac())) == null) {
            dkh.c((int)5, (String)"SFInteractionLogicSellToPlayerServer", (String)("handleTransactionResponse() Could not find an InteractingClient with NodeID=" + ard2.ac()));
            return;
        }
        ard2.l(this.GUID);
        ard2.hD(bvd.i((SFGUID)this.GUID, (int)cis2.ano));
        this.MessageDelegator.w((SFMessageBase)ard2);
    }

    private void mz(SFGUID sFGUID) {
        assert (sFGUID != null);
        ard ard2 = (ard)this.MessageDelegator.a(11782, this.GUID, sFGUID);
        ard2.aXH = false;
        ard2.b(SFChatConstants.ChatNotificationType.NOTIFICATION_VENDOR_FOUND_PENDING_TRANSACTION);
        this.MessageDelegator.w((SFMessageBase)ard2);
    }
}

