// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class opk
implements Runnable {
    final /* synthetic */ opi bxxt;

    opk(opi opi2) {
        this.bxxt = opi2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.bxxt.bxuc == null || this.bxxt.bxuc.gxm() == null) {
                continue;
            }
            this.bxxt.bxub.setText(this.bxxt.bxuc.gxm());
            this.bxxt.bxtx.setText(this.bxxt.bxuc.ttd());
            this.bxxt.tok();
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

