// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class aip
extends KeyAdapter {
    final /* synthetic */ bnt aAT;

    aip(bnt bnt2) {
        this.aAT = bnt2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n2 = keyEvent.getKeyCode();
        if (n2 == 10) {
            bnt.c(this.aAT);
        }
    }
}

