// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pdz
extends KeyAdapter {
    final /* synthetic */ agi bzqn;
    final /* synthetic */ pdt bzqo;

    pdz(pdt pdt2, agi agi2) {
        this.bzqo = pdt2;
        this.bzqn = agi2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.bzqn.ach(this.bzqo.bzqc.ter());
        }
    }
}

