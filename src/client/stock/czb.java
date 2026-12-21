// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class czb
extends cyz
implements cds {
    private cgi rwd = null;

    public czb() {
        super(true);
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void aac(cgi cgi2) {
        this.rwd = null;
    }

    @Override
    public void cleanUp() {
        if (this.nuz != null) {
            this.MessageDelegator.aoi(this.nuz.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.rwd != null && this.rwd.aaa(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 4878: 
            case 11777: {
                this.nuz.receiveMessage(sFMessageBase);
                break;
            }
            case 20228: {
                this.aaa((hfb)sFMessageBase);
                break;
            }
            case 26632: {
                this.aaa((gbr)sFMessageBase);
                break;
            }
            case 8001: {
                this.aaa((fxr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hfb hfb2) {
        hfc hfc2 = (hfc)this.MessageDelegator.aap(20229, this.getGUID(), hfb2.aej());
        this.MessageDelegator.aab(hfb2, hfc2);
        hfc2.dbz = hfb2.dbz;
        hfc2.nvs = false;
        this.MessageDelegator.abd(hfc2);
    }

    private void aaa(gbr gbr2) {
        cbq cbq2 = (cbq)this.hvf().azo(128);
        if (cbq2 != null) {
            cbq2.receiveMessage(gbr2);
        }
    }

    private void aaa(fxr fxr2) {
        cbq cbq2 = (cbq)this.hvf().azo(128);
        if (cbq2 != null) {
            cbq2.receiveMessage(fxr2);
        }
    }

    public void aac(mcf mcf2) {
        cbq cbq2 = (cbq)this.hvf().azo(128);
        if (cbq2 == null) {
            return;
        }
        cbq2.aaa(mcf2);
    }

    public mcf hvg() {
        bzr bzr2 = this.hvf();
        if (bzr2 == null) {
            return null;
        }
        bzj bzj2 = bzr2.azo(128);
        if (bzj2 == null) {
            return null;
        }
        cbq cbq2 = (cbq)bzj2;
        mcf mcf2 = new mcf();
        cbq2.aab(mcf2);
        return mcf2;
    }

    public void gxe() {
        this.gwm();
        cbq cbq2 = (cbq)this.hvf().azo(128);
        if (cbq2 != null) {
            cbq2.setPosition(this.gdz().gav());
        }
    }
}

