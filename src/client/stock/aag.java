// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class aag
implements KeyListener {
    static final /* synthetic */ boolean acm;
    final /* synthetic */ aad acn;

    aag(aad aad2) {
        this.acn = aad2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        if (!acm && !nfe.ahn(keyEvent)) {
            throw new AssertionError();
        }
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.acn.aaa(keyEvent, true);
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        this.acn.aaa(keyEvent, false);
    }

    static {
        acm = !aad.class.desiredAssertionStatus();
    }
}

