// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class un
extends Thread {
    private int Sr = 0;
    final /* synthetic */ pp Ss;

    public un(pp pp2, int n2) {
        this.Ss = pp2;
        this.Sr = n2;
    }

    @Override
    public void run() {
        un un2 = this;
        synchronized (un2) {
            while (true) {
                try {
                    while (true) {
                        this.wait(this.Sr);
                        if (!this.Ss.isVisible()) continue;
                        this.Ss.rescanCurrentDirectory();
                    }
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                    continue;
                }
                break;
            }
        }
    }
}

