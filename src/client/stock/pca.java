// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pca
extends KeyAdapter {
    final /* synthetic */ pbs bzky;

    pca(pbs pbs2) {
        this.bzky = pbs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.bzky.aae(keyEvent);
    }
}

