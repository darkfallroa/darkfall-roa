// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cqg
implements Runnable {
    private boolean dTm = true;
    final /* synthetic */ ing dTn;

    private cqg(ing ing2) {
        this.dTn = ing2;
    }

    @Override
    public void run() {
        while (this.dTm) {
            if (ing.a(this.dTn) == null || ing.a(this.dTn).cln() == null) continue;
            ing.b(this.dTn).setText(ing.a(this.dTn).clm());
            String string = ing.a(this.dTn).cln();
            if (!string.equals("")) {
                ing.c(this.dTn).setText(string);
                ing.d(this.dTn).setText("");
            }
            try {
                Thread.sleep(20L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
    }

    static /* synthetic */ boolean a(cqg cqg2, boolean bl2) {
        cqg2.dTm = bl2;
        return cqg2.dTm;
    }

    /* synthetic */ cqg(ing ing2, fym fym2) {
        this(ing2);
    }
}

