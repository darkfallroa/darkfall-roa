// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dts
extends dtq {
    public static final int zfh = 3;
    private dsb zcr = null;
    private ceo zfi = null;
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
            case 7994: {
                this.aab((fwv)sFMessageBase);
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
        if (this.zfi != null) {
            this.aaa(this.zcr.zaj, this.zcr.zak, new ceo[]{this.zfi});
        }
        this.aab(this.zcr.zaj, this.zcr.zbc);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcr.zaj, this.zcr.zbc);
        if (this.zfd) {
            assert (this.zdi != null);
            SFGUID sFGUID = null;
            sFGUID = this.zcr.cds(this.zcr.yzs) ? net.bmt(this.zcr.zam) : net.bmt(this.zcr.zaj);
            this.aaa(sFGUID, this.zdi);
        }
    }

    @Override
    protected void jno() {
        this.zcr = (dsb)this.zfc;
        if (drg.yzd && drg.yze) {
            this.zfe = true;
        }
        boolean bl = this.zcr.yzt == SFResourceConstants.uty;
        boolean bl2 = cec.eyt(this.zcr.yzt);
        this.aaa(this.zcr.zaj, this.zcr.zbc, false, bl, true, false, bl2);
    }

    private void aaa(fwl fwl2) {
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
            case 2: {
                if (fwl2.agf) break;
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFTransferPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwv fwv2) {
        if (fwv2.aikm) {
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
            return;
        }
        this.aaa(this.zcr.zam, this.zcr.zan, new ceo[]{this.zfi});
    }

    private void aab(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFTransferPerformer", "handleRemoveItemResponse() RemovedItemWrapper is null.");
            return;
        }
        if (fwt2.aikk.orf == null) {
            nhv.aav(5, "SFTransferPerformer", "handleRemoveItemResponse() Item in RemovedItemWrapper is null.");
            return;
        }
        ceh ceh2 = fwt2.aikk.orf;
        assert (ceh2.getGUID().equals(this.zcr.zbc.GUID));
        this.State = 3;
        this.zfi = fwt2.aikk;
        this.zfi.ork = this.zcr.zbc.ork;
        cdi cdi2 = (cdi)this.zfi.orf;
        if (this.zfd) {
            boolean bl = this.zcr.cds(this.zcr.yzt);
            this.zdi = this.aaa(this.zfi, bl);
        }
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        if (this.zcr.zbd) {
            this.aaa(this.zcr.zam, cdi2.getResourceType(), cdi2.byd(), this.zcr.zan, cdi2.fnm(), cdi2.acx(12592) != null);
        } else {
            this.aaa(this.zcr.zam, this.zcr.zan, new ceo[]{this.zfi});
        }
    }
}

