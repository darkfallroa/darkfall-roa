// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class den
extends KeyAdapter {
    final /* synthetic */ lbx epG;

    den(lbx lbx2) {
        this.epG = lbx2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            lbx.a(this.epG);
        }
    }
}

