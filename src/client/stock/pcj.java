// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class pcj
implements Runnable {
    final /* synthetic */ pbs bzli;

    pcj(pbs pbs2) {
        this.bzli = pbs2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.bzli.bxuc == null || this.bzli.bxuc.gxm() == null) {
                continue;
            }
            this.bzli.bxub.setText(this.bzli.bxuc.gxm());
            this.bzli.bxtx.setText(this.bzli.bxuc.ttd());
            this.bzli.tok();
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

