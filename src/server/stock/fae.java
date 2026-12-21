// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class fae
extends KeyAdapter {
    final /* synthetic */ jzu dNI;

    fae(jzu jzu2) {
        this.dNI = jzu2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10 && this.dNI.jXj != null) {
            this.dNI.jXj.actionPerformed(null);
        }
    }
}

