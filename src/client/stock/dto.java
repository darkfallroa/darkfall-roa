// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dto
extends dtq {
    public static final int zet = 3;
    private drw zcl = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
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
        this.aab(this.zcl.zaj, this.zcl.zat);
        if (this.zcl.zax != null) {
            this.aab(this.zcl.zam, this.zcl.zax);
        }
        if (this.State == 3) {
            this.bcv(this.zcl.zau);
        }
    }

    @Override
    protected void jnn() {
        assert (this.State == 2);
        this.aab(this.zcl.zaj, this.zcl.zat);
        if (this.zcl.zax != null) {
            this.aab(this.zcl.zam, this.zcl.zax);
        }
    }

    @Override
    protected void jno() {
        this.zcl = (drw)this.zfc;
        if (this.zcl.zav) {
            this.aaa(this.zcl.zam, (dsg)this.zcl.zat, this.zcl.zax);
        } else {
            this.aaa(this.zcl.zat.gdu, this.zcl.zau, this.zcl.zau, this.zcl.zat.zbi);
        }
    }

    private void aaa(fwl fwl2) {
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
            case 11: {
                if (fwl2.agf) {
                    this.State = 2;
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFSplitInternallyPerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aac(gny gny2) {
        if (gny2.ajmn == null) {
            nhv.aav(5, "SFSplitInternallyPerformer", "handleResourceCreateResponseMessage() Resource '" + this.zcl.zat.jne() + "' could not be created.");
            return;
        }
        assert (gny2.ajmn.getGUID().equals(this.zcl.zau));
        assert (this.zcl.zat.gdu == gny2.ajmn.getResourceType());
        this.MessageDelegator.aaa(gny2.ajmn);
        if (this.zcl.zaw) {
            afs afs2 = (afs)gny2.ajmn.gvx().acx(12592);
            if (afs2 == null) {
                afs2 = new afs();
                afs2.setType(12592);
                gny2.ajmn.gvx().aab(afs2);
            }
            afs2.acc(true);
        }
        this.State = 3;
        if (drg.yzd) {
            this.zfe = true;
        }
        this.aaa(this.zcl.zam, this.zcl.zat, this.zcl.zan, gny2.ajmn.getGUID());
    }
}

