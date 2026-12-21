// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class bxm
extends bvy {
    private foo nll = null;

    public bxm() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.UNSHEATHE_INVENTORY_ITEM;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFUnsheatheInventoryItemFO", "doFunction() Message is null.");
            this.fdb();
            return;
        }
        this.nll = foo2;
        fxq fxq2 = (fxq)this.MessageDelegator.aap(7948, this.GUID, foo2.SourceObjectGUID);
        this.MessageDelegator.abd(fxq2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fwl fwl2) {
        if (fwl2.rjq == 6) {
            if (fwl2.agf) {
                // empty if block
            }
            if (this.nll.lbw()) {
                this.aaa(this.nll, fwl2.agf);
            }
        } else {
            nhv.aav(5, "SFUnsheatheInventoryItemFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
        }
        this.fdb();
    }
}

