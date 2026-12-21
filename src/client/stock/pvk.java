// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pvk
extends KeyAdapter {
    final /* synthetic */ pvh cbqd;

    pvk(pvh pvh2) {
        this.cbqd = pvh2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 38) {
            this.cbqd.ufj();
        }
        if (keyEvent.getKeyCode() == 40) {
            this.cbqd.ufj();
        }
        if (keyEvent.getKeyCode() == 27) {
            this.cbqd.cbpy.clearSelection();
        }
    }
}

