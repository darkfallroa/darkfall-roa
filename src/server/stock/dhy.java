// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class dhy
extends KeyAdapter {
    final /* synthetic */ ftg ese;

    dhy(ftg ftg2) {
        this.ese = ftg2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            ftg.a(this.ese, ftg.a(this.ese).getText());
        }
    }
}

