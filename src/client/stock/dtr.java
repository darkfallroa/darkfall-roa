// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtr
extends dtq {
    private dsc zct = null;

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
        this.aab(this.zct.odg, this.zct.zag);
        if (this.zct.zax != null) {
            this.aab(this.zct.odg, this.zct.zax);
        }
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zct.odg, this.zct.zag);
        if (this.zct.zax != null) {
            this.aab(this.zct.odg, this.zct.zax);
        }
    }

    @Override
    protected void jno() {
        this.zct = (dsc)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        if (this.zct.zbd) {
            this.aaa(this.zct.odg, (dsd)this.zct.zag, this.zct.zax);
        } else {
            this.aaa(this.zct.odg, this.zct.zbe, this.zct.zbf, this.zct.zag.GUID, this.zct.zag.ork);
        }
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
            case 12: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFTransferInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }
}

