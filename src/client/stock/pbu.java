// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pbu
extends KeyAdapter {
    final /* synthetic */ pbs bzks;

    pbu(pbs pbs2) {
        this.bzks = pbs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.bzks.aaf(keyEvent);
    }
}

