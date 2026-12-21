// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class oph
implements Runnable {
    final /* synthetic */ opa bxxr;

    oph(opa opa2) {
        this.bxxr = opa2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.bxxr.bxuc == null || this.bxxr.bxuc.gxm() == null) {
                continue;
            }
            this.bxxr.bxub.setText(this.bxxr.bxuc.gxm());
            this.bxxr.bxtx.setText(this.bxxr.bxuc.ttd());
            this.bxxr.tok();
            try {
                Thread.sleep(20L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                continue;
            }
            break;
        }
    }
}

