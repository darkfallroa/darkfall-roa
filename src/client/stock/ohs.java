// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ohs
implements Runnable {
    final /* synthetic */ boolean bxfc;
    final /* synthetic */ ohp bxfd;

    ohs(ohp ohp2, boolean bl) {
        this.bxfd = ohp2;
        this.bxfc = bl;
    }

    @Override
    public void run() {
        if (this.bxfc && !this.bxfd.bxev.isSelected()) {
            this.bxfd.bxev.doClick();
        } else if (!this.bxfc && this.bxfd.bxev.isSelected()) {
            this.bxfd.bxev.doClick();
        }
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}

