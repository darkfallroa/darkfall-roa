// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ood
implements Runnable {
    final /* synthetic */ ony bxuk;

    ood(ony ony2) {
        this.bxuk = ony2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.bxuk.bxuc == null || this.bxuk.bxuc.gxm() == null) {
                continue;
            }
            this.bxuk.bxub.setText(this.bxuk.bxuc.gxm());
            this.bxuk.bxtx.setText(this.bxuk.bxuc.ttd());
            this.bxuk.tok();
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

