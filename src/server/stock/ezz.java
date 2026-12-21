// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class ezz
extends KeyAdapter {
    final /* synthetic */ jzu dNI;

    ezz(jzu jzu2) {
        this.dNI = jzu2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10 && this.dNI.jXj != null) {
            this.dNI.jXj.actionPerformed(null);
        }
    }
}

