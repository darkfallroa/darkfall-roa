// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nyt
implements Runnable {
    boolean awv = true;
    final /* synthetic */ nyo bwgy;

    nyt(nyo nyo2) {
        this.bwgy = nyo2;
    }

    @Override
    public void run() {
        nhv.aav(0, this.getClass().getSimpleName(), "run() : Starting Updater thread");
        while (this.awv) {
            try {
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            this.bwgy.bwgi.bvb(Float.toString(this.bwgy.bwgn.getX()));
            this.bwgy.bwgj.bvb(Float.toString(this.bwgy.bwgn.getY()));
            this.bwgy.bwgl.bvb(Float.toString(this.bwgy.bwgn.getZ()));
            this.bwgy.bwgi.updateUI();
            this.bwgy.bwgj.updateUI();
            this.bwgy.bwgl.updateUI();
        }
        nhv.aav(0, this.getClass().getSimpleName(), "run() : Stopping Updater thread");
    }
}

