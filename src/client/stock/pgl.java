// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pgl
extends KeyAdapter {
    final /* synthetic */ pfv caan;

    pgl(pfv pfv2) {
        this.caan = pfv2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            this.caan.tyb();
            this.caan.tyc();
        }
    }
}

