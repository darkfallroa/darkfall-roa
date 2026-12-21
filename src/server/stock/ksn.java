// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ksn
extends esw {
    private final dll ery;
    private SFGUID kJy = null;

    public ksn(dll dll2) {
        this.ery = dll2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.cfR();
    }

    public void d(exf exf2) {
        if (exf2.getBooleanValue() && this.kJy == null) {
            this.HX(lut.lyG);
        } else if (!exf2.getBooleanValue() && this.kJy != null) {
            this.cfR();
        }
    }

    private void HX(int n2) {
        assert (this.kJy == null);
        if (this.ery.bu() == null) {
            return;
        }
        this.kJy = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = this.kJy;
        gmp2.TargetObjectGUID = this.ery.bu().getGUID();
        gmp2.TargetPosition = this.ery.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    private void cfR() {
        if (this.kJy == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.kJy;
        this.MessageDelegator.w(cvu2);
        this.kJy = null;
    }
}

