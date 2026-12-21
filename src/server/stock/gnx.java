// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class gnx
extends KeyAdapter {
    final /* synthetic */ hvs dYV;

    gnx(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        hvs.d(this.dYV, keyEvent);
    }
}

