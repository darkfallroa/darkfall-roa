// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class pvn
implements Runnable {
    private Map aahb = null;
    private int cbqg = 0;
    final /* synthetic */ pvh cbqh;

    public pvn(pvh pvh2, Map map2) {
        this.cbqh = pvh2;
        this.aahb = map2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (SFWorldbuilderGlobals.bvxs) {
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            Map map2 = this.aahb;
            synchronized (map2) {
                if (this.cbqg != this.aahb.size() || this.cbqh.cbpz) {
                    this.cbqg = this.aahb.size();
                    this.cbqh.ucd();
                }
            }
        }
    }
}

