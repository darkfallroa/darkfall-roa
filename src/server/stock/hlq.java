// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

class hlq
implements Runnable {
    private Map aFv = null;
    private int ioQ = 0;
    final /* synthetic */ zv Lc;

    public hlq(zv zv2, Map map2) {
        this.Lc = zv2;
        this.aFv = map2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (act.agZ) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            Map map2 = this.aFv;
            synchronized (map2) {
                if (this.ioQ != this.aFv.size() || zv.f(this.Lc)) {
                    this.ioQ = this.aFv.size();
                    zv.g(this.Lc);
                }
            }
        }
    }
}

