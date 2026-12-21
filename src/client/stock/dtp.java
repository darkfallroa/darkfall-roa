// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dtp
extends dtq {
    public static final int zev = 3;
    public static final int zew = 4;
    public static final int zex = 5;
    private drw zcl = null;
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void jnm() {
        assert (this.State != 2);
        if (this.zei != null) {
            this.aaa(this.zcl.zaj, this.zei, (dsd)this.zcl.zat);
        }
        this.aab(this.zcl.zaj, this.zcl.zat);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcl.zaj, this.zcl.zat);
        if (this.zfd) {
            assert (this.zds != null);
            SFGUID sFGUID = null;
            sFGUID = this.zcl.cds(this.zcl.yzs) ? net.bmt(this.zcl.zam) : net.bmt(this.zcl.zaj);
            this.aaa(sFGUID, new cei[]{this.zds});
        }
    }

    @Override
    protected void jno() {
        this.zcl = (drw)this.zfc;
        if (drg.yzd && drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcl.zaj, (dsg)this.zcl.zat, true, false);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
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
            case 10: {
                if (fwl2.agf) break;
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSplitPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwv fwv2) {
        if (fwv2.aikm) {
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
            return;
        }
        this.aaa(this.zei.getResourceType(), this.zcl.zau, this.zcl.zau, this.zei.byd());
    }

    private void aac(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSplitPerformer", "handleResourceCreateResponseMessage() Resource '" + this.zei.getResourceName() + "' could not be created.");
            return;
        }
        assert (gny2.ajmn.getGUID().equals(this.zcl.zau));
        assert (this.zei.getResourceType() == gny2.ajmn.getResourceType());
        this.MessageDelegator.aaa(gny2.ajmn);
        this.State = 4;
        ceo ceo2 = new ceo();
        ceo2.orf = this.zei;
        ceo2.ork = this.zcl.zat.ork;
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zcl.zam, this.zcl.zan, new ceo[]{ceo2});
    }

    private void aab(fxk fxk2) {
        if (fxk2.zei == null) {
            nhv.aav(5, "SFSplitPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.zei = fxk2.zei;
        this.zei.ath(this.zcl.zau);
        if (this.zfd) {
            boolean bl = this.zcl.cds(this.zcl.yzt);
            this.zds = this.zei.akz(bl);
        }
        if (this.zcl.zav) {
            this.aaa(this.zcl.zam, this.zei.getResourceType(), this.zei.byd(), this.zcl.zan, this.zei.fnm(), this.zcl.zaw);
        } else {
            this.aaa(this.zei.getResourceType(), this.zcl.zau, this.zcl.zau, this.zei.byd());
        }
    }
}

