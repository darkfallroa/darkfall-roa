// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dtn
extends dtq {
    public static final int zer = 3;
    private dsa zcj = null;
    private cdi zei = null;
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
        if (this.zei != null) {
            this.aaa(this.zcj.zaj, this.zei, (dsd)this.zcj.zbb);
        }
        this.aab(this.zcj.zaj, this.zcj.zbb);
        this.aab(this.zcj.zam, this.zcj.zao);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcj.zaj, this.zcj.zbb);
        this.aab(this.zcj.zam, this.zcj.zao);
        if (this.zfd) {
            assert (this.zds != null);
            SFGUID sFGUID = null;
            sFGUID = this.zcj.cds(this.zcj.yzs) ? net.bmt(this.zcj.zam) : net.bmt(this.zcj.zaj);
            this.aaa(sFGUID, new cei[]{this.zds});
        }
    }

    @Override
    protected void jno() {
        this.zcj = (dsa)this.zfc;
        if (drg.yzd && drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcj.zaj, this.zcj.zbb, true);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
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
            case 10: {
                if (fwl2.agf) break;
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSplitAndMergePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fxk fxk2) {
        if (fxk2.zei == null) {
            nhv.aav(5, "SFSplitAndMergePerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.zei = fxk2.zei;
        if (this.zfd) {
            boolean bl = this.zcj.cds(this.zcj.yzt);
            this.zds = this.zei.akz(bl);
        }
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcj.zam, this.zei, this.zcj.zao);
    }
}

