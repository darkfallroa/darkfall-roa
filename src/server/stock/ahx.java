// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;

class ahx
implements Runnable {
    private boolean azb = true;
    private int azc = 40;
    private int azd = 40;
    final /* synthetic */ bwc aze;

    private ahx(bwc bwc2) {
        this.aze = bwc2;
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
            this.azc = this.azb ? (this.azc += this.azd) : (this.azc -= this.azd);
            if (this.azc >= 250) {
                this.azc = 254;
                this.azb = false;
            } else if (this.azc <= 40) {
                this.azc = 40;
                this.azb = true;
            }
            bwc.a(this.aze, new Color(this.azc, 30, 30));
            bwc.q(this.aze).repaint();
        }
    }

    /* synthetic */ ahx(bwc bwc2, kid kid2) {
        this(bwc2);
    }
}

