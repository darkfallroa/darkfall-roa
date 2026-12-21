// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mvp
extends Thread {
    private mvq bnoo = null;
    private boolean ado = true;
    private long bnmb = 1000L;
    private int bnmc = 4;
    private int bnry = 0;

    public mvp(mvq mvq2) {
        this.bnoo = mvq2;
    }

    public void boh(boolean bl) {
        this.ado = bl;
    }

    public long rrv() {
        return this.bnmb;
    }

    public void acd(long l) {
        this.bnmb = l;
    }

    public int rrw() {
        return this.bnmc;
    }

    public void dvh(int n) {
        this.bnmc = n;
    }

    @Override
    public void run() {
        try {
            while (this.ado) {
                mvp.sleep(this.bnmb);
                ++this.bnry;
                if (this.bnry == this.bnmc) {
                    this.bnry = 0;
                    this.bnoo.boi(true);
                    continue;
                }
                this.bnoo.boi(false);
            }
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}

