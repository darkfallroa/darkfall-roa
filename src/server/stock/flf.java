// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class flf
extends KeyAdapter {
    final /* synthetic */ bbl ggz;

    flf(bbl bbl2) {
        this.ggz = bbl2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            bbl.d(this.ggz);
        }
    }
}

