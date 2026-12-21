// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class mvt
extends KeyAdapter {
    final /* synthetic */ mvq bntf;

    mvt(mvq mvq2) {
        this.bntf = mvq2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.bntf.aab(keyEvent);
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        this.bntf.aac(keyEvent);
    }
}

