// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dhl
extends esw {
    final dll ery;
    private SFGUID erz;

    public dhl(dll dll2) {
        this.ery = dll2;
    }

    public void b(exf exf2) {
        if (exf2.getBooleanValue() && this.erz == null) {
            this.nQ(this.apP());
        } else if (!exf2.getBooleanValue() && this.erz != null) {
            this.apQ();
        }
    }

    private int apP() {
        int n2 = igs.Cv(this.ery.br());
        switch (n2) {
            case 1: 
            case 3: 
            case 5: {
                return lut.lyj;
            }
        }
        return lut.lyk;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.apQ();
    }

    private void nQ(int n2) {
        assert (this.erz == null);
        if (this.ery.bu() == null) {
            return;
        }
        this.erz = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = this.erz;
        gmp2.TargetObjectGUID = this.ery.bu().getGUID();
        gmp2.TargetPosition = this.ery.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    private void apQ() {
        if (this.erz == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.erz;
        this.MessageDelegator.w(cvu2);
        this.erz = null;
    }
}

