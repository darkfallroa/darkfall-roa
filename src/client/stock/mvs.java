// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.KeyEventDispatcher;
import java.awt.event.KeyEvent;

class mvs
implements KeyEventDispatcher {
    final /* synthetic */ mvq bnte;

    mvs(mvq mvq2) {
        this.bnte = mvq2;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mvq.aaa(this.bnte, keyEvent);
        return false;
    }
}

