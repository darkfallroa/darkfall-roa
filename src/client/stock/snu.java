// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class snu
implements Runnable {
    final /* synthetic */ StringBuilder cyoz;
    final /* synthetic */ snt cypa;

    snu(snt snt2, StringBuilder stringBuilder) {
        this.cypa = snt2;
        this.cyoz = stringBuilder;
    }

    @Override
    public void run() {
        this.cypa.cyoy.csf(this.cyoz.toString());
        this.cypa.cyoy.cyor.setEnabled(true);
    }
}

