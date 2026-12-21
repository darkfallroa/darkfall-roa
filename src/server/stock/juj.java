// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class juj
extends KeyAdapter {
    final /* synthetic */ lke jRe;

    juj(lke lke2) {
        this.jRe = lke2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        this.jRe.h(keyEvent);
    }
}

