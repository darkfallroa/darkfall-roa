// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hva
implements Runnable {
    final /* synthetic */ jkh gbJ;

    private hva(jkh jkh2) {
        this.gbJ = jkh2;
    }

    @Override
    public void run() {
        while (true) {
            if (jkh.a(this.gbJ) == null || jkh.a(this.gbJ).cln() == null) {
                continue;
            }
            if (!jkh.a(this.gbJ).isDisplayable()) {
                return;
            }
            jkh.b(this.gbJ).setText(jkh.a(this.gbJ).clm());
            jkh.c(this.gbJ);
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

    /* synthetic */ hva(jkh jkh2, fgf fgf2) {
        this(jkh2);
    }
}

