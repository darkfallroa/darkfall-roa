// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.SwingUtilities;

class nvd
implements Runnable {
    final /* synthetic */ Runnable bvzg;
    final /* synthetic */ nvb bvzh;

    nvd(nvb nvb2, Runnable runnable) {
        this.bvzh = nvb2;
        this.bvzg = runnable;
    }

    @Override
    public void run() {
        try {
            this.bvzh.aae(this.bvzh.cqc());
        }
        finally {
            this.bvzh.bvze.clear();
        }
        SwingUtilities.invokeLater(this.bvzg);
    }
}

