// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nyr
extends KeyAdapter {
    final /* synthetic */ nyo bwgw;

    nyr(nyo nyo2) {
        this.bwgw = nyo2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10 && this.bwgw.bwgp != null) {
            this.bwgw.bwgp.actionPerformed(null);
        }
    }
}

