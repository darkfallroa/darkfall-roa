// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class lrh
extends epa {
    private ayz gaO = null;

    public lrh() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.UNSHEATHE_INVENTORY_ITEM;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFUnsheatheInventoryItemFO", "doFunction() Message is null.");
            this.aAC();
            return;
        }
        this.gaO = ayz2;
        chb chb2 = (chb)this.MessageDelegator.a(7948, this.GUID, ayz2.SourceObjectGUID);
        this.MessageDelegator.w(chb2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7946: {
                this.a((kvq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kvq kvq2) {
        if (kvq2.FO == 6) {
            if (kvq2.fm) {
                // empty if block
            }
            if (this.gaO.Cq()) {
                this.a(this.gaO, kvq2.fm);
            }
        } else {
            dkh.c(5, "SFUnsheatheInventoryItemFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
        }
        this.aAC();
    }
}

