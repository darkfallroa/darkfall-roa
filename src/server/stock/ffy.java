// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ffy
implements Runnable {
    final /* synthetic */ hdf gbB;

    private ffy(hdf hdf2) {
        this.gbB = hdf2;
    }

    @Override
    public void run() {
        while (true) {
            if (hdf.a(this.gbB) == null || hdf.a(this.gbB).cln() == null) {
                continue;
            }
            hdf.b(this.gbB).setText(hdf.a(this.gbB).cln());
            hdf.c(this.gbB).setText(hdf.a(this.gbB).clm());
            hdf.d(this.gbB);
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

    /* synthetic */ ffy(hdf hdf2, hfb hfb2) {
        this(hdf2);
    }
}

