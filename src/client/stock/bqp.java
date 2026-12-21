// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bqp
extends bqg {
    private boolean cnax = false;
    private boolean cnay = false;

    public final void bwk(boolean bl) {
        if (this.cnax != bl) {
            this.cnax = bl;
            this.cnay = true;
        }
        this.wtz();
    }

    private void wtz() {
        if (!this.cnay || this.eto() == null) {
            return;
        }
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.acom = true;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = this.cnax ? 131072 : 262144;
        this.MessageDelegator.aaa(mkv2);
        this.cnay = false;
    }

    public bqp(css css2) {
        super(1, css2);
    }

    @Override
    public void etd() {
        assert (this.Initialized);
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = true;
        mkv2.afs = this.GUID;
        mkv2.eer = this.GUID;
        mkv2.blwj = 1;
        mkv2.njs = true;
        this.MessageDelegator.aaa(mkv2);
        this.aoj(mkv2.getGUID());
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (this.cnax) {
            return;
        }
        if (!this.ilc) {
            return;
        }
        assert (this.eto() != null);
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.acom = true;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = 8;
        mkv2.blwk = sFVector3;
        this.MessageDelegator.aaa(mkv2);
    }

    @Override
    public final void etu() {
        if (this.cnax) {
            return;
        }
        if (!this.ilc) {
            return;
        }
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = 8192;
        mkv2.blwm = true;
        this.MessageDelegator.aaa(mkv2);
    }

    @Override
    public void acw(SFVector3 sFVector3) {
        if (!this.ilc) {
            return;
        }
        SFGUID sFGUID = this.ets();
        assert (sFGUID != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.ajnu = false;
        mkj2.afs = this.GUID;
        mkj2.eer = sFGUID;
        mkj2.blqk = 4;
        mkj2.ajfk = sFVector3;
        mkj2.xam = true;
        mkj2.xan = true;
        mkj2.CapForceToXZPlane = false;
        mkj2.ajfm = false;
        mkj2.ajfn = false;
        this.MessageDelegator.aaa(mkj2);
    }

    @Override
    public void etv() {
        if (this.cnax) {
            return;
        }
        if (!this.ilc) {
            return;
        }
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.acom = true;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = 16;
        mkv2.blog = true;
        this.MessageDelegator.aaa(mkv2);
    }

    @Override
    public final void axd(int n) {
        if (this.cnax) {
            return;
        }
        assert (n >= 0);
        if (!this.ilc) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3();
        switch (n) {
            case 0: {
                sFVector3.z = -1.0f;
                break;
            }
            case 1: {
                sFVector3.z = 1.0f;
                break;
            }
            case 2: {
                sFVector3.x = 1.0f;
                break;
            }
            case 3: {
                sFVector3.x = -1.0f;
                break;
            }
            default: {
                nhv.aav(5, "SFWalkController", "notifySideStepTriggered() Invalid directiontype provided: " + n);
                return;
            }
        }
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = 16384;
        mkv2.blwl = true;
        mkv2.blwk = sFVector3;
        this.MessageDelegator.aaa(mkv2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5387: {
                this.aaa((mso)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
        this.wtz();
    }

    @Override
    public void ete() {
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.blwj = 2;
        mkv2.eer = this.eto();
        this.MessageDelegator.aaa(mkv2);
    }

    private void aaa(mso mso2) {
        if (!this.ilc) {
            return;
        }
        mkv mkv2 = (mkv)this.MessageDelegator.aae(3333);
        mkv2.ajnu = false;
        mkv2.afs = this.GUID;
        mkv2.eer = this.eto();
        mkv2.blwj = 8192;
        mkv2.blwm = false;
        this.MessageDelegator.aaa(mkv2);
    }
}

