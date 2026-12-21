// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class llv
implements Runnable {
    final /* synthetic */ hvs dYV;

    private llv(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void run() {
        while (true) {
            if (hvs.a(this.dYV) == null || hvs.a(this.dYV).cln() == null) {
                continue;
            }
            hvs.b(this.dYV).setText(hvs.a(this.dYV).cln());
            hvs.c(this.dYV).setText(hvs.a(this.dYV).clm());
            hvs.d(this.dYV);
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

    /* synthetic */ llv(hvs hvs2, flz flz2) {
        this(hvs2);
    }
}

