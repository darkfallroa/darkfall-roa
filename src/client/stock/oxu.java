// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;

class oxu
implements Runnable {
    private boolean aiqk = true;
    private int byyj = 40;
    private int byyk = 40;
    final /* synthetic */ oxh bzan;

    oxu(oxh oxh2) {
        this.bzan = oxh2;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(50L);
            }
            catch (Exception exception) {
                // empty catch block
            }
            this.byyj = this.aiqk ? (this.byyj += this.byyk) : (this.byyj -= this.byyk);
            if (this.byyj >= 250) {
                this.byyj = 254;
                this.aiqk = false;
            } else if (this.byyj <= 40) {
                this.byyj = 40;
                this.aiqk = true;
            }
            this.bzan.byhr = new Color(this.byyj, 30, 30);
            this.bzan.byzi.repaint();
        }
    }
}

