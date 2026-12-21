// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class mvi
extends KeyAdapter {
    final /* synthetic */ mvg bnrl;

    mvi(mvg mvg2) {
        this.bnrl = mvg2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.bnrl.rrr();
        }
    }
}

