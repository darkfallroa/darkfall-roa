// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dtj
extends dtq {
    public static final int zef = 3;
    public static final int zeg = 4;
    public static final int zeh = 5;
    private dry zcf = null;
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
            case 7994: {
                this.aab((fwv)sFMessageBase);
                break;
            }
            case 6146: {
                this.aac((gny)sFMessageBase);
                break;
            }
            case 7961: {
                this.aab((fvx)sFMessageBase);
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
            this.aaa(this.zcf.zaj, this.zei, (dsd)this.zcf.zat);
        }
        this.aab(this.zcf.zaj, this.zcf.zat);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcf.zaj, this.zcf.zat);
        if (this.zfd) {
            assert (this.zds != null);
            SFGUID sFGUID = net.bmt(this.zcf.zaj);
            this.aaa(sFGUID, new cei[]{this.zds});
        }
    }

    @Override
    protected void jno() {
        this.zcf = (dry)this.zfc;
        if (drg.yzd && drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcf.zaj, (dsg)this.zcf.zat, true, false);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
        switch (fwl2.rjq) {
            case 10: {
                this.aac(fwl2);
                break;
            }
            case 1: {
                this.aad(fwl2);
                break;
            }
            default: {
                nhv.acz("SFSplitPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aac(fwl fwl2) {
        if (fwl2.agf) {
            nhv.acw("SFSplitPerformer", "handleInventoryOperationReceiptMessage() Item was successfully split.");
        } else {
            this.zfb.aab(this, this.zfc);
        }
    }

    private void aad(fwl fwl2) {
        if (fwl2.agf) {
            nhv.acw("SFSplitPerformer", "handleInventoryOperationReceiptMessage() Item was successfully added.");
            this.State = 5;
            SFMessageBase sFMessageBase = this.jnr();
            this.MessageDelegator.abd(sFMessageBase);
        } else {
            this.zfb.aab(this, this.zfc);
        }
    }

    private SFMessageBase jnr() {
        fvw fvw2 = (fvw)this.MessageDelegator.aap(7960, this.GUID, this.zcf.zba);
        fvw2.zbe = this.zcf.zan;
        fvw2.ahxo = this.zcf.zau;
        fvw2.zbf = null;
        fvw2.aigv = null;
        fvw2.ork = -1;
        fvw2.nhn = -2;
        fvw2.aihz = true;
        fvw2.aiia = true;
        return fvw2;
    }

    private void aab(fwv fwv2) {
        if (fwv2.aikm) {
            nhv.acv("SFSplitPerformer", "handleInventoryResourceAddResponse() Resource was successfully added.");
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
            return;
        }
        this.aaa(this.zei.getResourceType(), this.zcf.zau, this.zcf.zau, this.zei.byd());
    }

    private void aac(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.acz("SFSplitPerformer", "handleResourceCreateResponseMessage() Resource '" + this.zei.getResourceName() + "' could not be created.");
            return;
        }
        assert (gny2.ajmn.getGUID().equals(this.zcf.zau));
        assert (this.zei.getResourceType() == gny2.ajmn.getResourceType());
        this.MessageDelegator.aaa(gny2.ajmn);
        nhv.acw("SFSplitPerformer", "handleResourceCreateResponseMessage() Added split with GUID=" + String.valueOf(gny2.ajmn.getGUID()));
        this.State = 4;
        ceo ceo2 = new ceo();
        ceo2.orf = this.zei;
        ceo2.ork = this.zcf.zat.ork;
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcf.zam, this.zcf.zan, new ceo[]{ceo2});
    }

    private void aab(fxk fxk2) {
        if (fxk2.zei == null) {
            nhv.aav(5, "SFSplitPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.zei = fxk2.zei;
        this.zei.ath(this.zcf.zau);
        if (this.zfd) {
            boolean bl = this.zcf.cds(this.zcf.yzt);
            this.zds = this.zei.akz(bl);
        }
        this.aaa(this.zei.getResourceType(), this.zcf.zau, this.zcf.zau, this.zei.byd());
    }

    private void aab(fvx fvx2) {
        if (fvx2.aigw) {
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
        } else {
            this.zfb.aab(this, this.zfc);
        }
    }
}

