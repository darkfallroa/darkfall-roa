// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class phn
extends KeyAdapter {
    final /* synthetic */ phh caeh;

    phn(phh phh2) {
        this.caeh = phh2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.caeh.aaa(this.caeh.cadp, this.caeh.cadp.tof(), this.caeh.cadp.tfa().getName());
        }
    }
}

