// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtd
extends dtq {
    private drr zbs = null;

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

    @Override
    protected void jnm() {
        assert (this.State != 2);
        this.aab(this.zbs.odg, this.zbs.zag);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zbs.odg, this.zbs.zag);
    }

    @Override
    protected void jno() {
        this.zbs = (drr)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zbs.odg, this.zbs.zag);
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 13: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFChangeSlotPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }
}

