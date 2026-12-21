// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class gqw
implements jlq {
    final /* synthetic */ bkz abr;

    gqw(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        if (bkz.b(this.abr) != null) {
            bkz.c(this.abr).setPosition(bkz.b(this.abr));
        }
        if (bkz.d(this.abr) != null) {
            bkz.c(this.abr).setRotation(bkz.d(this.abr));
        }
        bkz.a(this.abr, null);
    }
}

