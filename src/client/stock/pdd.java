// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pdd
extends KeyAdapter {
    final /* synthetic */ pcr bzpf;

    pdd(pcr pcr2) {
        this.bzpf = pcr2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            this.bzpf.tws();
            this.bzpf.twt();
        }
    }
}

