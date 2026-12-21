// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pgh
extends KeyAdapter {
    final /* synthetic */ pfv caaj;

    pgh(pfv pfv2) {
        this.caaj = pfv2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            this.caaj.tyd();
            this.caaj.tye();
        }
    }
}

