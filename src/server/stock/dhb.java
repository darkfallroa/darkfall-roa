// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class dhb
implements zs {
    final /* synthetic */ bkm eqY;

    dhb(bkm bkm2) {
        this.eqY = bkm2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        if (!(sFResponseBase instanceof cwr)) {
            dkh.c(5, this.getClass().getName(), "handleResponse() : response not sfcamerainforesponse");
            return;
        }
        cwr cwr2 = (cwr)sFResponseBase;
        this.eqY.czX = new eii(cwr2.efm);
        this.eqY.czX.b(new eii(cwr2.efo));
    }
}

