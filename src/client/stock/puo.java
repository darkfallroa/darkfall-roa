// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class puo
extends KeyAdapter {
    final /* synthetic */ pug cbod;

    puo(pug pug2) {
        this.cbod = pug2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.cbod.bxu(this.cbod.cabg.getText());
        }
    }
}

