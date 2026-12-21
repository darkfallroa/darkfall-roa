// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bqn
extends bqg {
    private static final float mhg = 0.1f;
    private static final float mhh = 0.5f;

    public bqn(css css2) {
        super(3, css2);
    }

    @Override
    public void etd() {
        assert (this.Initialized);
        mkq mkq2 = (mkq)this.MessageDelegator.aae(3335);
        mkq2.ajnu = true;
        mkq2.afs = this.GUID;
        mkq2.eer = this.GUID;
        mkq2.bltb = 261633;
        mkq2.njs = true;
        mkq2.blrs = 1.0995574f;
        mkq2.blrt = 10.0f;
        mkq2.blru = 0.1f;
        mkq2.blrv = 0.5f;
        mkq2.blry = 4.0f;
        mkq2.blrz = 5.0f;
        mkq2.blih = new SFVector3(0.0f, 0.0f, 1.0f);
        mkq2.blrw = 3.0f;
        mkq2.blrx = 8.0f;
        this.MessageDelegator.aaa(mkq2);
        this.aoj(mkq2.getGUID());
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (!this.ilc) {
            return;
        }
        assert (this.eto() != null);
        mkq mkq2 = (mkq)this.MessageDelegator.aae(3335);
        mkq2.afs = this.GUID;
        mkq2.eer = this.eto();
        mkq2.bltb = 504;
        boolean bl = false;
        boolean bl2 = false;
        if (sFVector3.x > 0.0f) {
            bl = true;
        }
        if (sFVector3.x < 0.0f) {
            bl2 = true;
        }
        boolean bl3 = false;
        boolean bl4 = false;
        if (sFVector3.y > 0.0f) {
            bl3 = true;
        }
        if (sFVector3.y < 0.0f) {
            bl4 = true;
        }
        boolean bl5 = false;
        boolean bl6 = false;
        if (sFVector3.z > 0.0f) {
            bl5 = true;
        }
        if (sFVector3.z < 0.0f) {
            bl6 = true;
        }
        mkq2.blrr = bl;
        mkq2.blrq = bl2;
        mkq2.bltd = bl3;
        mkq2.bltc = bl4;
        mkq2.blro = bl5;
        mkq2.blrp = bl6;
        this.MessageDelegator.aaa(mkq2);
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
    public void ete() {
        mkq mkq2 = (mkq)this.MessageDelegator.aae(3335);
        mkq2.ajnu = false;
        mkq2.afs = this.GUID;
        mkq2.eer = this.eto();
        mkq2.bltb = 2;
        this.MessageDelegator.aaa(mkq2);
    }

    public void eua() {
        this.agc(0.1f);
    }

    public void agc(float f) {
        assert (this.Initialized);
        assert (f > 0.0f);
        if (!this.ilc) {
            return;
        }
        assert (this.eto() != null);
        mkq mkq2 = (mkq)this.MessageDelegator.aae(3335);
        mkq2.ajnu = false;
        mkq2.afs = this.GUID;
        mkq2.eer = this.eto();
        mkq2.bltb = 2048;
        mkq2.blru = f;
        this.MessageDelegator.aaa(mkq2);
    }
}

