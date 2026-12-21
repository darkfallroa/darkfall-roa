// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class nwy
implements KeyListener {
    final /* synthetic */ nwx bwdw;

    nwy(nwx nwx2) {
        this.bwdw = nwx2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            lqo[] lqoArray = this.bwdw.tfc();
            int n = 0;
            for (lqo lqo2 : lqoArray) {
                if (!lqo2.getName().toLowerCase().endsWith(".xlk")) continue;
                lqo2.delete();
                ++n;
            }
            if (n > 0) {
                this.bwdw.updateUI();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

