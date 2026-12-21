// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtf
extends dtq {
    private drt zbw = null;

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
        this.aab(this.zbw.zaj, this.zbw.zal);
        this.aab(this.zbw.zam, this.zbw.zao);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zbw.zaj, this.zbw.zal);
        this.aab(this.zbw.zam, this.zbw.zao);
    }

    @Override
    protected void jno() {
        this.zbw = (drt)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zbw.zaj, this.zbw.zal, this.zbw.zao);
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 9: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFMergeInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }
}

