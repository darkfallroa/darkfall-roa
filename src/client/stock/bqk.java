// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bqk
extends bqg {
    public bqk(css css2) {
        super(5, css2);
    }

    @Override
    public void etd() {
        assert (this.Initialized);
        mkd mkd2 = (mkd)this.MessageDelegator.aae(3339);
        mkd2.ajnu = true;
        mkd2.afs = this.GUID;
        mkd2.eer = this.GUID;
        mkd2.blme = 1;
        mkd2.njs = true;
        mkd2.blmf = false;
        mkd2.blmg = false;
        mkd2.blmh = false;
        mkd2.blmi = false;
        mkd2.blmj = false;
        this.MessageDelegator.aaa(mkd2);
        this.aoj(mkd2.getGUID());
    }

    @Override
    public void acx(SFVector3 sFVector3) {
        if (!this.ilc) {
            return;
        }
        assert (this.eto() != null);
        mkd mkd2 = (mkd)this.MessageDelegator.aae(3339);
        mkd2.afs = this.GUID;
        mkd2.eer = this.eto();
        mkd2.blme = 496;
        boolean bl = false;
        boolean bl2 = false;
        if (sFVector3.z > 0.0f) {
            bl2 = true;
        }
        if (sFVector3.z < 0.0f) {
            bl = true;
        }
        boolean bl3 = false;
        boolean bl4 = false;
        if (sFVector3.x < 0.0f) {
            bl3 = true;
        }
        if (sFVector3.x > 0.0f) {
            bl4 = true;
        }
        boolean bl5 = false;
        if (sFVector3.y > 0.0f) {
            bl5 = true;
        }
        mkd2.blmf = bl;
        mkd2.blmg = bl2;
        mkd2.blmh = bl4;
        mkd2.blmi = bl3;
        mkd2.blmj = bl5;
        this.MessageDelegator.aaa(mkd2);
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
        mkd mkd2 = (mkd)this.MessageDelegator.aae(3339);
        mkd2.ajnu = false;
        mkd2.afs = this.GUID;
        mkd2.eer = this.eto();
        mkd2.blme = 2;
        this.MessageDelegator.aaa(mkd2);
    }
}

