// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dsz
extends dtq {
    private dro nmm = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aab((fwl)sFMessageBase);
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
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
    }

    @Override
    protected void jno() {
        this.nmm = (dro)this.zfc;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.nmm.odg, this.nmm.gpb, this.nmm.yzv);
    }

    private void aab(fwl fwl2) {
        switch (fwl2.rjq) {
            case 1: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFAddPerformer", "handleOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }
}

