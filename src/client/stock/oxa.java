// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class oxa
implements Runnable {
    final /* synthetic */ owv byxt;

    oxa(owv owv2) {
        this.byxt = owv2;
    }

    @Override
    public void run() {
        while (true) {
            if (this.byxt.bxuc == null || this.byxt.bxuc.gxm() == null) {
                continue;
            }
            if (!this.byxt.bxuc.isDisplayable()) {
                return;
            }
            this.byxt.bxtx.setText(this.byxt.bxuc.ttd());
            this.byxt.tok();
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

