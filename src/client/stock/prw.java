// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class prw
extends KeyAdapter {
    final /* synthetic */ prr cbfg;

    prw(prr prr2) {
        this.cbfg = prr2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            this.cbfg.ucu();
        }
    }
}

