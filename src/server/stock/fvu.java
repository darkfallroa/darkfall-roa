// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fvu
implements Runnable {
    final /* synthetic */ jnj gVq;

    private fvu(jnj jnj2) {
        this.gVq = jnj2;
    }

    @Override
    public void run() {
        while (true) {
            if (jnj.b(this.gVq) == null || jnj.b(this.gVq).cln() == null) {
                continue;
            }
            jnj.c(this.gVq).setText(jnj.b(this.gVq).cln());
            jnj.d(this.gVq).setText(jnj.b(this.gVq).clm());
            jnj.e(this.gVq);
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

    /* synthetic */ fvu(jnj jnj2, ldx ldx2) {
        this(jnj2);
    }
}

