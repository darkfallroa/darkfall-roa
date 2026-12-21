// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class feu
implements KeyListener {
    static final /* synthetic */ boolean s;
    final /* synthetic */ uo fZy;

    feu(uo uo2) {
        this.fZy = uo2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        if (!s && !kax.bz(keyEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        uo.a(this.fZy, keyEvent, true);
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        uo.a(this.fZy, keyEvent, false);
    }

    static {
        s = !uo.class.desiredAssertionStatus();
    }
}

