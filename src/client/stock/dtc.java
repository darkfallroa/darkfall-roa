// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtc
extends dtq {
    private drm zbr;
    private cei[] zdi;
    int zdj = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 7941: {
                this.aab((fwt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void jnm() {
        this.aaa(this.zbr.odg, this.zbr.yzo);
    }

    @Override
    protected void jnn() {
        this.aaa(this.zbr.odg, this.zbr.yzo);
        if (this.zfd) {
            this.aaa(this.zbr.dgh, this.zdi);
        }
    }

    @Override
    protected void jno() {
        this.zbr = (drm)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zbr.odg, this.zbr.yzo, true, false, this.zfd, this.zbr.yzp);
    }

    private void aaa(fwl fwl2) {
        assert (!this.zfd || this.zdi != null);
        switch (fwl2.rjq) {
            case 2: {
                if (fwl2.agf) {
                    ++this.zdj;
                    if (this.zdj < this.zbr.yzo.fux.length) break;
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFBatchRemovePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFBatchRemovePerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (fwt2.aikk.orf == null) {
            nhv.aav(5, "SFBatchRemovePerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        this.zdi = this.aaa(fwt2.aikk, false);
    }
}

