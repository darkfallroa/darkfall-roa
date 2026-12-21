// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;

class cpw
implements Runnable {
    private boolean azb = true;
    private int azc = 40;
    private int azd = 40;
    final /* synthetic */ lfw dSR;

    private cpw(lfw lfw2) {
        this.dSR = lfw2;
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
            lfw.a(this.dSR, new Color(this.azc, 30, 30));
            this.dSR.repaint();
        }
    }

    /* synthetic */ cpw(lfw lfw2, eez eez2) {
        this(lfw2);
    }
}

