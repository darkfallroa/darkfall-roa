// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pux
extends KeyAdapter {
    final /* synthetic */ puw cbpi;

    pux(puw puw2) {
        this.cbpi = puw2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            try {
                this.cbpi.aaa(this.cbpi.cboz, this.cbpi.cboz.tof(), this.cbpi.cboz.tfa().getName());
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getName(), "Directory");
            }
        }
    }
}

