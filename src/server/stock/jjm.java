// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.SwingUtilities;

class jjm
implements Runnable {
    final /* synthetic */ Runnable jGK;
    final /* synthetic */ ahe jDe;

    jjm(ahe ahe2, Runnable runnable) {
        this.jDe = ahe2;
        this.jGK = runnable;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            ahe.a(this.jDe, this.jDe.a());
        }
        finally {
            ahe.a(this.jDe).clear();
        }
        SwingUtilities.invokeLater(this.jGK);
    }
}

