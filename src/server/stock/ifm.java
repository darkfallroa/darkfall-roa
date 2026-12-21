// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.KeyEventDispatcher;
import java.awt.event.KeyEvent;

class ifm
implements KeyEventDispatcher {
    final /* synthetic */ gmu iOf;

    ifm(gmu gmu2) {
        this.iOf = gmu2;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        gmu.a(this.iOf, keyEvent);
        return false;
    }
}

