// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtm
extends dtq {
    private dsa zcj = null;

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
        this.aab(this.zcj.zaj, this.zcj.zbb);
        this.aab(this.zcj.zam, this.zcj.zao);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcj.zaj, this.zcj.zbb);
        this.aab(this.zcj.zam, this.zcj.zao);
    }

    @Override
    protected void jno() {
        this.zcj = (dsa)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zcj.zaj, this.zcj.zbb, this.zcj.zao);
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 11: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSplitAndMergeInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }
}

