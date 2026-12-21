// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class deg
extends KeyAdapter {
    final /* synthetic */ kzz eoQ;

    deg(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            kzz.c(this.eoQ);
            kzz.d(this.eoQ);
        }
    }
}

