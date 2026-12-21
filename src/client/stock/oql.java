// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class oql
implements Runnable {
    final /* synthetic */ oqh byhp;

    oql(oqh oqh2) {
        this.byhp = oqh2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.byhp.bxuc == null || this.byhp.bxuc.gxm() == null) {
                continue;
            }
            this.byhp.bxub.setText(this.byhp.bxuc.gxm());
            this.byhp.bxtx.setText(this.byhp.bxuc.ttd());
            this.byhp.tok();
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

