// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dth
extends dtq {
    private dru zby = null;
    private cei[] zdi = null;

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
        assert (this.State != 2);
        this.aab(this.zby.odg, this.zby.zap);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zby.odg, this.zby.zap);
        if (this.zfd) {
            assert (this.zby.dgh != null);
            assert (this.zdi != null);
            this.aaa(this.zby.dgh, this.zdi);
        }
    }

    @Override
    protected void jno() {
        this.zby = (dru)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zby.odg, this.zby.zap, true, false, this.zfd, this.zby.yzp);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zdi != null);
        switch (fwl2.rjq) {
            case 2: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFRemovePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFRemovePerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (fwt2.aikk.orf == null) {
            nhv.aav(5, "SFRemovePerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        assert (fwt2.aikk.orf.getGUID().equals(this.zby.zap.GUID));
        assert (this.zfd);
        this.zdi = this.aaa(fwt2.aikk, false);
    }
}

