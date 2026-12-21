// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class phi
extends KeyAdapter {
    final /* synthetic */ phh caec;

    phi(phh phh2) {
        this.caec = phh2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.caec.aaa(this.caec.cade, this.caec.cade.tof(), this.caec.cade.tfa().getName());
        }
    }
}

