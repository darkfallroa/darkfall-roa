// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class ffi
extends epa {
    private ayz gaO = null;

    public ffi() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.SHEATHE_INVENTORY_ITEM;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFSheatheInventoryItemFO", "doFunction() Message is null.");
            this.aAC();
            return;
        }
        this.gaO = ayz2;
        auv auv2 = (auv)this.MessageDelegator.a(7947, this.GUID, ayz2.SourceObjectGUID);
        this.MessageDelegator.w(auv2);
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
        if (kvq2.FO == 5) {
            if (kvq2.fm) {
                // empty if block
            }
            if (this.gaO.Cq()) {
                this.a(this.gaO, kvq2.fm);
            }
        } else {
            dkh.c(5, "SFSheatheInventoryItemFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + kvq2.FO);
        }
        this.aAC();
    }
}

