// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class onw
extends Thread {
    private int bxtv = 0;
    final /* synthetic */ onv bxtw;

    public onw(onv onv2, int n) {
        this.bxtw = onv2;
        this.bxtv = n;
    }

    @Override
    public void run() {
        onw onw2 = this;
        synchronized (onw2) {
            while (true) {
                try {
                    while (true) {
                        this.wait(this.bxtv);
                        if (!this.bxtw.isVisible()) continue;
                        this.bxtw.rescanCurrentDirectory();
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

