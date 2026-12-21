// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nat
extends KeyAdapter {
    final /* synthetic */ nas bojj;

    nat(nas nas2) {
        this.bojj = nas2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.bojj.rxq();
        }
    }
}

