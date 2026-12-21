// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mau
extends Thread {
    private gmu cJg = null;
    private boolean jOL = true;
    private long iAD = 1000L;
    private int iAE = 4;
    private int lFw = 0;

    public mau(gmu gmu2) {
        this.cJg = gmu2;
    }

    public void pV(boolean bl2) {
        this.jOL = bl2;
    }

    public long cvD() {
        return this.iAD;
    }

    public void E(long l2) {
        this.iAD = l2;
    }

    public int cvE() {
        return this.iAE;
    }

    public void Mr(int n2) {
        this.iAE = n2;
    }

    @Override
    public void run() {
        try {
            while (this.jOL) {
                mau.sleep(this.iAD);
                ++this.lFw;
                if (this.lFw == this.iAE) {
                    this.lFw = 0;
                    this.cJg.jR(true);
                    continue;
                }
                this.cJg.jR(false);
            }
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}

