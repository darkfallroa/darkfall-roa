// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class phb
extends KeyAdapter {
    final /* synthetic */ pgr cach;

    phb(pgr pgr2) {
        this.cach = pgr2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n = keyEvent.getKeyCode();
        if (n == 10) {
            this.cach.rrt();
        }
    }
}

