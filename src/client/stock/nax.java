// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nax
extends KeyAdapter {
    final /* synthetic */ nas bojn;

    nax(nas nas2) {
        this.bojn = nas2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            int n = this.bojn.bojh.getSelectedIndex();
            this.bojn.dvv(n);
        }
    }
}

