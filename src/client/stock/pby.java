// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pby
extends KeyAdapter {
    final /* synthetic */ pbs bzkw;

    pby(pbs pbs2) {
        this.bzkw = pbs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.bzkw.aah(keyEvent);
    }
}

