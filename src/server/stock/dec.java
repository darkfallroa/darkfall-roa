// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class dec
extends KeyAdapter {
    final /* synthetic */ kzz eoQ;

    dec(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 40 || keyEvent.getKeyCode() == 38) {
            kzz.a(this.eoQ);
            kzz.b(this.eoQ);
        }
    }
}

