// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class boc
implements KeyListener {
    final /* synthetic */ krn aOg;

    boc(krn krn2) {
        this.aOg = krn2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 127) {
            jtz[] jtzArray = this.aOg.cft();
            int n2 = 0;
            for (jtz jtz2 : jtzArray) {
                if (!jtz2.getName().toLowerCase().endsWith(".xlk")) continue;
                jtz2.delete();
                ++n2;
            }
            if (n2 > 0) {
                this.aOg.updateUI();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }
}

