// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dtg
extends dtq {
    public static final int zdr = 3;
    private drt zbw = null;
    private cei zds = null;
    private cdi zdt = null;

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
        if (this.zdt != null) {
            this.aaa(this.zbw.zaj, this.zbw.zak, this.zdt);
        }
        this.aab(this.zbw.zaj, this.zbw.zal);
        this.aab(this.zbw.zam, this.zbw.zao);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zbw.zaj, this.zbw.zal);
        this.aab(this.zbw.zam, this.zbw.zao);
        if (this.zfd) {
            assert (this.zds != null);
            SFGUID sFGUID = null;
            sFGUID = this.zbw.cds(this.zbw.yzs) ? net.bmt(this.zbw.zam) : net.bmt(this.zbw.zaj);
            this.aaa(sFGUID, new cei[]{this.zds});
        }
    }

    @Override
    protected void jno() {
        this.zbw = (drt)this.zfc;
        if (drg.yzd && drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zbw.zaj, this.zbw.zal, true, true);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
        switch (fwl2.rjq) {
            case 2: {
                if (fwl2.agf) break;
                this.zfb.aab(this, this.zfc);
                break;
            }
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
                nhv.aav(5, "SFMergePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFMergePerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (fwt2.aikk.orf == null) {
            nhv.aav(5, "SFMergePerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        assert (fwt2.aikk.orf.getGUID().equals(this.zbw.zal.GUID));
        this.State = 3;
        this.zdt = (cdi)fwt2.aikk.orf;
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zbw.zam, this.zdt, this.zbw.zao);
        if (this.zfd) {
            boolean bl = this.zbw.cds(this.zbw.yzt);
            this.zds = this.zdt.akz(bl);
        }
    }
}

