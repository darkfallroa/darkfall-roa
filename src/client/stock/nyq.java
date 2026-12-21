// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nyq
extends KeyAdapter {
    final /* synthetic */ nyo bwgv;

    nyq(nyo nyo2) {
        this.bwgv = nyo2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10 && this.bwgv.bwgp != null) {
            this.bwgv.bwgp.actionPerformed(null);
        }
    }
}

