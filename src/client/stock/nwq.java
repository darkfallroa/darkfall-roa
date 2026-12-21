// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class nwq
extends KeyAdapter {
    final /* synthetic */ nwp bwcw;

    nwq(nwp nwp2) {
        this.bwcw = nwp2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        this.bwcw.bwbu = true;
    }
}

