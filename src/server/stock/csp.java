// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class csp
implements Runnable {
    final /* synthetic */ boolean dYS;
    final /* synthetic */ ccf dYT;

    csp(ccf ccf2, boolean bl2) {
        this.dYT = ccf2;
        this.dYS = bl2;
    }

    @Override
    public void run() {
        if (this.dYS && !ccf.a(this.dYT).isSelected()) {
            ccf.a(this.dYT).doClick();
        } else if (!this.dYS && ccf.a(this.dYT).isSelected()) {
            ccf.a(this.dYT).doClick();
        }
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}

