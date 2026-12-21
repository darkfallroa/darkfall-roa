// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cnb
implements Runnable {
    boolean dNH = true;
    final /* synthetic */ jzu dNI;

    private cnb(jzu jzu2) {
        this.dNI = jzu2;
    }

    @Override
    public void run() {
        dkh.c(0, this.getClass().getSimpleName(), "run() : Starting Updater thread");
        while (this.dNH) {
            try {
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            jzu.d(this.dNI).k(Float.toString(jzu.c(this.dNI).getX()));
            jzu.e(this.dNI).k(Float.toString(jzu.c(this.dNI).getY()));
            jzu.f(this.dNI).k(Float.toString(jzu.c(this.dNI).getZ()));
            jzu.d(this.dNI).updateUI();
            jzu.e(this.dNI).updateUI();
            jzu.f(this.dNI).updateUI();
        }
        dkh.c(0, this.getClass().getSimpleName(), "run() : Stopping Updater thread");
    }

    /* synthetic */ cnb(jzu jzu2, feb feb2) {
        this(jzu2);
    }
}

