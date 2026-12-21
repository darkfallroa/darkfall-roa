// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class ifl
extends KeyAdapter {
    final /* synthetic */ gmu iOf;

    ifl(gmu gmu2) {
        this.iOf = gmu2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        gmu.b(this.iOf, keyEvent);
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        gmu.c(this.iOf, keyEvent);
    }
}

