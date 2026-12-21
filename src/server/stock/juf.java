// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class juf
extends KeyAdapter {
    final /* synthetic */ clw cFm;

    juf(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            clw.l(this.cFm);
        }
    }
}

