// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class psx
extends KeyAdapter {
    final /* synthetic */ psb cblx;

    psx(psb psb2) {
        this.cblx = psb2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.cblx.uda();
        }
    }
}

