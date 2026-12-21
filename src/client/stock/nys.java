// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nys
extends KeyAdapter {
    final /* synthetic */ nyo bwgx;

    nys(nyo nyo2) {
        this.bwgx = nyo2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10 && this.bwgx.bwgp != null) {
            this.bwgx.bwgp.actionPerformed(null);
        }
    }
}

