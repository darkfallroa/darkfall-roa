// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.NumberFormat;
import java.util.Locale;

class jgq
implements ndk {
    final /* synthetic */ jgp atuw;

    jgq(jgp jgp2) {
        this.atuw = jgp2;
    }

    @Override
    public final void observeEvent() {
        double d = this.atuw.atul.pvh().oub() * (double)this.atuw.atur.nuv();
        this.atuw.atut = this.atuw.atul.pvh().oub();
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        this.atuw.atsq = jgp.aaa(this.atuw).aaa(nfb.brni.fjh(), nfb.brng.aad(new nls(this.atuw.atut.intValue()), new nly(this.atuw.atur.fsk()), new nly(this.atuw.atuj.pqo())).fjh(), new kuw[]{jgp.atty, jgp.attz}, null, jgp.atty, jgp.attz, this.atuw.atub);
    }
}

