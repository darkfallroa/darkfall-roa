// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class qkg
implements qlv {
    final /* synthetic */ qkf cflg;

    qkg(qkf qkf2) {
        this.cflg = qkf2;
    }

    @Override
    public void bpz(SFGUID sFGUID) {
        if (this.cflg.cfla != null && this.cflg.cfla.equals(sFGUID) && this.cflg.ovz()) {
            this.cflg.uzu();
        }
    }
}

