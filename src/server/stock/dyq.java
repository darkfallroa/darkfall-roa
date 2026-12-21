// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class dyq
implements Runnable {
    final /* synthetic */ gcb eKJ;

    private dyq(gcb gcb2) {
        this.eKJ = gcb2;
    }

    @Override
    public void run() {
        while (true) {
            if (gcb.a(this.eKJ) == null || gcb.a(this.eKJ).cln() == null) {
                continue;
            }
            gcb.b(this.eKJ).setText(gcb.a(this.eKJ).cln());
            gcb.c(this.eKJ).setText(gcb.a(this.eKJ).clm());
            gcb.d(this.eKJ);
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

    /* synthetic */ dyq(gcb gcb2, imt imt2) {
        this(gcb2);
    }
}

