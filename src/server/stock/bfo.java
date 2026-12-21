// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class bfo
extends KeyAdapter {
    final /* synthetic */ adr aJb;

    bfo(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            adr.a(this.aJb);
            adr.b(this.aJb);
        }
    }
}

