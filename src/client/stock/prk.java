// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

class prk
implements Runnable {
    final /* synthetic */ prf cbdr;

    public prk(prf prf2) {
        this.cbdr = prf2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (this.cbdr.bxfk) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (this.cbdr.cbdf == null) continue;
            Collection collection = this.cbdr.cbdf;
            synchronized (collection) {
                if (this.cbdr.cbdj != this.cbdr.cbdf.size()) {
                    this.cbdr.cbdj = this.cbdr.cbdf.size();
                    this.cbdr.ucd();
                }
            }
        }
        System.out.println("Table update thread killed!");
    }
}

