// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class pbw
extends KeyAdapter {
    final /* synthetic */ pbs bzku;

    pbw(pbs pbs2) {
        this.bzku = pbs2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        this.bzku.aag(keyEvent);
    }
}

