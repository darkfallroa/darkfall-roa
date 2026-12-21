// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class prz
extends KeyAdapter {
    final /* synthetic */ prr cbfj;

    prz(prr prr2) {
        this.cbfj = prr2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.cbfj.uct();
        }
    }
}

