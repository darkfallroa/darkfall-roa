// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class fly
extends KeyAdapter {
    final /* synthetic */ hvs dYV;

    fly(hvs hvs2) {
        this.dYV = hvs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        hvs.a(this.dYV, keyEvent);
    }
}

