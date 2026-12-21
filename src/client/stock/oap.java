// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TimerTask;

class oap
extends TimerTask {
    final /* synthetic */ oac bwmx;

    oap(oac oac2) {
        this.bwmx = oac2;
    }

    @Override
    public void run() {
        oac.bwmf = true;
        this.bwmx.repaint();
    }
}

