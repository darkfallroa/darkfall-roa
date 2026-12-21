// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class hye
extends KeyAdapter {
    final /* synthetic */ hjg iFA;

    hye(hjg hjg2) {
        this.iFA = hjg2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            hjg.a(this.iFA, hjg.b(this.iFA).getText());
        }
    }
}

