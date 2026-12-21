// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.NumberFormat;
import java.util.Locale;

class jgs
implements ndk {
    final /* synthetic */ jgp atuy;

    jgs(jgp jgp2) {
        this.atuy = jgp2;
    }

    @Override
    public final void observeEvent() {
        double d = this.atuy.atul.pvh().oub() * (double)this.atuy.atur.nuv();
        this.atuy.atut = this.atuy.atul.pvh().oub();
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        htz htz2 = jgp.aad((jgp)this.atuy).mfz().aofz.aumq;
        if (!htz2.aad((hrv)this.atuy.atur.cib())) {
            return;
        }
        this.atuy.atsq = jgp.aae(this.atuy).aaa(nfb.brni.fjh(), nfb.brnh.aad(new nls(this.atuy.atut.intValue()), new nly(this.atuy.atur.fsk()), new nly(numberFormat.format(d))).fjh(), new kuw[]{jgp.atty, jgp.attz}, null, jgp.atty, jgp.attz, this.atuy.atud);
    }
}

