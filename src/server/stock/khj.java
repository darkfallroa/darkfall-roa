// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class khj
implements Runnable {
    final /* synthetic */ keg krC;

    private khj(keg keg2) {
        this.krC = keg2;
    }

    @Override
    public void run() {
        while (true) {
            if (keg.a(this.krC) == null || keg.a(this.krC).cln() == null) {
                continue;
            }
            keg.b(this.krC).setText(keg.a(this.krC).cln());
            keg.c(this.krC).setText(keg.a(this.krC).clm());
            keg.d(this.krC);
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

    /* synthetic */ khj(keg keg2, lrs lrs2) {
        this(keg2);
    }
}

