// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nzv
extends KeyAdapter {
    final /* synthetic */ nzt bwjk;

    nzv(nzt nzt2) {
        this.bwjk = nzt2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        this.bwjk.aad(keyEvent);
    }
}

