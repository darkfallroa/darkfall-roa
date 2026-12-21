// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtl
extends dtq {
    public static final int zel = 3;
    public static final int zem = 4;
    public static final int zen = 5;
    private drz zch = null;
    private cdi zeo = null;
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
        if (this.zeo != null) {
            this.aaa(this.zch.zaj, this.zeo, (dsd)this.zch.zat);
        }
        this.aab(this.zch.zaj, this.zch.zat);
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zch.zaj, this.zch.zat);
    }

    @Override
    protected void jno() {
        this.zch = (drz)this.zfc;
        this.aaa(this.zch.zaj, (dsg)this.zch.zat, true);
    }

    private void aaa(fwl fwl2) {
        if (this.zfd) assert (this.zds != null);
        switch (fwl2.rjq) {
            case 12: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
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

    private void aab(fxk fxk2) {
        if (fxk2.zei == null) {
            nhv.aav(5, "SFSplitAndEquipPerformer", "handleSplitItemResponse() Split is null.");
            return;
        }
        this.State = 3;
        this.zeo = fxk2.zei;
        this.zeo.ath(this.zch.zau);
        this.aaa(this.zeo.getResourceType(), this.zch.zau, this.zch.zau, this.zeo.byd());
    }

    private void aab(fwv fwv2) {
        if (fwv2.aikm) {
            this.State = 2;
            this.zfb.aaa(this, this.zfc);
            return;
        }
        this.aaa(this.zeo.getResourceType(), this.zch.zau, this.zch.zau, this.zeo.byd());
    }

    private void aac(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSplitAndEquipPerformer", "handleResourceCreateResponseMessage() Resource '" + this.zeo.getResourceName() + "' could not be created.");
            return;
        }
        assert (gny2.ajmn.getGUID().equals(this.zch.zau));
        assert (this.zeo.getResourceType() == gny2.ajmn.getResourceType());
        this.MessageDelegator.aaa(gny2.ajmn);
        this.State = 4;
        ceo ceo2 = new ceo();
        ceo2.orf = this.zeo;
        ceo2.ork = -1;
        this.zch.zau = gny2.ajmn.getGUID();
        if (drg.yzd && !drg.yze) {
            this.zfe = true;
        }
        this.aaa(this.zch.zaj, this.zch.zak, new ceo[]{ceo2});
    }
}

