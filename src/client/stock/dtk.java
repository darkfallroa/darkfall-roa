// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtk
extends dtq {
    private drx zcc = null;
    private cei zds = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 7968: {
                this.aab((fxk)sFMessageBase);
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
        this.aab(this.zcc.odg, this.zcc.zay);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcc.odg, this.zcc.zay);
        if (this.zfd) {
            assert (this.zcc.dgh != null);
            assert (this.zds != null);
            this.aaa(this.zcc.dgh, new cei[]{this.zds});
        }
    }

    @Override
    protected void jno() {
        this.zcc = (drx)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zcc.odg, this.zcc.zay, this.zfd, true);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
        switch (fwl2.rjq) {
            case 10: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSplitAndDropPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fxk fxk2) {
        if (fxk2.zei == null) {
            nhv.aav(5, "SFSplitAndDropPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        assert (this.zfd);
        this.zds = fxk2.zei.akz(false);
    }
}

