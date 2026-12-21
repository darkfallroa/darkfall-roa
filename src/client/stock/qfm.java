// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class qfm
implements qfj {
    final /* synthetic */ qfl ceko;

    qfm(qfl qfl2) {
        this.ceko = qfl2;
    }

    @Override
    public void bps(SFGUID sFGUID) {
        if (this.ceko.cejt == null || !this.ceko.cejt.akbp) {
            return;
        }
        if (this.ceko.cejb.adc(this.ceko.cejt.acko, sFGUID)) {
            this.ceko.bdd(nfb.ceux.fjh());
        }
    }

    @Override
    public void abt(SFGUID sFGUID, boolean bl) {
        if (this.ceko.cejt == null || !this.ceko.cejt.akbp) {
            return;
        }
        SFGUID[] sFGUIDArray = this.ceko.abu(sFGUID, !bl);
        if (this.ceko.cejb.aad(this.ceko.cejt.acko, sFGUIDArray)) {
            this.ceko.bdd(nfb.ceux.fjh());
        }
    }
}

